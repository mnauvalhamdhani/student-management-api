<div align="center">

# 🎓 Student Management API

**RESTful API modern & ringan untuk manajemen data mahasiswa berbasis Spring Boot 3, Spring Data JPA, dan H2 Database.**

[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/projects/jdk/17/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Spring Data JPA](https://img.shields.io/badge/Spring%20Data%20JPA-Hibernate-59666C?style=for-the-badge&logo=hibernate&logoColor=white)](https://spring.io/projects/spring-data-jpa)
[![H2 Database](https://img.shields.io/badge/H2%20Database-In--Memory-0000BB?style=for-the-badge&logo=databricks&logoColor=white)](https://www.h2database.com/)
[![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)

[✨ Fitur](#-fitur-utama) · [🏗️ Arsitektur](#%EF%B8%8F-arsitektur-aplikasi) · [🚀 Quick Start](#-quick-start) · [🔌 API Playground](#-api-endpoints--playground) · [🗄️ Database & Seed](#%EF%B8%8F-database--data-awal) · [📁 Struktur](#-struktur-proyek)

</div>

---

> [!TIP]
> Proyek ini menggunakan **H2 In-Memory Database** dengan data awal otomatis (`data.sql`), sehingga bisa langsung dijalankan dan diuji tanpa perlu instalasi MySQL atau PostgreSQL terlebih dahulu.

## ✨ Fitur Utama

| Kategori | Deskripsi |
| :--- | :--- |
| 🔄 **Full CRUD** | Tambah, lihat semua, lihat detail by ID, perbarui, dan hapus data mahasiswa |
| 🛡️ **Validasi Input Ketat** | Validasi Jakarta Validation (`@NotBlank`, `@Email`, `@Min(17)`) beserta pengecekan email unik |
| 🔍 **Pencarian & Filter** | Pencarian nama *case-insensitive* (*partial match*) dan filter berdasarkan jurusan |
| ⚠️ **Global Error Handling** | Format JSON error yang konsisten dan informatif (`400 Bad Request`, `404 Not Found`) |
| 🌐 **CORS Ready** | Dilengkapi `@CrossOrigin(origins = "*")` agar siap dihubungkan ke frontend mana saja |
| 🖥️ **H2 Web Console** | Antarmuka browser bawaan untuk inspeksi tabel `students` secara langsung |

---

## 🏗️ Arsitektur Aplikasi

Diagram alur pemrosesan *request* dan penanganan *error* pada aplikasi:

```mermaid
flowchart LR
    Client(["🌐 Client / Frontend"]) -->|HTTP JSON| Ctrl["StudentController<br/>/api/v1/students"]
    Ctrl -->|Validasi @Valid| Svc["StudentService<br/>Business Logic & Cek Email"]
    Svc -->|JPA Query| Repo["StudentRepository<br/>JpaRepository"]
    Repo -->|SQL| DB[("🗄️ H2 Database<br/>mem:studentdb")]
    Ctrl -.->|Exception| Err["GlobalExceptionHandler<br/>@RestControllerAdvice"]
    Svc -.->|EntityNotFound / IllegalArg| Err
    Err -.->|JSON Error 400 / 404| Client
```

<details>
<summary><b>🛠️ Detail Tech Stack & Dependensi (klik untuk buka)</b></summary>

| Komponen | Teknologi / Versi | Peran |
| :--- | :--- | :--- |
| Bahasa | **Java 17** | Runtime & fitur bahasa modern |
| Framework | **Spring Boot 3.2.5** | Web MVC REST API & auto-configuration |
| ORM & Persistence | **Spring Data JPA** | Abstraksi repository & Hibernate dialect |
| Database | **H2 Database** | Database in-memory (`jdbc:h2:mem:studentdb`) |
| Validasi | **Spring Boot Starter Validation** | Bean validation pada entity `Student` |
| Utilitas | **Lombok** | Boilerplate reduction (`@Data`, `@RequiredArgsConstructor`) |
| Build Tool | **Apache Maven** | Manajemen dependensi & lifecycle build |
| Testing | **Spring Boot Starter Test** | JUnit 5 & Spring context testing |

</details>

---

## 🚀 Quick Start

### Prasyarat
- **Java Development Kit (JDK) 17** atau lebih baru
- **Apache Maven 3.8+** (atau jalankan langsung via IDE seperti IntelliJ IDEA / VS Code)

### 1. Clone Repositori
```bash
git clone https://github.com/mnauvalhamdhani/student-management-api.git
cd student-management-api
```

### 2. Jalankan Aplikasi
```bash
mvn spring-boot:run
```

> [!NOTE]
> Aplikasi akan berjalan di `http://localhost:8080` dengan base endpoint `http://localhost:8080/api/v1/students`.

<details>
<summary><b>🧪 Menjalankan Build & Unit Test (klik untuk buka)</b></summary>

```bash
# Menjalankan unit test
mvn test

# Mem-package aplikasi menjadi JAR
mvn clean package
java -jar target/student-api-1.0.0.jar
```

</details>

---

## 🔌 API Endpoints & Playground

Base URL: `http://localhost:8080/api/v1/students`

| Method | Endpoint | Deskripsi | Status Sukses |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/v1/students` | Mengambil seluruh data mahasiswa | `200 OK` |
| `GET` | `/api/v1/students/{id}` | Mengambil detail mahasiswa berdasarkan ID | `200 OK` |
| `POST` | `/api/v1/students` | Menambahkan mahasiswa baru | `201 Created` |
| `PUT` | `/api/v1/students/{id}` | Memperbarui data mahasiswa berdasarkan ID | `200 OK` |
| `DELETE` | `/api/v1/students/{id}` | Menghapus mahasiswa berdasarkan ID | `200 OK` |
| `GET` | `/api/v1/students/search?name={nama}` | Mencari mahasiswa berdasarkan nama | `200 OK` |
| `GET` | `/api/v1/students/major/{major}` | Memfilter mahasiswa berdasarkan jurusan | `200 OK` |

### 📦 Skema Model & Aturan Validasi (`Student`)

<details>
<summary><b>📋 Klik untuk melihat field, tipe data, dan aturan validasi</b></summary>

| Field | Tipe | Aturan Validasi | Keterangan |
| :--- | :--- | :--- | :--- |
| `id` | `Long` | Auto-generated (`IDENTITY`) | Primary key tabel `students` |
| `name` | `String` | `@NotBlank` | Pesan: `"Nama tidak boleh kosong"` |
| `email` | `String` | `@NotBlank`, `@Email`, `unique = true` | Pesan: `"Format email tidak valid"` / `"Email tidak boleh kosong"` |
| `major` | `String` | `@NotBlank` | Pesan: `"Jurusan tidak boleh kosong"` |
| `age` | `Integer` | `@Min(17)` | Pesan: `"Umur minimal 17 tahun"` |
| `createdAt` | `LocalDateTime` | Otomatis via `@PrePersist` | Tersimpan di kolom `created_at` |

</details>

### 🧪 Contoh Request & Response Interaktif

Klik setiap endpoint di bawah untuk menyalin perintah `curl` dan melihat contoh respons JSON-nya:

<details>
<summary><b>🟢 GET — Ambil Semua Mahasiswa (<code>/api/v1/students</code>)</b></summary>

**Request:**
```bash
curl -X GET http://localhost:8080/api/v1/students
```

**Response (`200 OK`):**
```json
[
  {
    "id": 1,
    "name": "Budi Santoso",
    "email": "budi@email.com",
    "major": "Teknik Informatika",
    "age": 21,
    "createdAt": "2026-08-26T20:17:00"
  }
]
```

</details>

<details>
<summary><b>🟢 GET — Ambil Mahasiswa by ID & Pencarian / Filter</b></summary>

**Ambil berdasarkan ID:**
```bash
curl -X GET http://localhost:8080/api/v1/students/1
```

**Cari berdasarkan nama (partial match, case-insensitive):**
```bash
curl -X GET "http://localhost:8080/api/v1/students/search?name=budi"
```

**Filter berdasarkan jurusan:**
```bash
curl -X GET "http://localhost:8080/api/v1/students/major/Teknik%20Informatika"
```

</details>

<details>
<summary><b>🟡 POST — Tambah Mahasiswa Baru (<code>/api/v1/students</code>)</b></summary>

**Request:**
```bash
curl -X POST http://localhost:8080/api/v1/students \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Dedi Pratama",
    "email": "dedi@email.com",
    "major": "Teknik Informatika",
    "age": 21
  }'
```

**Response (`201 Created`):**
```json
{
  "id": 4,
  "name": "Dedi Pratama",
  "email": "dedi@email.com",
  "major": "Teknik Informatika",
  "age": 21,
  "createdAt": "2026-08-26T20:25:10.123456"
}
```

</details>

<details>
<summary><b>🔵 PUT — Update Data Mahasiswa (<code>/api/v1/students/{id}</code>)</b></summary>

**Request:**
```bash
curl -X PUT http://localhost:8080/api/v1/students/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Budi Santoso Updated",
    "email": "budi@email.com",
    "major": "Teknik Informatika",
    "age": 22
  }'
```

**Response (`200 OK`):**
```json
{
  "id": 1,
  "name": "Budi Santoso Updated",
  "email": "budi@email.com",
  "major": "Teknik Informatika",
  "age": 22,
  "createdAt": "2026-08-26T20:17:00"
}
```

</details>

<details>
<summary><b>🔴 DELETE — Hapus Mahasiswa (<code>/api/v1/students/{id}</code>)</b></summary>

**Request:**
```bash
curl -X DELETE http://localhost:8080/api/v1/students/1
```

**Response (`200 OK`):**
```json
{
  "message": "Mahasiswa berhasil dihapus",
  "status": "success"
}
```

</details>

<details>
<summary><b>⚠️ Contoh Error Response (400 Validasi, Email Duplikat, 404 Not Found)</b></summary>

**1. Validasi Field Gagal (`400 Bad Request`):**
```json
{
  "timestamp": "2026-08-26T20:30:00.123456",
  "status": 400,
  "error": "Validation Failed",
  "errors": {
    "email": "Format email tidak valid",
    "age": "Umur minimal 17 tahun"
  }
}
```

**2. Email Sudah Terdaftar (`400 Bad Request`):**
```json
{
  "timestamp": "2026-08-26T20:31:00.123456",
  "status": 400,
  "error": "Bad Request",
  "message": "Email sudah terdaftar"
}
```

**3. ID Mahasiswa Tidak Ditemukan (`404 Not Found`):**
```json
{
  "timestamp": "2026-08-26T20:32:00.123456",
  "status": 404,
  "error": "Not Found",
  "message": "Mahasiswa dengan ID 99 tidak ditemukan"
}
```

</details>

---

## 🗄️ Database & Data Awal

Aplikasi otomatis mengisi 3 data sampel dari `src/main/resources/data.sql` saat startup (`spring.sql.init.mode=always`).

<details>
<summary><b>📊 Lihat Data Awal (<code>data.sql</code>) & Panduan H2 Console</b></summary>

### Data Sampel Mahasiswa
| ID | Nama | Email | Jurusan | Umur |
| :---: | :--- | :--- | :--- | :---: |
| `1` | Budi Santoso | `budi@email.com` | Teknik Informatika | `21` |
| `2` | Ani Wijaya | `ani@email.com` | Sistem Informasi | `20` |
| `3` | Citra Lestari | `citra@email.com` | Teknik Komputer | `22` |

### Akses H2 Console
Buka browser ke: `http://localhost:8080/h2-console`

| Konfigurasi | Nilai |
| :--- | :--- |
| **JDBC URL** | `jdbc:h2:mem:studentdb` |
| **Username** | `sa` |
| **Password** | *(kosongkan)* |

</details>

---

## 📁 Struktur Proyek

```text
student-api/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/com/example/studentapi/
    │   │   ├── StudentApiApplication.java          # Entry point Spring Boot
    │   │   ├── controller/
    │   │   │   ├── StudentController.java          # REST endpoints (/api/v1/students)
    │   │   │   └── GlobalExceptionHandler.java     # Centralized JSON error handler
    │   │   ├── model/
    │   │   │   └── Student.java                    # Entity JPA & validasi input
    │   │   ├── repository/
    │   │   │   └── StudentRepository.java          # Spring Data JPA queries
    │   │   └── service/
    │   │       └── StudentService.java             # Business logic & validasi email unik
    │   └── resources/
    │       ├── application.properties              # Konfigurasi server, JPA & H2
    │       └── data.sql                            # Seed data awal mahasiswa
    └── test/
        └── java/com/example/studentapi/
            └── StudentApiApplicationTests.java     # Context load test
```

---

## 📝 Lisensi

Proyek ini bersifat terbuka dan dapat digunakan sebagai referensi belajar maupun starter REST API dengan Spring Boot.

<div align="center">

**[⬆ Kembali ke atas](#-student-management-api)**

Dibuat dengan ❤️ oleh [@mnauvalhamdhani](https://github.com/mnauvalhamdhani) menggunakan Spring Boot 3

</div>
