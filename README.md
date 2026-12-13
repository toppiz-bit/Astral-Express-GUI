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

## Penerapan yang digunakan

Main.java membuka jendela. Loket.java menyusun komponen dan menangani tindakan pengguna.
| Penerapan |
|---|
| FlowLayout menyusun tombol dalam baris. |
| Loket menerapkan ActionListener. Semua tombol terhubung ke objek yang sama melalui addActionListener(this). |
| Tombol tambah dan kurang mengubah jumlah tiket. JLabel menampilkan hasil perhitungan. |
| Tombol pesan dan Enter menjalankan proses yang sama. JTextArea menyimpan tampilan riwayat melalui append(). |

