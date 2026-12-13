# OrderHub

Bayilerin güncel stoğu görüp sipariş verebildiği, B2B stok ve sipariş yönetimi için modüler monolit.

## Gereksinimler

- JDK 25 (`JAVA_HOME` JDK 25'i göstermeli)
- Docker (Compose v2 ile)

Maven kurmak gerekmez; `mvnw` doğru sürümü indirir.

## Çalıştırma

```bash
# 1. Ayarlar: .env dosyasını oluştur ve şifreyi değiştir
cd ops
cp .env.example .env

# 2. PostgreSQL
docker compose up -d

# 3. Uygulama (tablo şemasını Flyway oluşturur)
cd ../backend
./mvnw spring-boot:run
```

Windows PowerShell'de `./mvnw` yerine `.\mvnw.cmd` kullan.

Kontrol:

- <http://localhost:8080/actuator/health> → `{"status":"UP"}`
- <http://localhost:8080/api/products> → `[]`

PostgreSQL, yerel bir kurulumla çakışmaması için varsayılan olarak 5433 portundan açılır (`ops/.env` içindeki `POSTGRES_PORT`).

## Test

```bash
cd backend
./mvnw verify
```

Testler Testcontainers ile gerçek PostgreSQL üzerinde çalışır. Docker açık olmalı; `.env` ya da compose gerekmez.

## Sürümler

| Bileşen | Sürüm |
| --- | --- |
| Java | 25 |
| Spring Boot | 4.2.0 |
| PostgreSQL | 17 |
| Maven (wrapper) | 3.9.16 |

Maven 3.10, IntelliJ IDEA 2026.2'nin Maven senkronizasyonunu bozduğu için 3.9.x kullanılıyor.

## Klasörler

| Klasör | İçerik |
| --- | --- |
| `backend/` | Spring Boot uygulaması |
| `frontend/` | React arayüzü (henüz boş) |
| `docs/` | ADR'ler, notlar, postmortem'ler |
| `ops/` | Docker Compose ve ortam ayarları |
