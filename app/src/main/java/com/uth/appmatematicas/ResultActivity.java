package com.uth.appmatematicas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvOperacion = findViewById(R.id.tvOperacion);
        TextView tvDetalle = findViewById(R.id.tvDetalle);
        TextView tvResultado = findViewById(R.id.tvResultado);
        Button btnVolver = findViewById(R.id.btnVolver);

        Resultado resultado = (Resultado) getIntent().getSerializableExtra("resultado");

        if (resultado != null) {
            tvOperacion.setText("Operación: " + resultado.getOperacion());
            tvDetalle.setText("Números: " + resultado.getNumeroA() + " y " + resultado.getNumeroB());
            tvResultado.setText("= " + resultado.getValor());
        }

        btnVolver.setOnClickListener(v -> finish());
    }
}