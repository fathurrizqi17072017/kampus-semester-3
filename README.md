# kampus-semester-3

Kumpulan kode praktikum dan tugas mata kuliah semester 3 — Program Studi Teknologi Informasi, Universitas Brawijaya.

## Isi repo

| Folder | Mata Kuliah | Bahasa | Isi |
| --- | --- | --- | --- |
| `algoritma-struktur-data/` | Algoritma dan Struktur Data | Java | AVL Tree, Queue (array & doubly linked list), Graph, Binary Tree |
| `pengembangan-aplikasi-web/` | Pengembangan Aplikasi Web | PHP, HTML/JS, Java | Latihan form, session, cookie, upload file, dan Java JDBC (MySQL) |
| `pemrograman-sql/` | Pemrograman SQL | SQL | Query database `booksales`: join, union, subquery, stored procedure |
| `jaringan-komputer/` | Jaringan Komputer | Python | TCP & UDP client (socket) |
| `dpsi-web-booking/` | Dasar Pengembangan Sistem Informasi | HTML | UI web booking servis bengkel motor (satu file) |

## Cara menjalankan

- **Java** — `javac NamaFile.java` lalu `java NamaFile` (butuh JDK 17+)
- **PHP** — taruh di folder `htdocs` (XAMPP/Laragon), buka lewat `http://localhost/...`
- **SQL** — import file `.sql` ke MySQL/MariaDB (mis. `mysql -u root -p < booksales_db.sql`)
- **Python** — `python tcp-client.py` (butuh Python 3)
- **HTML** — buka langsung di browser

## Catatan

Hanya file kode yang di-commit. Laporan, materi kuliah, file build (`.class`, `.jar`), dan arsip `.zip` tidak disertakan.
