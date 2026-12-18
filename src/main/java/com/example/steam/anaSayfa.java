package com.example.steam;

import javafx.animation.KeyFrame;
import javafx.animation.ScaleTransition;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;

public class anaSayfa {

    @FXML private FlowPane oyunListesiPane;
    @FXML private HBox bannerAlani;
    @FXML private ImageView bannerResim;
    @FXML private Label bannerOyunAdi;
    @FXML private Label bannerOyunAciklamasi;
    @FXML private Button btnBannerOyunaGit;
    @FXML private Label hesapLabel;
    @FXML private Button btnMagaza;
    @FXML private Button btnKutuphane;
    @FXML private Button btnIstekListesi;
    @FXML private Button btnSepet;
    @FXML private Button btnBakiye;

    private int bannerIndeksi = 0;
    private final String[][] bannerOyunlari = {
            {"banner1.png", "Anomaly Agent", "190 TL", "kapakResim10.png",
                    "Siberpunk temalı, akıcı dövüş mekaniklerine ve mizahi diyaloglara sahip hızlı tempolu bir aksiyon-platform oyunu."},
            {"banner2.png", "Devil May Cry 5", "450 TL", "kapakResim4.png",
                    "Şeytani istila Red Grave City'ye ulaşırken Nero, Dante ve V yüksek tempolu ve stil sahibi kombolarla karanlığa meydan okuyor."},
            {"banner3.png", "Red Dead Redemption 2", "1.150 TL", "kapakResim1.png",
                    "1899 Amerika'sında Arthur Morgan ve Van der Linde çetesinin hayatta kalma mücadelesini anlatan epik açık dünya aksiyon-macera oyunu."}
    };

