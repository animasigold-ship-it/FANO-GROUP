package com.fanogroup.kasirseblak;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.text.InputType;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ArrayList;

public class MainActivity extends Activity {

int merah = Color.rgb(190, 20, 35);
int total = 0;
ArrayList<String> keranjang = new ArrayList<>();
ArrayList<Integer> hargaKeranjang = new ArrayList<>();

String[] menu = {
    "Seblak Original",
    "Seblak Ceker",
    "Seblak Komplit",
    "Seblak Seafood",
    "Seblak Tulang",
    "Seblak Mie"
};

int[] harga = {10000, 13000, 18000, 20000, 15000, 12000};

LinearLayout halaman;
TextView totalText;

String rupiah(int nilai) {
    return NumberFormat.getCurrencyInstance(
        new Locale("id", "ID")
    ).format(nilai).replace(",00", "");
}

@Override
public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);

    ScrollView scroll = new ScrollView(this);
    halaman = new LinearLayout(this);
    halaman.setOrientation(LinearLayout.VERTICAL);
    halaman.setPadding(20, 20, 20, 20);
    halaman.setBackgroundColor(Color.WHITE);

    TextView judul = new TextView(this);
    judul.setText("FANO GROUP");
    judul.setTextSize(30);
    judul.setTextColor(Color.WHITE);
    judul.setGravity(Gravity.CENTER);
    judul.setBackgroundColor(merah);
    judul.setPadding(10, 25, 10, 25);
    halaman.addView(judul);

    TextView sub = new TextView(this);
    sub.setText("KASIR SEBLAK");
    sub.setTextSize(18);
    sub.setTextColor(merah);
    sub.setGravity(Gravity.CENTER);
    halaman.addView(sub);

    TextView pilih = new TextView(this);
    pilih.setText("DAFTAR MENU");
    pilih.setTextSize(22);
    pilih.setTextColor(merah);
    halaman.addView(pilih);

    for (int i = 0; i < menu.length; i++) {
        final int posisi = i;

        Button tombol = new Button(this);
        tombol.setText(menu[i] + " - " + rupiah(harga[i]));
        tombol.setTextColor(Color.WHITE);
        tombol.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(merah)
        );

        tombol.setOnClickListener(v -> {
            keranjang.add(menu[posisi]);
            hargaKeranjang.add(harga[posisi]);
            total += harga[posisi];
            tampilkanKeranjang();
        });

        halaman.addView(tombol);
    }

    TextView keranjangJudul = new TextView(this);
    keranjangJudul.setText("KERANJANG BELANJA");
    keranjangJudul.setTextSize(22);
    keranjangJudul.setTextColor(merah);
    halaman.addView(keranjangJudul);

    totalText = new TextView(this);
    totalText.setTextSize(22);
    totalText.setTextColor(merah);
    halaman.addView(totalText);

    Button bayar = new Button(this);
    bayar.setText("BAYAR SEKARANG");
    bayar.setOnClickListener(v -> pembayaran());
    halaman.addView(bayar);

    scroll.addView(halaman);
    setContentView(scroll);

    tampilkanKeranjang();
}

void tampilkanKeranjang() {
    totalText.setText("Total: " + rupiah(total));
}

void pembayaran() {
    if (total == 0) {
        Toast.makeText(this, "Keranjang kosong",
            Toast.LENGTH_SHORT).show();
        return;
    }

    EditText uang = new EditText(this);
    uang.setHint("Masukkan uang pembayaran");
    uang.setInputType(InputType.TYPE_CLASS_NUMBER);

    new android.app.AlertDialog.Builder(this)
        .setTitle("Total " + rupiah(total))
        .setView(uang)
        .setNegativeButton("Batal", null)
        .setPositiveButton("Bayar", (dialog, which) -> {
            try {
                int dibayar = Integer.parseInt(
                    uang.getText().toString()
                );

                if (dibayar < total) {
                    Toast.makeText(this, "Uang kurang",
                        Toast.LENGTH_SHORT).show();
                    return;
                }

                int kembalian = dibayar - total;

                new android.app.AlertDialog.Builder(this)
                    .setTitle("Pembayaran Berhasil")
                    .setMessage("Kembalian: " + rupiah(kembalian))
                    .setPositiveButton("Selesai", (d, w) -> {
                        keranjang.clear();
                        hargaKeranjang.clear();
                        total = 0;
                        tampilkanKeranjang();
                    }).show();

            } catch (Exception e) {
                Toast.makeText(this, "Masukkan jumlah uang",
                    Toast.LENGTH_SHORT).show();
            }
        }).show();
}

}
