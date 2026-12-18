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

public class kayit {

    @FXML private TextField txtKullaniciAdi;
    @FXML private PasswordField txtSifre;
    @FXML private Label durumLabel;
    @FXML private Button btnKayitOl;
    @FXML private Button btnGirisEkraninaGit;

    @FXML
    public void initialize() {
        btnKayitOl.setOnAction(e -> kayitOl());
        txtSifre.setOnAction(e -> kayitOl());
        btnGirisEkraninaGit.setOnAction(e -> sayfaDegistir("giris.fxml"));
    }

    private void kayitOl() {
        String kullaniciAdi = txtKullaniciAdi.getText().trim();
        String sifre = txtSifre.getText();

        if (kullaniciAdi.isEmpty() || sifre.isEmpty()) {
            durumLabel.setText("Lütfen kullanıcı adı ve şifre alanlarını doldurun!");
            return;
        }

        if (veriDeposu.kayitliKullanicilar.containsKey(kullaniciAdi)) {
            durumLabel.setText("Bu kullanıcı adı zaten kayıtlı!");
            return;
        }

        veriDeposu.kayitliKullanicilar.put(kullaniciAdi, sifre);
        sayfaDegistir("giris.fxml");
    }

    private void sayfaDegistir(String fxmlDosyasi) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlDosyasi));
            Parent root = loader.load();
            Stage stage = (Stage) btnKayitOl.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
