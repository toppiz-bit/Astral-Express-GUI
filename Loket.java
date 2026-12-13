import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Loket extends JPanel implements ActionListener {
    JTextField nama = new JTextField(14);
    JButton herta = new JButton("Herta Space Station");
    JButton jarilo = new JButton("Jarilo-VI");
    JButton luofu = new JButton("Xianzhou Luofu");
    JButton penacony = new JButton("Penacony");
    JButton kurang = new JButton("-");
    JButton tambah = new JButton("+");
    JButton pesan = new JButton("Pesan tiket");
    JButton reset = new JButton("Reset");
    JLabel info = new JLabel();
    JTextArea riwayat = new JTextArea(7, 52);

    String tujuan = "Herta Space Station";
    int harga = 1000;
    int jumlah = 1;

    public Loket() {
        setLayout(new BorderLayout());
        JLabel judul = new JLabel("ASTRAL EXPRESS", JLabel.CENTER);
        judul.setFont(new Font("Serif", Font.BOLD, 32));
        judul.setForeground(new Color(255, 218, 143));
        setBackground(new Color(24, 33, 66));
        add(judul, BorderLayout.NORTH);

        JPanel rute = new JPanel(new FlowLayout());
        rute.add(herta);
        rute.add(jarilo);
        rute.add(luofu);
        rute.add(penacony);

        JPanel form = new JPanel(new FlowLayout());
        form.add(new JLabel("Nama"));
        form.add(nama);
        form.add(kurang);
        form.add(tambah);
        pesan.setBackground(new Color(255, 218, 143));
        form.add(pesan);
        form.add(reset);

        JPanel tengah = new JPanel(new BorderLayout());
        tengah.add(rute, BorderLayout.NORTH);
        tengah.add(form, BorderLayout.CENTER);
        tengah.add(info, BorderLayout.SOUTH);
        add(tengah, BorderLayout.CENTER);
        riwayat.setEditable(false);
        add(new JScrollPane(riwayat), BorderLayout.SOUTH);

        // Daftarkan semua sumber event ke listener yang sama.
        herta.addActionListener(this);
        jarilo.addActionListener(this);
        luofu.addActionListener(this);
        penacony.addActionListener(this);
        kurang.addActionListener(this);
        tambah.addActionListener(this);
        pesan.addActionListener(this);
        reset.addActionListener(this);
        nama.addActionListener(this);
        tampilkanTotal();
    }

    void tampilkanTotal() {
        info.setText("   " + tujuan + "   |   " + jumlah + " tiket   |   Total " + jumlah * harga + " Cr");
    }

    public void actionPerformed(ActionEvent e) {
        Object sumber = e.getSource();
        if (sumber == herta) {
            tujuan = herta.getText();
            harga = 1000;
        } else if (sumber == jarilo) {
            tujuan = jarilo.getText();
            harga = 1500;
        } else if (sumber == luofu) {
            tujuan = luofu.getText();
            harga = 2000;
        } else if (sumber == penacony) {
            tujuan = penacony.getText();
            harga = 2500;
        } else if (sumber == tambah && jumlah < 10) {
            jumlah++;
        } else if (sumber == kurang && jumlah > 1) {
            jumlah--;
        } else if (sumber == reset) {
            nama.setText("");
            tujuan = herta.getText();
            harga = 1000;
            jumlah = 1;
        } else if (sumber == pesan || sumber == nama) {
            if (nama.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Isi nama penumpang dahulu.");
                return;
            }
            riwayat.append(nama.getText() + "   |   " + tujuan + "   |   "
                    + jumlah + " tiket   |   " + jumlah * harga + " Cr\n");
            nama.setText("");
            jumlah = 1;
        }
        tampilkanTotal();
    }
}
