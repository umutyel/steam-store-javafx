package com.example.steam;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class veriDeposu {
    public static String kullaniciAdi = "Umut";
    public static Map<String, String> kayitliKullanicilar = new HashMap<>();

    public static String secilenOyunAdi = "";
    public static String secilenOyunFiyati = "";
    public static String secilenOyunResmi = "";
    public static String secilenOyunAciklamasi = "";

    // Satın alınan oyunlar: [0]=Ad, [1]=Resim, [2]=Açıklama
    public static List<String[]> kutuphaneOyunlari = new ArrayList<>();

    // İstek listesindeki oyunlar: [0]=Ad, [1]=Fiyat, [2]=Resim, [3]=Açıklama
    public static List<String[]> istekListesiOyunlari = new ArrayList<>();

    // Sepetteki oyunlar: [0]=Ad, [1]=Fiyat, [2]=Resim, [3]=Açıklama
    public static List<String[]> sepetOyunlari = new ArrayList<>();

    // Kullanıcı bakiyesi
    public static double bakiye = 0.0;

    public static double fiyatCevir(String fiyatMetni) {
        if (fiyatMetni == null || fiyatMetni.isEmpty()) return 0.0;
        String temiz = fiyatMetni.replace(".", "").replace("TL", "").trim();
        try {
            return Double.parseDouble(temiz);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    public static String bakiyeFormatla(double tutar) {
        return String.format("%.0f TL", tutar);
    }
}