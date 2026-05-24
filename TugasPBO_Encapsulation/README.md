# Tugas PBO - Encapsulation
**Mata Kuliah:** Pemrograman Berorientasi Objek  
**Sesi:** IV (Empat)  
**Dosen:** Yulhan Wahyudin, M.Kom

---

## 📁 Struktur File

```
TugasPBO_Encapsulation/
└── src/
    ├── Person.java     ← Base class (superclass)
    ├── Student.java    ← Subclass dari Person
    ├── Teacher.java    ← Subclass dari Person
    └── Main.java       ← Class utama dengan Scanner
```

---

## 🛠️ Langkah-Langkah Setup di VSCode

### 1. Install Prasyarat

**a. Install Java JDK (jika belum)**
- Unduh dari: https://www.oracle.com/java/technologies/downloads/
- Pilih versi **JDK 17** atau lebih baru
- Ikuti installer, lalu pastikan Java sudah terinstall:
  ```
  java -version
  javac -version
  ```

**b. Install VSCode (jika belum)**
- Unduh dari: https://code.visualstudio.com/

**c. Install Extension Java di VSCode**
- Buka VSCode → tekan `Ctrl+Shift+X`
- Cari: **"Extension Pack for Java"** (by Microsoft)
- Klik **Install**

---

### 2. Buka Project di VSCode

1. Ekstrak / pindahkan folder `TugasPBO_Encapsulation` ke lokasi yang diinginkan  
   (contoh: `C:\Users\NamaKamu\Documents\TugasPBO_Encapsulation`)
2. Buka VSCode
3. Klik **File → Open Folder**
4. Pilih folder `TugasPBO_Encapsulation`
5. VSCode akan otomatis mendeteksi project Java

---

### 3. Jalankan Program

**Cara 1 — Tombol Run (paling mudah):**
1. Buka file `src/Main.java`
2. Klik tombol ▶ **Run** di kanan atas VSCode
3. Program akan berjalan di terminal bawah

**Cara 2 — Via Terminal:**
1. Buka terminal di VSCode: `Ctrl + `` ` (backtick)
2. Masuk ke folder src:
   ```bash
   cd src
   ```
3. Compile semua file:
   ```bash
   javac Person.java Student.java Teacher.java Main.java
   ```
4. Jalankan:
   ```bash
   java Main
   ```

---

### 4. Cara Pakai Program

Saat program berjalan, akan muncul menu:

```
=========================================
  SIMULASI PROGRAM ENCAPSULATION - PBO  
=========================================

------ MENU UTAMA ------
1. Simulasi Mahasiswa
2. Simulasi Dosen
3. Simulasi Lengkap (Mahasiswa + Dosen)
0. Keluar
------------------------
Pilih menu:
```

- **Menu 1** → Input data mahasiswa, tambah mata kuliah & nilai, lihat rata-rata
- **Menu 2** → Input data dosen, tambah/hapus mata kuliah yang diampu
- **Menu 3** → Simulasi otomatis lengkap (mahasiswa + dosen + uji semua fitur)

---

## 📊 Diagram UML yang Diimplementasikan

```
            Person
         ─────────────
         -name: String
         -address: String
         ─────────────
         +Person(name, address)
         +getName(): String
         +getAddress(): String
         +setAddress(address): void
         +toString(): String
              ▲
       ───────┴───────
       │               │
   Student           Teacher
   ──────────       ──────────
   -numCourses      -numCourses
   -courses[]       -courses[]
   -grades[]
   ──────────       ──────────
   +addCourseGrade()  +addCourse(): boolean
   +printGrades()     +removeCourse(): boolean
   +getAverageGrade() +tpString(): String
   +toString()        +toString()
```

---

## 📝 Fitur yang Diimplementasikan

| Fitur | Keterangan |
|-------|-----------|
| Encapsulation | Semua atribut `private`, akses via getter/setter |
| Inheritance | `Student` & `Teacher` extends `Person` |
| `addCourseGrade()` | Tambah matkul + nilai ke Student |
| `printGrades()` | Tampilkan daftar nilai |
| `getAverageGrade()` | Hitung rata-rata nilai (double) |
| `addCourse()` | Tambah matkul ke Teacher, return false jika duplikat |
| `removeCourse()` | Hapus matkul dari Teacher, return false jika tidak ada |
| `toString()` | Override di semua class |
| `tpString()` | Format "Teacher: name(address)" |
| Scanner Input | Input interaktif via keyboard |

---

## 💡 Tips Upload ke GitHub

1. Buat akun di https://github.com (jika belum punya)
2. Buat repository baru (klik **+** → **New repository**)
3. Di VSCode, buka terminal dan jalankan:
   ```bash
   git init
   git add .
   git commit -m "Tugas PBO Encapsulation - Sesi 4"
   git branch -M main
   git remote add origin https://github.com/USERNAME/NAMA-REPO.git
   git push -u origin main
   ```
4. Copy link repository dan kumpulkan ke dosen
