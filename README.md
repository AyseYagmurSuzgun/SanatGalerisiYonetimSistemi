# 🎨 Sanat Galerisi Yönetim Sistemi

Bu proje, sanat galerilerinin dijital ortamda yönetilmesini sağlayan Spring Boot tabanlı bir web uygulamasıdır. Sistem, sanatçılar, müşteriler ve yöneticiler arasındaki etkileşimi tek bir platformda birleştirerek eser yönetimi, sergi organizasyonu ve satış süreçlerini daha düzenli, şeffaf ve verimli hale getirir.

---

## 🚀 Proje Hakkında

Bu proje, gerçek bir sanat galerisi iş akışını dijital ortama taşıyarak aşağıdaki süreçleri yönetir:

- Sanat eserlerinin eklenmesi ve yönetimi  
- Sergi oluşturma ve sergilere eser atama  
- Sanatçı ve müşteri etkileşimi  
- Sipariş ve satış süreçlerinin takibi  
- Admin panel üzerinden sistem analizi  

---

## 🛠️ Kullanılan Teknolojiler

- **Backend:** Java 17, Spring Boot (Spring MVC, Spring Web)
- **Frontend:** Thymeleaf, HTML5, CSS3
- **Database:** PostgreSQL (JDBC)
- **Build Tool:** Maven
- **Testing:** JUnit 5

---

## 🧠 Yazılım Mimarisi

Proje **Layered Architecture (Katmanlı Mimari)** ile geliştirilmiştir:

- Controller Layer (HTTP istek yönetimi)
- Service Layer (iş mantığı)
- Repository Layer (veri erişimi)
- Entity Layer (model yapıları)

Ayrıca proje boyunca **OOP prensipleri (Encapsulation, Inheritance, Polymorphism)** ve **SOLID prensipleri** uygulanmıştır.

---

## 💡 Kullanılan Design Patterns

### 🏭 Factory Pattern
Farklı sanat eseri türlerinin (Tablo, Fotoğraf, Seramik vb.) dinamik olarak oluşturulmasını sağlar.

### 🧱 Facade Pattern
Servis katmanlarını tek bir arayüz üzerinden yöneterek sistem karmaşıklığını azaltır.

### 🔄 State Pattern
Sanat eserlerinin yaşam döngüsünü (Sergide / Satışta / Satıldı) nesne tabanlı olarak yönetir.

---

## ⚙️ Temel Özellikler

- Kullanıcı kayıt ve giriş sistemi (Sanatçı / Müşteri / Admin)
- Sanat eseri ekleme, listeleme ve yönetme
- Sergi oluşturma ve eser atama
- Satın alma ve sipariş takibi
- Admin dashboard ile sistem analizi

---

## 🗄️ Veritabanı Yapısı

PostgreSQL kullanılarak tasarlanmıştır.

Ana tablolar:
- Sanatci
- Musteri
- Eser
- Sergi
- Siparis
- Siparis_Detay

<img width="1056" height="610" alt="uml" src="https://github.com/user-attachments/assets/fbaa797f-903a-46b2-b212-b3ec305c7a71" />

---

## 📸 Ekran Görüntüleri

### 🔑 Giriş & Kayıt Ekranı
<img width="1919" height="1141" alt="Ekran görüntüsü 2026-05-31 143739" src="https://github.com/user-attachments/assets/82a8957f-7236-4976-90df-e717e6685a5d" />
<img width="1919" height="1138" alt="Ekran görüntüsü 2026-05-31 143721" src="https://github.com/user-attachments/assets/afc1d193-9d83-45e5-bd1c-cb705dd7617a" />

---

### 🎨 Sanatçı Paneli
<img width="1891" height="1030" alt="Ekran görüntüsü 2026-05-31 143953" src="https://github.com/user-attachments/assets/60dcfa68-e0fd-4fd4-a1c8-20a5308b087f" />
<img width="1900" height="1033" alt="Ekran görüntüsü 2026-05-31 143911" src="https://github.com/user-attachments/assets/957dfe9d-1817-4bd0-8619-2630e2d5c4dd" />

---

### 🛍️ Müşteri Paneli
<img width="1901" height="1023" alt="Ekran görüntüsü 2026-05-31 143842" src="https://github.com/user-attachments/assets/9d538d34-2c9c-43c9-bb27-73dd09135bb9" />
<img width="1904" height="1027" alt="Ekran görüntüsü 2026-05-31 143814" src="https://github.com/user-attachments/assets/ced3c8b8-97ce-4093-839a-e804e011a1b2" />

---

### 📊 Admin Paneli
<img width="1899" height="1026" alt="Ekran görüntüsü 2026-05-31 144110" src="https://github.com/user-attachments/assets/d8ba81ee-bdc0-4ef1-84b9-0a13e081a5f0" />
<img width="1899" height="1031" alt="Ekran görüntüsü 2026-05-31 144040" src="https://github.com/user-attachments/assets/0f773527-e59c-47b5-8cd0-ff92fd1ec5c0" />

---

## 👩🏻‍💻 Geliştirici

Ayşe Yağmur Süzgün
