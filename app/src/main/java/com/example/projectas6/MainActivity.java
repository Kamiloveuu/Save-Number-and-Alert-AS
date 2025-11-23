package com.example.projectas6;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {


    private TextInputEditText inputNumber;
    private AutoCompleteTextView jenisNomorDropdown;
    private Button buttonSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        inputNumber = findViewById(R.id.inputNumber);
        jenisNomorDropdown = findViewById(R.id.jenisNomorDropdown);
        buttonSubmit = findViewById(R.id.button_submit);


        setupDropdownMenu();

        buttonSubmit.setOnClickListener(v -> processInput());
    }

    private void setupDropdownMenu() {
        String[] jenisNomorItems = new String[]{"Pribadi", "Rumah", "Kantor", "Sekolah"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                jenisNomorItems
        );
        jenisNomorDropdown.setAdapter(adapter);
    }

    private void processInput() {
        String nomorTelepon = inputNumber.getText().toString().trim();
        String jenisNomor = jenisNomorDropdown.getText().toString().trim();

        if (nomorTelepon.isEmpty()) {
            inputNumber.setError("Nomor telepon tidak boleh kosong!");
            return;
        }

        if (jenisNomor.isEmpty()) {
            Toast.makeText(this, "Silakan pilih jenis nomor", Toast.LENGTH_SHORT).show();
            return;
        }

        // Ganti pemanggilan notifikasi dengan dialog konfirmasi
        showConfirmationDialog(nomorTelepon, jenisNomor);
    }

    /**
     * Membangun dan menampilkan AlertDialog untuk konfirmasi.
     */
    private void showConfirmationDialog(String nomorTelepon, String jenisNomor) {
        // 1. Buat builder untuk AlertDialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        // 2. Atur judul dan pesan dialog
        builder.setTitle("Konfirmasi");
        builder.setMessage("Nomor Telepon : " + nomorTelepon + " adalah No Telepon " + jenisNomor + ". Simpan nomor ini?");

        // 3. Atur tombol positif ("Confirm" / "Simpan")
        builder.setPositiveButton("Simpan", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Logika yang dijalankan saat tombol "Simpan" diklik
                Toast.makeText(MainActivity.this, "Nomor " + nomorTelepon + " berhasil disimpan!", Toast.LENGTH_SHORT).show();
                // Anda bisa menambahkan logika penyimpanan data ke database di sini
            }
        });

        // 4. Atur tombol negatif ("Cancel" / "Batal")
        builder.setNegativeButton("Batal", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                // Logika yang dijalankan saat tombol "Batal" diklik
                dialog.dismiss(); // Menutup dialog
                Toast.makeText(MainActivity.this, "Penyimpanan dibatalkan", Toast.LENGTH_SHORT).show();
            }
        });

        AlertDialog dialog = builder.create();
        dialog.show();
    }
}
