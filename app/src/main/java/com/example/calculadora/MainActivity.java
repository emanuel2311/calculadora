package com.example.calculadora;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    EditText edtCaja1, edtCaja2;
    TextView txtResultado;
    AppCompatButton btnCalcular;
    Spinner spinnerOperadores;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtCaja1 = findViewById(R.id.edtCaja1);
        edtCaja2 = findViewById(R.id.edtCaja2);
        txtResultado = findViewById(R.id.txtResultado);
        btnCalcular = findViewById(R.id.btnCalcular);
        spinnerOperadores = findViewById(R.id.spiner);


        String[] operadores = {"+", "-", "*", "/"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, operadores);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerOperadores.setAdapter(adapter);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String val1 = edtCaja1.getText().toString();
                String val2 = edtCaja2.getText().toString();

                if (val1.isEmpty() || val2.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Por favor digita todos los campos.", Toast.LENGTH_LONG).show();
                } else {
                    double num1 = Double.parseDouble(val1);
                    double num2 = Double.parseDouble(val2);
                    double resultado = 0;

                    String operador = spinnerOperadores.getSelectedItem().toString();
                    switch (operador) {
                        case "+":
                            resultado = num1 + num2;
                            break;
                        case "-":
                            resultado = num1 - num2;
                            break;
                        case "*":
                            resultado = num1 * num2;
                            break;
                        case "/":
                            if (num2 != 0) {    
                                resultado = num1 / num2;
                            } else {
                                Toast.makeText(MainActivity.this, "Error: División entre 0", Toast.LENGTH_LONG).show();
                                return;
                            }
                            break;
                    }

                    txtResultado.setText(String.valueOf(resultado));


                    //Intent i = new Intent(MainActivity.this, PantallaResultado.class);
                    //i.putExtra("resultado", resultado);
                    //startActivity(i);
                }
            }
        });
    }
}
