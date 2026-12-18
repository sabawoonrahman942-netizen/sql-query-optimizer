# Simple SQL Query Optimizer & Executor Simulation

Bu proje, bir ilişkisel veritabanı yönetim sisteminin (RDBMS) SQL sorgularını nasıl ayrıştırdığını, optimize ettiğini ve çalıştırdığını simüle eden bir Java uygulamasıdır. Yazılım mühendisliği prensiplerini ve veritabanı iç mantığını anlamaya yönelik geliştirilmiştir.

## 🚀 Projenin Amacı
Bir SQL sorgusu gönderildiğinde arka planda sadece veriler getirilmez; sorgu analiz edilir ve en düşük maliyetli yol (Execution Plan) seçilir. Bu proje, özellikle **maliyet bazlı optimizasyon (Cost-Based Optimization)** mantığını basit bir modelle canlandırır.

## 🛠 Teknik Mimari
Proje 4 ana bileşenden oluşmaktadır:

1.  **SqlParser:** Ham SQL string'ini parçalayarak (Tokenizing/Parsing) yapılandırılmış bir nesneye dönüştürür.
2.  **QueryOptimizer:** Sorguyu analiz eder ve performans iyileştirmeleri uygular:
    * **Predicate Pushdown:** Filtreleme işlemini (WHERE) veri yükleme aşamasına çekerek bellek kullanımını optimize eder.
    * **Index-Aware Sorting:** Eğer sıralama (ORDER BY) bir Primary Key (ID) üzerinden yapılıyorsa, verinin zaten sıralı olduğunu fark eder ve gereksiz sıralama maliyetini (Sort Operation) iptal eder.
3.  **QueryExecutor:** Oluşturulan optimizasyon planını adım adım simüle ederek çalıştırır.
4.  **Main:** Tüm süreci yöneten giriş noktasıdır.

## 📈 Uygulanan Optimizasyon Örnekleri

| Özellik | Senaryo | Yapılan Optimizasyon |
| :--- | :--- | :--- |
| **Index Optimize** | `ORDER BY id` | Veri Primary Key üzerinden zaten sıralı olduğu için sıralama adımı atlanır. |
| **Predicate Pushdown**| `WHERE age > 18` | Veriler çekildikten sonra değil, çekilirken filtrelenir (Bellek tasarrufu). |
| **Access Path** | `FROM Users` | Tabloya erişim yolu belirlenir. |

## 💻 Nasıl Çalıştırılır?

1.  Projeyi klonlayın veya dosyaları indirin.
2.  Java IDE'nizde (IntelliJ, Eclipse, VS Code) açın.
3.  `Main.java` dosyasını sağ tıklayıp "Run" deyin.

## 📝 Örnek Çıktı
```text
[Parser] Sözdizimi Analizi Başlatılıyor: SELECT name, age FROM Users WHERE age > 18 ORDER BY id
[Optimizer] Maliyet Bazlı Optimizasyon Başlatılıyor...
4. ADIM (İPTAL EDİLDİ): Sort Operation (ORDER BY id) -> 'id' Primary Key, veri zaten sıralı.

## Terminalden çalıştırma

JDK kuruluysa IntelliJ IDEA proje dosyalarına ihtiyaç duymadan, depo kökünde çalıştırabilirsiniz:

```bash
javac -encoding UTF-8 -d out src/proje19/*.java
java -cp out proje19.Main
```
