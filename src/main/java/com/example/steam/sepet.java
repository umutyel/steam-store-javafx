package com.example.steam;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;

public class sepet {

    @FXML private Label hesapLabel;
    @FXML private Button btnMagaza;
    @FXML private Button btnKutuphane;
    @FXML private Button btnIstekListesi;
    @FXML private Button btnSepet;
    @FXML private Button btnBakiye;

    @FXML private VBox sepetListesiKutusu;
    @FXML private Label toplamTutarLabel;
    @FXML private Label sepetDurumLabel;
    @FXML private Button btnSepetiSatinAl;

    @FXML
    public void initialize() {
        hesapLabel.setText(veriDeposu.kullaniciAdi);
        sepetiYenile();

        btnSepetiSatinAl.setOnAction(e -> {
            if (veriDeposu.sepetOyunlari.isEmpty()) {
                return;
            }
            double toplam = toplamTutarHesapla();
            if (veriDeposu.bakiye < toplam) {
                sepetDurumLabel.setText("Yetersiz bakiye! Bakiyeniz: " + veriDeposu.bakiyeFormatla(veriDeposu.bakiye));
                sepetDurumLabel.setStyle("-fx-text-fill: #ff6b6b; -fx-font-size: 13px;");
                return;
            }

            veriDeposu.bakiye -= toplam;
            for (String[] oyun : veriDeposu.sepetOyunlari) {
                veriDeposu.kutuphaneOyunlari.add(new String[]{
                        oyun[0], oyun[2], oyun[3]
                });
                veriDeposu.istekListesiOyunlari.removeIf(item -> item[0].equals(oyun[0]));
            }
            veriDeposu.sepetOyunlari.clear();
            sepetiYenile();
            sepetDurumLabel.setText("Satın alma başarılı! Oyunlar kütüphaneye eklendi.");
            sepetDurumLabel.setStyle("-fx-text-fill: #66c0f4; -fx-font-size: 13px;");
        });

        btnMagaza.setOnAction(e -> sayfaDegistir("anaSayfa.fxml"));
        btnKutuphane.setOnAction(e -> sayfaDegistir("kutuphane.fxml"));
        btnIstekListesi.setOnAction(e -> sayfaDegistir("istekListesi.fxml"));
        btnBakiye.setOnAction(e -> sayfaDegistir("bakiye.fxml"));
    }

    private double toplamTutarHesapla() {
        double toplam = 0;
        for (String[] oyun : veriDeposu.sepetOyunlari) {
            toplam += veriDeposu.fiyatCevir(oyun[1]);
        }
        return toplam;
    }

    private void sepetiYenile() {
        sepetListesiKutusu.getChildren().clear();
        sepetDurumLabel.setText("");

        if (veriDeposu.sepetOyunlari.isEmpty()) {
            Label bosLbl = new Label("Sepetinizde henüz oyun yok.");
            bosLbl.setStyle("-fx-text-fill: #acb2b8; -fx-font-size: 16px;");
            sepetListesiKutusu.getChildren().add(bosLbl);
            toplamTutarLabel.setText("Toplam: 0 TL");
            btnSepetiSatinAl.setDisable(true);
            return;
        }

        btnSepetiSatinAl.setDisable(false);
        toplamTutarLabel.setText("Toplam: " + veriDeposu.bakiyeFormatla(toplamTutarHesapla()));

        for (String[] oyun : veriDeposu.sepetOyunlari) {
            Image img = new Image(getClass().getResourceAsStream("/images/" + oyun[2]));
            ImageView resim = new ImageView(img);
            resim.setFitWidth(75);
            resim.setFitHeight(105);

            Label adLbl = new Label(oyun[0]);
            adLbl.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");

            Label fiyatLbl = new Label(oyun[1]);
            fiyatLbl.setStyle("-fx-text-fill: #66c0f4; -fx-font-size: 14px;");

            VBox bilgiKutusu = new VBox(5, adLbl, fiyatLbl);
            bilgiKutusu.setAlignment(Pos.CENTER_LEFT);

            Pane bosluk = new Pane();
            HBox.setHgrow(bosluk, Priority.ALWAYS);
            HBox.setHgrow(bosluk, Priority.ALWAYS);

            Button btnKaldir = new Button("KALDIR");
            btnKaldir.getStyleClass().add("iptalButon");
            btnKaldir.setOnAction(e -> {
                veriDeposu.sepetOyunlari.remove(oyun);
                sepetiYenile();
            });

            HBox satir = new HBox(20, resim, bilgiKutusu, bosluk, btnKaldir);
            satir.setAlignment(Pos.CENTER_LEFT);
            satir.setStyle("-fx-background-color: #16202d; -fx-padding: 12 20 12 12; -fx-background-radius: 6;");

            sepetListesiKutusu.getChildren().add(satir);
        }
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
