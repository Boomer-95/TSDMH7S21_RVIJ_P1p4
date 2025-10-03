package com.example.tsdmh7s21_rvij_p1p3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class Calculadora extends AppCompatActivity {

    EditText textnum1, textnum2;
    Button btnsuma, btnresta, btnmul, btndividir, btnraiz, btnpotencia;
    TextView Resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculadora);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textnum1 = findViewById(R.id.num1);
        textnum2 = findViewById(R.id.num2);
        btnsuma = findViewById(R.id.btn_suma);
        btnresta = findViewById(R.id.btn_resta);
        btnmul = findViewById(R.id.btn_mul);
        btndividir = findViewById(R.id.btn_div);
        btnpotencia = findViewById(R.id.btn_potencia);
        btnraiz = findViewById(R.id.btn_raiz);

        btnsuma.setOnClickListener(v -> {
            double a = Double.parseDouble(textnum1.getText().toString());
            double b = Double.parseDouble(textnum2.getText().toString());
            enviarResultado("suma", "+", suma(a, b));
        });

        btnresta.setOnClickListener(v -> {
            double a = Double.parseDouble(textnum1.getText().toString());
            double b = Double.parseDouble(textnum2.getText().toString());
            enviarResultado("resta", "-", resta(a, b));
        });

        btnmul.setOnClickListener(v -> {
            double a = Double.parseDouble(textnum1.getText().toString());
            double b = Double.parseDouble(textnum2.getText().toString());
            enviarResultado("multiplicación", "*", multiplicar(a, b));
        });

        btndividir.setOnClickListener(v -> {
            double a = Double.parseDouble(textnum1.getText().toString());
            double b = Double.parseDouble(textnum2.getText().toString());
            enviarResultado("división", "/", dividir(a, b));
        });

        btnpotencia.setOnClickListener(v -> {
            double a = Double.parseDouble(textnum1.getText().toString());
            double b = Double.parseDouble(textnum2.getText().toString());
            enviarResultado("potencia", "^", potencia(a, b));
        });

        btnraiz.setOnClickListener(v -> {
            double a = Double.parseDouble(textnum1.getText().toString());
            double b = Double.parseDouble(textnum2.getText().toString());
            enviarResultado("raíz", "√", raiz(a, b));
        });
    }

    // ✅ Este método va FUERA de onCreate()
    private void enviarResultado(String operacion, String simbolo, double resultado) {
        double a = Double.parseDouble(textnum1.getText().toString());
        double b = Double.parseDouble(textnum2.getText().toString());

        Intent intent = new Intent(Calculadora.this, Sumarpt.class);
        intent.putExtra("operacion", operacion);
        intent.putExtra("simbolo", simbolo);
        intent.putExtra("a", a);
        intent.putExtra("b", b);
        intent.putExtra("resultado", resultado);
        startActivity(intent);
    }

    public double suma(double a, double b) { return a + b; }
    public double resta(double a, double b) { return a - b; }
    public double dividir(double a, double b) { return a / b; }
    public double multiplicar(double a, double b) { return a * b; }
    public double raiz(double a, double b) { return Math.pow(a, 1.0 / b); }
    public double potencia(double a, double b) { return Math.pow(a, b); }
}