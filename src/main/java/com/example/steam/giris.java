package com.example.steam;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class giris {

    @FXML private TextField txtKullaniciAdi;
    @FXML private PasswordField txtSifre;
    @FXML private Label durumLabel;
    @FXML private Button btnGirisYap;
    @FXML private Button btnKayitEkraninaGit;

    @FXML
    public void initialize() {
        btnGirisYap.setOnAction(e -> girisYap());
        txtSifre.setOnAction(e -> girisYap());
        btnKayitEkraninaGit.setOnAction(e -> sayfaDegistir("kayit.fxml"));
    }

    private void girisYap() {
        String kullaniciAdi = txtKullaniciAdi.getText().trim();
        String sifre = txtSifre.getText();

        if (kullaniciAdi.isEmpty() || sifre.isEmpty()) {
            durumLabel.setText("Lütfen kullanıcı adı ve şifre alanlarını doldurun!");
            return;
        }

        String kayitliSifre = veriDeposu.kayitliKullanicilar.get(kullaniciAdi);
        if (kayitliSifre == null || !kayitliSifre.equals(sifre)) {
            durumLabel.setText("Kullanıcı adı veya şifre hatalı!");
            return;
        }

        veriDeposu.kullaniciAdi = kullaniciAdi;
        sayfaDegistir("anaSayfa.fxml");
    }

    private void sayfaDegistir(String fxmlDosyasi) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlDosyasi));
            Parent root = loader.load();
            Stage stage = (Stage) btnGirisYap.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