    @FXML
    public void initialize() {
        hesapLabel.setText(veriDeposu.kullaniciAdi);

        oyunKartiEkle("Red Dead Redemption 2", "1.150 TL", "kapakResim1.png",
                "1899 Amerika'sında Arthur Morgan ve Van der Linde çetesinin hayatta kalma mücadelesini anlatan epik açık dünya aksiyon-macera oyunu.");

        oyunKartiEkle("Cyberpunk 2077", "799 TL", "kapakResim2.png",
                "Güç, gösteriş ve vücut modifikasyonu çılgınlığına kapılmış Night City megalopolünde geçen açık dünya aksiyon-macera RYO.");

        oyunKartiEkle("God of War Ragnarök", "1.499 TL", "kapakResim3.png",
                "Kratos ve Atreus, yaklaşan Ragnarök kehanetiyle yüzleşirken Dokuz Diyar'ın her köşesinde yanıtlar ve müttefikler arıyor.");

        oyunKartiEkle("Devil May Cry 5", "450 TL", "kapakResim4.png",
                "Şeytani istila Red Grave City'ye ulaşırken Nero, Dante ve V yüksek tempolu ve stil sahibi kombolarla karanlığa meydan okuyor.");

        oyunKartiEkle("Resident Evil 4 Remake", "950 TL", "kapakResim5.png",
                "Özel ajan Leon S. Kennedy, kaçırılan başkanın kızını kurtarmak için Avrupa'nın ücra ve karanlık bir köyünde hayatta kalma savaşı veriyor.");

        oyunKartiEkle("Hollow Knight: Silksong", "320 TL", "kapakResim6.png",
                "Prenses şövalye Hornet olarak ipek ve şarkının hüküm sürdüğü lanetli krallıkta ölümcül düşmanları alt edip zirveye tırman.");

        oyunKartiEkle("The Witcher 3: Wild Hunt", "380 TL", "kapakResim7.png",
                "Canavar avcısı Rivyalı Geralt olarak kehanetin çocuğunu bulmak için savaşla sarsılmış devasa diyarlarda destansı bir yolculuğa çık.");

        oyunKartiEkle("Ghostrunner", "290 TL", "kapakResim8.png",
                "Siberpunk bir mega yapıda tek vuruşun ölümcül olduğu, yıldırım hızında refleksler ve katana ustalığı gerektiren birinci şahıs aksiyon oyunu.");

        oyunKartiEkle("Hades", "250 TL", "kapakResim9.png",
                "Yeraltı Dünyası'nın ölümsüz prensi Zagreus olarak ölüler tanrısına meydan oku ve sürekli değişen cehennem odalarından kaçmaya çalış.");

        oyunKartiEkle("Anomaly Agent", "250 TL", "kapakResim10.png",
                "Ajan 70, zamanı büken anomalilerin dünyayı kaosa sürüklemesini engellemek için siberpunk sokaklarda amansız bir mücadeley");

        oyunKartiEkle("Grand Theft Auto: Vice City", "1000 TL", "kapakResim11.png",
                "Tommy Vercetti, ihanete uğradığı kirli bir anlaşmanın ardından 1980'lerin neon ışıklı suç dünyasında gücünü ve parasını geri kazanmak için zirveye tırmanıyor.");

        oyunKartiEkle("Ready or Not", "1050 TL", "kapakResim12.png",
                "Los Sueños şehrinin kaosa sürüklenen sokaklarında özel bir SWAT timi, yüksek riskli rehine kurtarma ve baskın operasyonlarında düzeni sağlamak için hayatlarını ortaya koyuyor.");

        oyunKartiEkle("Marvel's Spider-Man: Miles Morales", "1750 TL", "kapakResim13.png",
                "Yeni yuvasına alışmaya çalışan genç Miles Morales, akıl hocası Peter Parker'ın izinden giderek yıkıcı bir enerji savaşıyla tehdit edilen New York'u korumak için kendi eşsiz güçlerini keşfediyor.");

        oyunKartiEkle("Grand Theft Auto V", "1050 TL", "kapakResim14.png",
                "Los Santos'un acımasız yeraltı dünyasında bir sokak dolandırıcısı, emekli bir banka soyguncusu ve psikopat bir suçlu, hem kendilerine hem de yozlaşmış otoritelere karşı hayatta kalmak için yüksek riskli soygunlara girişiyor.");

        oyunKartiEkle("Overwatch 2", "0 TL", "kapakResim15.png",
                "Dünya küresel bir krizle sarsılırken farklı yeteneklere sahip seçkin kahramanlardan oluşan bir ekip, gelecek için savaşmak ve insanlığa yeniden umut olmak amacıyla bir araya geliyor.");

        oyunKartiEkle("Battlefield 6", "3588 TL", "kapakResim16.png",
                "Yakın gelecekteki küresel askeri krizlerin ortasında seçkin mangalar, tankların, savaş jetlerinin ve yıkılabilir cephelerin belirleyici olduğu devasa savaş alanlarında zafer için çarpışıyor.");

        oyunKartiEkle("EA SPORTS FC 27", "3150 TL", "kapakResim17.png",
                "Dünyanın en prestijli kulüpleri ve liglerinde yenilenen yapay zeka dinamikleri ve gerçekçi saha atmosferiyle kendi futbol efsaneni yazmak için yeşil sahaya çıkıyorsun.");

        oyunKartiEkle("Control", "699 TL", "kapakResim18.png",
                "Jesse Faden, doğaüstü bir tehdit tarafından ele geçirilen gizemli Federal Kontrol Bürosu'nun yeni direktörü olarak kayıp kardeşini bulmak ve gerçekliği büken güçleri alt etmek için binanın derinliklerine iniyor.");

        oyunKartiEkle("Star Wars Jedi: Fallen Order", "1400 TL", "kapakResim19.png",
                "İmparatorluğun Düzen 66 katliamından sağ kurtulan genç Padawan Cal Kestis, Jedi Düzeni'ni yeniden inşa etmek ve peşindeki Engizisyonculardan kaçmak için galaksinin dört bir yanında tehlikeli bir yolculuğa çıkıyor.");

        oyunKartiEkle("Call of Duty: Modern Warfare (2019)", "3075 TL", "kapakResim20.png",
                "Yüzbaşı Price ve özel operasyon timleri, küresel güç dengelerini altüst eden tehlikeli bir terör örgütünü durdurmak ve çalınan kimyasal silahları ele geçirmek için gölgelerin içinde yüksek riskli görevlere çıkıyor.");

        oyunKartiEkle("Alan Wake 2", "912 TL", "kapakResim21.png",
                "FBI ajanı Saga Anderson ve karanlık bir boyutta hapsolmuş yazar Alan Wake, birbirine bağlanan kabus dolu iki farklı gerçeklikte hem sevdiklerini kurtarmak hem de karanlığı alt etmek için zamana karşı yarışıyor.");

        oyunKartiEkle("Dying Light: The Beast", "2699 TL", "kapakResim22.png",
                "Yıllar süren acımasız deneylerin ardından esaretten kurtulan Kyle Crane, hem insan hem de canavar DNA'sının verdiği güçlerle Castor Woods'un zombi istilası altındaki vahşi topraklarında intikam peşine düşüyor.");

        oyunKartiEkle("The Forest", "475 TL", "kapakResim23.png",
                "Korkunç bir uçak kazasından sağ kurtulan Eric LeBlanc, kayıp oğlunu bulmak için gizemli ve yamyam mutantlarla dolu ıssız bir adada hayatta kalma mücadelesi veriyor.");

        oyunKartiEkle("Anthem", "1400 TL", "kapakResim24.png",
                "Freelancer olarak adlandırılan zırhlı pilotlar, tanrılar tarafından yarım bırakılmış tehlikeli bir dünyada insanlığı korumak için yüksek teknolojili Javelin zırhlarıyla gökyüzüne yükseliyor.");

        oyunKartiEkle("Grand Theft Auto IV: The Complete Edition", "900 TL", "kapakResim25.png",
                "Savaşın izlerini silip Amerikan Rüyası'nı yaşamak için Liberty City'ye gelen Niko Bellic, kuzeninin yalanları ve şehrin acımasız suç örgütleri arasında hayatta kalmak için kendi kurallarını koymak zorunda kalıyor.");

        oyunKartiEkle("Call of Duty: Black Ops III", "2700 TL", "kapakResim26.png",
                "Siber teknolojilerin ve biyoteknolojik geliştirmelerin savaş alanını tamamen değiştirdiği karanlık bir gelecekte, özel eğitimli askerler kendi zihinlerinin ve küresel komploların sınırlarını zorlayan ölümcül operasyonlara atılıyor.");

        oyunKartiEkle("It Takes Two", "1800 TL", "kapakResim27.png",
                "Boşanmanın eşiğindeki Cody ve May, büyüyle oyuncak bebeklere dönüştürüldükten sonra insan bedenlerine geri dönmek ve kırılan ilişkilerini onarmak için fantastik engellerle dolu bir dünyada birlikte hareket etmek zorunda kalıyor.");

        oyunKartiEkle("Hogwarts Legacy", "2700 TL", "kapakResim28.png",
                "1800'lerin büyücülük dünyasında kadim bir sırrın anahtarını elinde tutan bir öğrenci olarak Hogwarts'ta derslere katılıyor, büyüler öğreniyor ve büyücülük evrenini tehdit eden karanlık güçlere karşı kendi kaderini çiziyorsun.");

        btnKutuphane.setOnAction(e -> sayfaDegistir("kutuphane.fxml"));
        btnIstekListesi.setOnAction(e -> sayfaDegistir("istekListesi.fxml"));
        btnSepet.setOnAction(e -> sayfaDegistir("sepet.fxml"));
        btnBakiye.setOnAction(e -> sayfaDegistir("bakiye.fxml"));

        bannerGuncelle();

        btnBannerOyunaGit.setOnAction(e -> {
            String[] secili = bannerOyunlari[bannerIndeksi];
            veriDeposu.secilenOyunAdi = secili[1];
            veriDeposu.secilenOyunFiyati = secili[2];
            veriDeposu.secilenOyunResmi = secili[3];
            veriDeposu.secilenOyunAciklamasi = secili[4];
            sayfaDegistir("oyunDetay.fxml");
        });

        Timeline bannerDongusu = new Timeline(new KeyFrame(Duration.seconds(5), e -> {
            bannerIndeksi = (bannerIndeksi + 1) % bannerOyunlari.length;
            bannerGuncelle();
        }));
        bannerDongusu.setCycleCount(Timeline.INDEFINITE);
        bannerDongusu.play();
    }

