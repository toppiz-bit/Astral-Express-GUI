# Astral Express

Simulasi pemesanan tiket untuk latihan PBO pertemuan 10 tentang penanganan kejadian di Java Swing.

![Contoh pemesanan](docs/gui.png)

## Menjalankan program

Buka folder proyek di VS Code dan jalankan Main.java dengan JDK terpasang. Alternatif melalui terminal di folder proyek.

```sh
javac Main.java Loket.java
java Main
```

Pilih tujuan, isi nama, lalu atur jumlah tiket dari 1 sampai 10. Klik **Pesan tiket** atau tekan **Enter** di kolom nama. **Reset** mengembalikan formulir ke kondisi awal tanpa menghapus riwayat. Riwayat hilang ketika jendela ditutup.

## Cara menjelaskan kode

Main.java membuka jendela. Loket.java menyusun komponen dan menangani tindakan pengguna.

| Slide | Penerapan |
|---|---|
| 28 | FlowLayout menyusun tombol dalam baris. |
| 48–49 | Loket menerapkan ActionListener. Semua tombol terhubung ke objek yang sama melalui addActionListener(this). |
| 54 | Tombol tambah dan kurang mengubah jumlah tiket. JLabel menampilkan hasil perhitungan. |
| 55 | Tombol pesan dan Enter menjalankan proses yang sama. JTextArea menyimpan tampilan riwayat melalui append(). |

### Contoh saat presentasi

Ketika tombol tambah diklik, tombol itu menjadi sumber kejadian. Swing membuat ActionEvent dan memanggil actionPerformed. Program memeriksa e.getSource() untuk mengetahui tombol yang diklik. Jika jumlah masih di bawah 10, jumlah bertambah satu. Metode tampilkanTotal() memperbarui label. Misalnya, dua tiket Penacony menghasilkan 2 × 2500 = 5000 Cr.
