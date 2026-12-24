package com.fanogroup.kasirseblak;

import android.app.;
import android.os.;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.;
import android.widget.;
import java.text.NumberFormat;
import java.util.*;

public class MainActivity extends Activity {

int biru = Color.rgb(75,180,245);
int ungu = Color.rgb(125,75,210);
int putih = Color.WHITE;
int total = 0;
int transaksi = 0;

LinearLayout halaman, daftar;
TextView totalText, jumlahText;

String[] menu = {
    "Seblak Original",
    "Seblak Ceker",
    "Seblak Komplit",
    "Seblak Seafood",
    "Seblak Tulang",
    "Seblak Mie",
    "Seblak Prasmanan"
};

int[] harga = {
    10000,13000,18000,20000,15000,12000,15000
};

ArrayList<String> keranjang = new ArrayList<>();
ArrayList<Integer> hargaKeranjang = new ArrayList<>();

String rupiah(int n) {
    return NumberFormat.getCurrencyInstance(
        new Locale("id","ID")
    ).format(n).replace(",00","");
}

TextView tulisan(String s,int ukuran,int warna) {
    TextView t = new TextView(this);
    t.setText(s);
    t.setTextSize(ukuran);
    t.setTextColor(warna);
    t.setPadding(12,12,12,12);
    return t;
}

Button tombol(String s) {
    Button b = new Button(this);
    b.setText(s);
    b.setTextColor(putih);
    b.setBackgroundTintList(
        android.content.res.ColorStateList.valueOf(ungu)
    );
    return b;
}

@Override
public void onCreate(Bundle b) {
    super.onCreate(b);

    ScrollView scroll = new ScrollView(this);
    halaman = new LinearLayout(this);
    halaman.setOrientation(1);
    halaman.setPadding(15,15,15,15);
    halaman.setBackgroundColor(Color.rgb(240,247,255));

    TextView header = tulisan(
        "FANO GROUP\nKASIR SEBLAK PRO",
        27,putih
    );
    header.setGravity(Gravity.CENTER);
    header.setTypeface(null,Typeface.BOLD);
    header.setBackgroundColor(biru);
    halaman.addView(header);

    halaman.addView(tulisan(
        "DASHBOARD PENJUALAN",
        20,ungu
    ));

    halaman.addView(tulisan(
        "Selamat Datang di FANO GROUP",
        17,Color.DKGRAY
    ));

    halaman.addView(tulisan(
        "PILIH MENU SEBLAK",
        21,ungu
    ));

    daftar = new LinearLayout(this);
    daftar.setOrientation(1);
    halaman.addView(daftar);

    for(int i=0;i<menu.length;i++) {
        final int posisi=i;

        LinearLayout kartu = new LinearLayout(this);
        kartu.setOrientation(1);
        kartu.setPadding(8,8,8,8);
        kartu.setBackgroundColor(putih);

        kartu.addView(tulisan(
            menu[i],
            18,ungu
        ));

        kartu.addView(tulisan(
            rupiah(harga[i]),
            16,Color.DKGRAY
        ));

        Button tambah = tombol("+ TAMBAH PESANAN");

        tambah.setOnClickListener(v ->
            pilihPesanan(posisi)
        );

        kartu.addView(tambah);
        daftar.addView(kartu);

        View garis = new View(this);
        garis.setBackgroundColor(biru);
        daftar.addView(garis,
            new LinearLayout.LayoutParams(-1,3));
    }

    halaman.addView(tulisan(
        "KERANJANG BELANJA",
        22,ungu
    ));

    jumlahText = tulisan("Jumlah: 0",16,Color.BLACK);
    halaman.addView(jumlahText);

    totalText = tulisan("TOTAL: Rp0",24,ungu);
    halaman.addView(totalText);

    Button bayar = tombol("BAYAR SEKARANG");
    bayar.setOnClickListener(v -> pembayaran());
    halaman.addView(bayar);

    Button hapus = tombol("KOSONGKAN KERANJANG");
    hapus.setOnClickListener(v -> {
        keranjang.clear();
        hargaKeranjang.clear();
        total=0;
        tampilkanTotal();
    });
    halaman.addView(hapus);

    halaman.addView(tulisan(
        "FANO GROUP © 2026",
        14,Color.GRAY
    ));

    scroll.addView(halaman);
    setContentView(scroll);
    tampilkanTotal();
}

void pilihPesanan(int posisi) {
    final String[] level = {
        "Tidak Pedas","Level 1","Level 2",
        "Level 3","Level 4","Level 5"
    };

    final int[] pilihan = {0};

    new AlertDialog.Builder(this)
        .setTitle(menu[posisi])
        .setSingleChoiceItems(level,0,
            (d,w) -> pilihan[0]=w)
        .setPositiveButton("Lanjut",
            (d,w) -> pilihTopping(posisi,pilihan[0]))
        .setNegativeButton("Batal",null)
        .show();
}

void pilihTopping(int posisi,int level) {
    String[] topping = {
        "Tanpa topping",
        "Telur (+Rp3.000)",
        "Sosis (+Rp3.000)",
        "Bakso (+Rp3.000)",
        "Ceker (+Rp5.000)"
    };

    int[] tambahan = {
        0,3000,3000,3000,5000
    };

    final int[] pilihan = {0};

    new AlertDialog.Builder(this)
        .setTitle("Pilih Topping")
        .setSingleChoiceItems(topping,0,
            (d,w) -> pilihan[0]=w)
        .setPositiveButton("Tambah",
            (d,w) -> {
                int biaya = harga[posisi]+tambahan[pilihan[0]];
                String nama = menu[posisi]
                    +" | Level "+level
                    +" | "+topping[pilihan[0]];

                keranjang.add(nama);
                hargaKeranjang.add(biaya);
                total+=biaya;
                tampilkanTotal();
            })
        .setNegativeButton("Batal",null)
        .show();
}

void tampilkanTotal() {
    jumlahText.setText("Jumlah pesanan: "+keranjang.size());
    totalText.setText("TOTAL: "+rupiah(total));

    for(int i=0;i<keranjang.size();i++) {
        // Pesanan tersimpan di keranjang.
    }
}

void pembayaran() {
    if(total==0) {
        Toast.makeText(this,
            "Keranjang masih kosong",
            Toast.LENGTH_SHORT).show();
        return;
    }

    EditText uang = new EditText(this);
    uang.setHint("Masukkan uang pembayaran");
    uang.setInputType(2);

    new AlertDialog.Builder(this)
        .setTitle("Pembayaran "+rupiah(total))
        .setView(uang)
        .setNegativeButton("Batal",null)
        .setPositiveButton("BAYAR",(d,w)->{
            try {
                int dibayar = Integer.parseInt(
                    uang.getText().toString()
                );

                if(dibayar<total) {
                    Toast.makeText(this,
                        "Uang pembayaran kurang",
                        Toast.LENGTH_SHORT).show();
                    return;
                }

                int kembali = dibayar-total;
                transaksi++;

                new AlertDialog.Builder(this)
                    .setTitle("TRANSAKSI BERHASIL")
                    .setMessage(
                        "FANO GROUP\n"+
                        "Total: "+rupiah(total)+
                        "\nDibayar: "+rupiah(dibayar)+
                        "\nKembalian: "+rupiah(kembali)
                    )
                    .setPositiveButton("SELESAI",(x,y)->{
                        keranjang.clear();
                        hargaKeranjang.clear();
                        total=0;
                        tampilkanTotal();
                    }).show();

            } catch(Exception e) {
                Toast.makeText(this,
                    "Masukkan nominal pembayaran",
                    Toast.LENGTH_SHORT).show();
            }
        }).show();
}

}
