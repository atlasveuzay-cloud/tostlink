# TostLink (Minecraft Fabric Mod)

**TostLink**, Minecraft Java ve Bedrock oyuncularını tek bir sunucuda buluşturmak için tasarlanmış, **otomatik Geyser + Floodgate** destekli bir Fabric istemci modudur.

## Özellikler
- Oyun içinde **`B`** tuşuna basıldığında modern **TostLink Ana Menüsü** açılır.
- Menü içeriği:
  - TostLink logosu
  - Sunucu oluştur (otomatik kurulum planı)
  - Sunucu yazılımı seç (`Paper`, `Purpur`, `Fabric`, `Vanilla`)
  - Minecraft sürümü seç (`26.4.1`, `26.3`, `1.21.4`, `1.21.1`)
  - Sunucu türü seç (`Hayatta Kalma`, `Yaratıcı`, `Skyblock`, `Mini Oyunlar`)
  - Sunucu ayarları (IP, MOTD, 20–50 oyuncu limiti)
  - Sunucuya bağlan
  - Kaydet ve Geri dön

## Otomatik Geyser + Floodgate Mimarisi
Kullanıcı hangi sunucu yazılımını seçerse seçsin TostLink otomatik olarak uyumlu **Geyser + Floodgate** bileşenlerini yapılandırmaya ekler:
- **Paper** → `Paper + Geyser-Spigot + Floodgate-Spigot`
- **Purpur** → `Purpur + Geyser-Spigot + Floodgate-Spigot`
- **Fabric** → `Fabric + Fabric API + Geyser-Fabric + Floodgate-Fabric`
- **Vanilla** → `Vanilla + Velocity Proxy + Geyser-Velocity + Floodgate-Velocity`

> **Önemli Platform Notu:** Fabric Java modları Windows ve macOS üzerindeki Minecraft Java Edition'a kurulur. **iPhone ve Android** cihazlarda Java modu doğrudan çalışmaz; bu oyuncular aynı sunucuya **Minecraft Bedrock istemcisi** üzerinden (varsayılan UDP `19132`) bağlanır.

## GitHub Actions ile Otomatik Derleme
1. Bu klasörün tüm içeriğini (gizli `.github` klasörü dahil) GitHub'daki yeni bir depoya yükleyin.
2. GitHub'da **Actions** sekmesini açın.
3. **TostLink Build** iş akışının çalışmasını bekleyin (veya `Run workflow` ile başlatın).
4. Derleme bittiğinde en alttaki **Artifacts** bölümünden **`TostLink-JAR`** dosyasını indirin.

> **Sürüm Doğrulama Notu:** `gradle.properties` dosyasında hedef sürüm `26.4.1` olarak ayarlanmıştır. Eğer Fabric Maven üzerinde `26.4.1` için resmi `yarn_mappings` / `fabric-api` sürümleri henüz yayımlanmadıysa, GitHub Actions derleme adımında bu sürümleri resmi Fabric geliştirme sayfasındaki güncel sürümlerle eşleştirmeniz gerekir.
