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

public class istekListesi {

    @FXML private Label hesapLabel;
    @FXML private Button btnMagaza;
    @FXML private Button btnKutuphane;
    @FXML private Button btnIstekListesi;
    @FXML private Button btnSepet;
    @FXML private Button btnBakiye;
    @FXML private VBox istekListesiKutusu;

    @FXML
    public void initialize() {
        hesapLabel.setText(veriDeposu.kullaniciAdi);

        listeyiYenile();

        btnMagaza.setOnAction(e -> sayfaDegistir("anaSayfa.fxml"));
        btnKutuphane.setOnAction(e -> sayfaDegistir("kutuphane.fxml"));
        btnSepet.setOnAction(e -> sayfaDegistir("sepet.fxml"));
        btnBakiye.setOnAction(e -> sayfaDegistir("bakiye.fxml"));
    }

    private void listeyiYenile() {
        istekListesiKutusu.getChildren().clear();

        if (veriDeposu.istekListesiOyunlari.isEmpty()) {
            Label bosLabel = new Label("İstek listenizde henüz oyun bulunmuyor.");
            bosLabel.setStyle("-fx-text-fill: #8f98a0; -fx-font-size: 16px;");
            istekListesiKutusu.getChildren().add(bosLabel);
            return;
        }

        for (int i = 0; i < veriDeposu.istekListesiOyunlari.size(); i++) {
            String[] oyun = veriDeposu.istekListesiOyunlari.get(i);
            String oyunAdi = oyun[0];
            String fiyat = oyun[1];
            String resim = oyun[2];
            String aciklama = oyun[3];

            // Satır kutusu (bütün genişliği kaplayan HBox)
            HBox satir = new HBox(15);
            satir.setAlignment(Pos.CENTER_LEFT);
            satir.setStyle("-fx-background-color: #16202d; -fx-padding: 12; -fx-background-radius: 6;");

            // 1. En solda oyun resmi
            Image img = new Image(getClass().getResourceAsStream("/images/" + resim));
            ImageView resimView = new ImageView(img);
            resimView.setFitWidth(75);
            resimView.setFitHeight(105);
            resimView.setPreserveRatio(false);

            // 2. Oyun adı ve fiyatı
            VBox bilgiKutusu = new VBox(6);
            Label adLabel = new Label(oyunAdi);
            adLabel.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");
            Label fiyatLabel = new Label(fiyat);
            fiyatLabel.setStyle("-fx-text-fill: #66c0f4; -fx-font-size: 13px;");
            bilgiKutusu.getChildren().addAll(adLabel, fiyatLabel);

            // 3. Aradaki geniş boşluk (sağdaki butonları en sağa iter)
            Pane bosluk = new Pane();
            HBox.setHgrow(bosluk, Priority.ALWAYS);

            // 4. Satın Al butonu (oyunDetay sayfasına yönlendirir)
            Button btnSatinAl = new Button("SATIN AL");
            btnSatinAl.getStyleClass().add("satinAlButon");
            btnSatinAl.setOnAction(e -> {
                veriDeposu.secilenOyunAdi = oyunAdi;
                veriDeposu.secilenOyunFiyati = fiyat;
                veriDeposu.secilenOyunResmi = resim;
                veriDeposu.secilenOyunAciklamasi = aciklama;
                sayfaDegistir("oyunDetay.fxml");
            });

            // 5. En sağda Kaldır butonu
            Button btnKaldir = new Button("KALDIR");
            btnKaldir.getStyleClass().add("iptalButon");
            btnKaldir.setOnAction(e -> {
                veriDeposu.istekListesiOyunlari.removeIf(item -> item[0].equals(oyunAdi));
                listeyiYenile();
            });

            satir.getChildren().addAll(resimView, bilgiKutusu, bosluk, btnSatinAl, btnKaldir);
            istekListesiKutusu.getChildren().add(satir);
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