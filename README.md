# Tugas Praktikum 5 DPBO 2025

Zharfan Faza Wibawa - 2403995

Ilmu Komputer C1

Universitas Pendidikan Indonesia

# 📝 Janji

Saya Zharfan Faza Wibawa dengan NIM 2403995 mengerjakan Tugas Praktikum 5 dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk keberkahanNya maka saya tidak melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.

# 💡 Desain Program

Program ini merupakan aplikasi CRUD (Create, Read, Update, Delete) berbasis Java Swing untuk mengelola data perangkat elektronik berupa Laptop, Handphone, dan Desktop yang dihubungkan langsung ke dalam database.

### 1. Class Product

Class ini merepresentasikan data produk.
Atribut yang digunakan adalah:

id → ID unik produk

nama → Nama produk

harga → Harga produk

os → Sistem operasi yang digunakan

kategori → Jenis produk (Laptop, Handphone, atau Desktop)

Terdapat constructor, serta getter dan setter untuk setiap atribut agar data dapat diakses dan dimodifikasi.

### 2. Class Product Menu (Extends JFrame)

Class ini berfungsi sebagai Graphical User Interface (GUI) dari program dan mengatur seluruh proses CRUD.

Fitur utama:

- Menampilkan daftar produk dalam bentuk tabel
- Menambahkan produk baru (Add)
- Mengubah data produk (Update)
- Menghapus produk (Delete)
- Membersihkan form input (Cancel)

Komponen GUI:

- TextField untuk input: ID, Nama, Harga, dan OS
- ComboBox untuk memilih kategori (Laptop, Handphone, Desktop)
- Tabel produk
- Tombol aksi: Add/Update, Delete, dan Cancel

### 3. Desain GUI

<div align="center">
    <img src="dokumentasi/gui.png" alt="Foto Design GUI">
</div>

# 🔄 Alur Program

### 1. Tampilan Utama

Menampilkan seluruh data produk yang sudah ada di dalam list (dihardcode pada method populateList()).

### 2. Menambahkan Data

User mengisi form produk dan menekan tombol Add.
Program akan memvalidasi agar:

Semua field terisi

ID dan Nama tidak duplikat
Jika valid, produk ditambahkan ke dalam list dan tabel akan diperbarui.

### 3. Mengubah Data (Update)

User memilih salah satu data produk di tabel.
Data akan muncul di form input. Setelah diedit, user dapat menekan tombol Update untuk menyimpan perubahan.

### 4. Menghapus Data (Delete)

User memilih data pada tabel, lalu menekan tombol Delete.
Program akan menampilkan popup konfirmasi sebelum data dihapus dari list.

### 5. Membersihkan Form (Cancel)

Tombol Cancel digunakan untuk mengosongkan seluruh field dan mengembalikan form ke mode “Add”.

# 📸 Dokumentasi

### 1. Add

   <img src="dokumentasi/add.gif" height="500">
   <br>

### 2. Update

   <img src="dokumentasi/update.gif" height="500">
   <br>

### 3. Delete

   <img src="dokumentasi/delete.gif" height="500">
   <br>
