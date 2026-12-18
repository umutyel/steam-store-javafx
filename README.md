# Steam Store Otomasyonu (JavaFX)

Doğuş Üniversitesi Bilgisayar Programcılığı **Nesne Tabanlı Programlama (OOP)** dersi kapsamında, **Java** ve **JavaFX** kullanılarak geliştirilmiş masaüstü oyun mağazası otomasyonu prototipidir.

## Özellikler

- **Giriş ve Kayıt Ekranı:** Kullanıcı hesabı oluşturma ve oturum açma akışı
- **Mağaza (Ana Sayfa):** Öne çıkan oyun bannerları, oyun kartları ve dinamik sayfa geçişleri
- **Oyun Detay Sayfası:** Seçilen oyuna ait açıklama, görsel ve fiyat bilgileri
- **Sepet ve Bakiye Sistemi:** Sepete oyun ekleme/çıkarma ve bakiye yükleme/ödeme simülasyonu
- **Kütüphane ve İstek Listesi:** Satın alınan oyunların görüntülenmesi ve favori oyunların kaydedilmesi

## Kullanılan Teknolojiler

- **Dil:** Java
- **Arayüz:** JavaFX, FXML, Scene Builder, CSS
- **Proje Yönetimi:** Apache Maven
- **Geliştirme Ortamı:** IntelliJ IDEA

## Proje Yapısı

- `src/main/java/com/example/steam/` — Uygulama sınıfları, kontrolcüler ve `veriDeposu`
- `src/main/resources/com/example/steam/` — FXML arayüz dosyaları ve `style.css`
- `src/main/resources/images/` — Oyun kapakları ve banner görselleri

## Nasıl Çalıştırılır?

1. Projeyi bilgisayarınıza indirin veya klonlayın:
   git clone [https://github.com/umutyel/steam-store-javafx.git](https://github.com/umutyel/steam-store-javafx.git)
2. **IntelliJ IDEA** üzerinden proje klasöründeki `pom.xml` dosyasını **Open as Project** diyerek açın.
3. Maven bağımlılıklarının yüklenmesini bekleyin.
4. `src/main/java/com/example/steam/Launcher.java` dosyasını çalıştırın (veya Maven panelinden `Plugins > javafx > javafx:run` komutunu başlatın).
