package com.example.steam;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;

public class bakiye {

    @FXML private Label hesapLabel;
    @FXML private Button btnMagaza;
    @FXML private Button btnKutuphane;
    @FXML private Button btnIstekListesi;
    @FXML private Button btnSepet;
    @FXML private Button btnBakiye;

    @FXML private Label toplamBakiyeLabel;
    @FXML private TextField txtMiktar;
    @FXML private Button btnParaEkle;
    @FXML private Label bakiyeDurumLabel;

    // Pop-up katmanları ve kart alanları
    @FXML private StackPane odemeKatmani;
    @FXML private TextField txtKartSahibi;
    @FXML private TextField txtKartNo;
    @FXML private TextField txtSonKullanma;
    @FXML private TextField txtCvv;
    @FXML private Label odemeHataLabel;
    @FXML private Button btnOdemeIptal;
    @FXML private Button btnOdemeOnayla;

    @FXML private StackPane islemKatmani;

    private double eklenecekTutar = 0;

    @FXML
    public void initialize() {
        hesapLabel.setText(veriDeposu.kullaniciAdi);
        bakiyeGuncelle();

        btnParaEkle.setOnAction(e -> {
            String giris = txtMiktar.getText().trim();
            if (giris.isEmpty()) {
                bakiyeDurumLabel.setText("Lütfen bir tutar girin!");
                bakiyeDurumLabel.setStyle("-fx-text-fill: #ff6b6b; -fx-font-size: 13px;");
                return;
            }
            try {
                double tutar = Double.parseDouble(giris);
                if (tutar <= 0) {
                    bakiyeDurumLabel.setText("Geçerli bir tutar girin!");
                    bakiyeDurumLabel.setStyle("-fx-text-fill: #ff6b6b; -fx-font-size: 13px;");
                    return;
                }
                eklenecekTutar = tutar;
                bakiyeDurumLabel.setText("");
                alanlariTemizle();
                odemeKatmani.setVisible(true);
            } catch (NumberFormatException ex) {
                bakiyeDurumLabel.setText("Lütfen sadece sayı girin!");
                bakiyeDurumLabel.setStyle("-fx-text-fill: #ff6b6b; -fx-font-size: 13px;");
            }
        });

        btnOdemeIptal.setOnAction(e -> odemeKatmani.setVisible(false));

        btnOdemeOnayla.setOnAction(e -> {
            if (txtKartSahibi.getText().trim().isEmpty() ||
                    txtKartNo.getText().trim().isEmpty() ||
                    txtSonKullanma.getText().trim().isEmpty() ||
                    txtCvv.getText().trim().isEmpty()) {

                odemeHataLabel.setText("Lütfen tüm kart bilgilerini eksiksiz girin!");
                return;
            }
            if (txtKartNo.getText().length() !=16 || txtSonKullanma.getText().length() != 4 || txtCvv.getText().length() != 3) {
                odemeHataLabel.setText("Lütfen tüm kart bilgilerini eksiksiz girin!");
                return;
            }

            odemeKatmani.setVisible(false);
            islemKatmani.setVisible(true);

            Timeline bekleme = new Timeline(new KeyFrame(Duration.seconds(5), event -> {
                islemKatmani.setVisible(false);
                veriDeposu.bakiye += eklenecekTutar;
                txtMiktar.clear();
                bakiyeGuncelle();
                bakiyeDurumLabel.setText("Bakiye başarıyla eklendi!");
                bakiyeDurumLabel.setStyle("-fx-text-fill: #66c0f4; -fx-font-size: 13px;");
            }));
            bekleme.setCycleCount(1);
            bekleme.play();
        });

        btnMagaza.setOnAction(e -> sayfaDegistir("anaSayfa.fxml"));
        btnKutuphane.setOnAction(e -> sayfaDegistir("kutuphane.fxml"));
        btnIstekListesi.setOnAction(e -> sayfaDegistir("istekListesi.fxml"));
        btnSepet.setOnAction(e -> sayfaDegistir("sepet.fxml"));
    }

    private void alanlariTemizle() {
        txtKartSahibi.clear();
        txtKartNo.clear();
        txtSonKullanma.clear();
        txtCvv.clear();
        odemeHataLabel.setText("");
    }

    private void bakiyeGuncelle() {
        toplamBakiyeLabel.setText("Toplam Bakiye: " + veriDeposu.bakiyeFormatla(veriDeposu.bakiye));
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
