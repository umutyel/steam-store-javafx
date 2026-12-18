package com.example.steam;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import java.io.IOException;

public class kutuphane {

    @FXML private Label hesapLabel;
    @FXML private Button btnMagaza;
    @FXML private Button btnKutuphane;
    @FXML private Button btnIstekListesi;
    @FXML private Button btnSepet;
    @FXML private Button btnBakiye;

    @FXML private ListView<String> kutuphaneListesi;
    @FXML private ImageView seciliResim;
    @FXML private Label seciliOyunAdi;
    @FXML private Button btnOyna;
    @FXML private Label durumLabel;

    @FXML
    public void initialize() {
        hesapLabel.setText(veriDeposu.kullaniciAdi);

        if (veriDeposu.kutuphaneOyunlari.isEmpty()) {
            seciliOyunAdi.setText("Kütüphanenizde henüz oyun yok");
            btnOyna.setVisible(false);
        } else {
            for (String[] oyun : veriDeposu.kutuphaneOyunlari) {
                kutuphaneListesi.getItems().add(oyun[0]);
            }

            kutuphaneListesi.getSelectionModel().select(0);
            oyunBilgileriniGoster(0);

            kutuphaneListesi.setOnMouseClicked(e -> {
                int secilenSira = kutuphaneListesi.getSelectionModel().getSelectedIndex();
                if (secilenSira >= 0) {
                    oyunBilgileriniGoster(secilenSira);
                }
            });
        }

        btnOyna.setOnAction(e -> {
            String aktifOyun = seciliOyunAdi.getText();
            durumLabel.setText(aktifOyun + " başlatılıyor... İyi oyunlar!");
            btnOyna.setText("ÇALIŞIYOR...");
        });

        btnMagaza.setOnAction(e -> sayfaDegistir("anaSayfa.fxml"));
        btnIstekListesi.setOnAction(e -> sayfaDegistir("istekListesi.fxml"));
        btnSepet.setOnAction(e -> sayfaDegistir("sepet.fxml"));
        btnBakiye.setOnAction(e -> sayfaDegistir("bakiye.fxml"));
    }

    private void oyunBilgileriniGoster(int sira) {
        String[] oyun = veriDeposu.kutuphaneOyunlari.get(sira);
        seciliOyunAdi.setText(oyun[0]);
        Image img = new Image(getClass().getResourceAsStream("/images/" + oyun[1]));
        seciliResim.setImage(img);
        durumLabel.setText(oyun[2]);
        btnOyna.setVisible(true);
        btnOyna.setText("OYNA");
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