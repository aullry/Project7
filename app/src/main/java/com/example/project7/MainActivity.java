package com.example.project7;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.project7.R;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText edtTahunLahir;
    Button btnHitung;
    TextView txtHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtTahunLahir = findViewById(R.id.edtTahunLahir);
        btnHitung = findViewById(R.id.btnHitung);
        txtHasil = findViewById(R.id.txtHasil);

        btnHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String input = edtTahunLahir.getText().toString().trim();

                if (input.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Tahun lahir tidak boleh kosong",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                int tahunLahir = Integer.parseInt(input);
                int tahunSekarang = Calendar.getInstance().get(Calendar.YEAR);

                if (tahunLahir > tahunSekarang) {
                    Toast.makeText(MainActivity.this,
                            "Tahun lahir tidak valid",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                int umur = tahunSekarang - tahunLahir;
                txtHasil.setText("Umur Anda: " + umur + " tahun");
            }
        });
    }
}
