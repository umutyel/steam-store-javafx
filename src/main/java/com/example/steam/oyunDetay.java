package com.example.steam;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import java.io.IOException;

public class oyunDetay {

    @FXML private Label hesapLabel;
    @FXML private Button btnMagaza;
    @FXML private Button btnKutuphane;
    @FXML private Button btnIstekListesi;
    @FXML private Button btnSepet;
    @FXML private Button btnBakiye;
    @FXML private Button btnSatinAl;
    @FXML private Button btnIstekEkle;
    @FXML private Button btnSepeteEkle;

    @FXML private ImageView detayResim;
    @FXML private Label oyunAdiLabel;
    @FXML private Label aciklamaLabel;
    @FXML private Label fiyatLabel;
    @FXML private Label satinAlmaDurumLabel;

    @FXML
    public void initialize() {
        hesapLabel.setText(veriDeposu.kullaniciAdi);

        oyunAdiLabel.setText(veriDeposu.secilenOyunAdi);
        fiyatLabel.setText(veriDeposu.secilenOyunFiyati);
        aciklamaLabel.setText(veriDeposu.secilenOyunAciklamasi);

        if (veriDeposu.secilenOyunResmi != null && !veriDeposu.secilenOyunResmi.isEmpty()) {
            Image img = new Image(getClass().getResourceAsStream("/images/" + veriDeposu.secilenOyunResmi));
            detayResim.setImage(img);
        }

        if (oyunKutuphanedeMi(veriDeposu.secilenOyunAdi)) {
            btnSatinAl.setText("KÜTÜPHANEDE");
            btnSatinAl.setDisable(true);
            btnIstekEkle.setVisible(false);
            btnSepeteEkle.setVisible(false);
        } else {
            if (oyunIstekListesindeMi(veriDeposu.secilenOyunAdi)) {
                btnIstekEkle.setText("İSTEK LİSTESİNDE ✓");
                btnIstekEkle.setDisable(true);
            }
            if (oyunSepetteMi(veriDeposu.secilenOyunAdi)) {
                btnSepeteEkle.setText("SEPETTE ✓");
                btnSepeteEkle.setDisable(true);
            }
        }

        btnSepeteEkle.setOnAction(e -> {
            if (!oyunSepetteMi(veriDeposu.secilenOyunAdi)) {
                veriDeposu.sepetOyunlari.add(new String[]{
                        veriDeposu.secilenOyunAdi,
                        veriDeposu.secilenOyunFiyati,
                        veriDeposu.secilenOyunResmi,
                        veriDeposu.secilenOyunAciklamasi
                });
                btnSepeteEkle.setText("SEPETTE ✓");
                btnSepeteEkle.setDisable(true);
            }
        });

        btnIstekEkle.setOnAction(e -> {
            if (!oyunIstekListesindeMi(veriDeposu.secilenOyunAdi)) {
                veriDeposu.istekListesiOyunlari.add(new String[]{
                        veriDeposu.secilenOyunAdi,
                        veriDeposu.secilenOyunFiyati,
                        veriDeposu.secilenOyunResmi,
                        veriDeposu.secilenOyunAciklamasi
                });
                btnIstekEkle.setText("İSTEK LİSTESİNDE ✓");
                btnIstekEkle.setDisable(true);
            }
        });

        btnSatinAl.setOnAction(e -> {
            if (!oyunKutuphanedeMi(veriDeposu.secilenOyunAdi)) {
                double oyunFiyati = veriDeposu.fiyatCevir(veriDeposu.secilenOyunFiyati);
                if (veriDeposu.bakiye < oyunFiyati) {
                    satinAlmaDurumLabel.setText("Yetersiz bakiye! Bakiyeniz: " + veriDeposu.bakiyeFormatla(veriDeposu.bakiye));
                    return;
                }

                veriDeposu.bakiye -= oyunFiyati;
                veriDeposu.kutuphaneOyunlari.add(new String[]{
                        veriDeposu.secilenOyunAdi,
                        veriDeposu.secilenOyunResmi,
                        veriDeposu.secilenOyunAciklamasi
                });

                veriDeposu.istekListesiOyunlari.removeIf(item -> item[0].equals(veriDeposu.secilenOyunAdi));
                veriDeposu.sepetOyunlari.removeIf(item -> item[0].equals(veriDeposu.secilenOyunAdi));
                btnIstekEkle.setVisible(false);
                btnSepeteEkle.setVisible(false);

                btnSatinAl.setText("SATIN ALINDI ✓");
                btnSatinAl.setDisable(true);
                satinAlmaDurumLabel.setText("");
            }
        });

        btnMagaza.setOnAction(e -> sayfaDegistir("anaSayfa.fxml"));
        btnKutuphane.setOnAction(e -> sayfaDegistir("kutuphane.fxml"));
        btnIstekListesi.setOnAction(e -> sayfaDegistir("istekListesi.fxml"));
        btnSepet.setOnAction(e -> sayfaDegistir("sepet.fxml"));
        btnBakiye.setOnAction(e -> sayfaDegistir("bakiye.fxml"));
    }

    private boolean oyunKutuphanedeMi(String oyunAdi) {
        for (String[] oyun : veriDeposu.kutuphaneOyunlari) {
            if (oyun[0].equals(oyunAdi)) return true;
        }
        return false;
    }

    private boolean oyunIstekListesindeMi(String oyunAdi) {
        for (String[] oyun : veriDeposu.istekListesiOyunlari) {
            if (oyun[0].equals(oyunAdi)) return true;
        }
        return false;
    }

    private boolean oyunSepetteMi(String oyunAdi) {
        for (String[] oyun : veriDeposu.sepetOyunlari) {
            if (oyun[0].equals(oyunAdi)) return true;
        }
        return false;
    }

    private void sayfaDegistir(String fxmlDosyasi) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlDosyasi));
            Parent root = loader.load();
            Stage stage = (Stage) btnMagaza.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}