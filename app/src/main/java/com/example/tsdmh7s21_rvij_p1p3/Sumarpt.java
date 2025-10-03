package com.example.tsdmh7s21_rvij_p1p3;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Sumarpt extends AppCompatActivity {

    TextView txtResultadoFinal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sumarpt);

        txtResultadoFinal = findViewById(R.id.Res);

        // Obtener los datos enviados desde la Calculadora
        double a = getIntent().getDoubleExtra("a", 0);
        double b = getIntent().getDoubleExtra("b", 0);
        double resultado = getIntent().getDoubleExtra("resultado", 0);
        String operacion = getIntent().getStringExtra("operacion");
        String simbolo = getIntent().getStringExtra("simbolo");

        // Construir el mensaje
        String mensaje = "Esta es la " + operacion + " de " + a + " " + simbolo + " " + b + " = " + resultado;

        // Mostrar el resultado
        txtResultadoFinal.setText(mensaje);
    }
}