    private void bannerGuncelle() {
        String[] oyun = bannerOyunlari[bannerIndeksi];
        bannerResim.setImage(new Image(getClass().getResourceAsStream("/images/" + oyun[0])));
        bannerOyunAdi.setText(oyun[1]);
        bannerOyunAciklamasi.setText(oyun[4]);
    }

    private boolean oyunKutuphanedeMi(String oyunAdi) {
        for (String[] oyun : veriDeposu.kutuphaneOyunlari) {
            if (oyun[0].equals(oyunAdi)) return true;
        }
        return false;
    }

    private void oyunKartiEkle(String oyunAdi, String fiyat, String resimDosyaAdi, String aciklama) {
        Image img = new Image(getClass().getResourceAsStream("/images/" + resimDosyaAdi));
        ImageView resimView = new ImageView(img);
        resimView.setFitWidth(180);
        resimView.setFitHeight(250);
        resimView.setPreserveRatio(false);
        resimView.setPickOnBounds(true);

        Label adLbl = new Label(oyunAdi);
        adLbl.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px;");

        Label fiyatLbl = new Label(fiyat);
        fiyatLbl.setStyle("-fx-text-fill: #66c0f4; -fx-font-size: 12px;");

        if (oyunKutuphanedeMi(oyunAdi)) {
            ColorAdjust griEfekt = new ColorAdjust();
            griEfekt.setSaturation(-0.8);
            griEfekt.setBrightness(-0.2);
            resimView.setEffect(griEfekt);
            fiyatLbl.setText("KÜTÜPHANEDE");
        }

        VBox kartKutusu = new VBox(8, resimView, adLbl, fiyatLbl);
        kartKutusu.setAlignment(Pos.CENTER);
        kartKutusu.setStyle("-fx-background-color: #16202d; -fx-padding: 10; -fx-background-radius: 6; -fx-cursor: hand;");

        Duration sure = Duration.millis(250);
        kartKutusu.setOnMouseEntered(e -> {
            ScaleTransition st = new ScaleTransition(sure, kartKutusu);
            st.setToX(1.05);
            st.setToY(1.05);
            st.play();
        });

        kartKutusu.setOnMouseExited(e -> {
            ScaleTransition st = new ScaleTransition(sure, kartKutusu);
            st.setToX(1.0);
            st.setToY(1.0);
            st.play();
        });

        kartKutusu.setOnMouseClicked(e -> {
            veriDeposu.secilenOyunAdi = oyunAdi;
            veriDeposu.secilenOyunFiyati = fiyat;
            veriDeposu.secilenOyunResmi = resimDosyaAdi;
            veriDeposu.secilenOyunAciklamasi = aciklama;
            sayfaDegistir("oyunDetay.fxml");

        });

        oyunListesiPane.getChildren().add(kartKutusu);
    }

    private void sayfaDegistir(String fxmlDosyasi) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlDosyasi));
            Parent root = loader.load();
            Stage stage = (Stage) oyunListesiPane.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}