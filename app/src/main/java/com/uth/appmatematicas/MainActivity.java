package com.uth.appmatematicas;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etNumeroA, etNumeroB;
    private Button btnSumar, btnRestar, btnMultiplicar, btnDividir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNumeroA = findViewById(R.id.etNumeroA);
        etNumeroB = findViewById(R.id.etNumeroB);
        btnSumar = findViewById(R.id.btnSumar);
        btnRestar = findViewById(R.id.btnRestar);
        btnMultiplicar = findViewById(R.id.btnMultiplicar);
        btnDividir = findViewById(R.id.btnDividir);

        btnSumar.setOnClickListener(v -> operar("Suma"));
        btnRestar.setOnClickListener(v -> operar("Resta"));
        btnMultiplicar.setOnClickListener(v -> operar("Multiplicación"));
        btnDividir.setOnClickListener(v -> operar("División"));
    }

    private void operar(String tipo) {
        String textoA = etNumeroA.getText().toString().trim();
        String textoB = etNumeroB.getText().toString().trim();

        if (TextUtils.isEmpty(textoA) || TextUtils.isEmpty(textoB)) {
            Toast.makeText(this, "Ingrese ambos números", Toast.LENGTH_SHORT).show();
            return;
        }

        double a, b;
        try {
            a = Double.parseDouble(textoA);
            b = Double.parseDouble(textoB);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingrese solo valores numéricos", Toast.LENGTH_SHORT).show();
            return;
        }

        OperacionesMatematicas op = new OperacionesMatematicas(a, b);
        double valor;

        switch (tipo) {
            case "Suma":
                valor = op.sumar();
                break;
            case "Resta":
                valor = op.restar();
                break;
            case "Multiplicación":
                valor = op.multiplicar();
                break;
            case "División":
                // Validación 3: división entre cero
                try {
                    valor = op.dividir();
                } catch (ArithmeticException e) {
                    Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
                    return;
                }
                break;
            default:
                return;
        }

        Resultado resultado = new Resultado(tipo, a, b, valor);
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("resultado", resultado);
        startActivity(intent);
    }
}