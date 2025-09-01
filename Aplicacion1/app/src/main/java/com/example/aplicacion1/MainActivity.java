package com.example.aplicacion1;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aplicacion1.bean.Persona;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button button3 = findViewById(R.id.button3);
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TextView textViewContador = findViewById(R.id.textView);
                String contadorStr = textViewContador.getText().toString();
                int contador = Integer.parseInt(contadorStr);
                contador=contador-1;
                textViewContador.setText(String.valueOf(contador));

            }
        });
    }

    public void incrementarContador (View view) {
        TextView textView = findViewById(R.id.textView);
        String contadorStr = textView.getText().toString();
        int contador = Integer.parseInt(contadorStr);
        contador++;
        Log.d ("contador", "" +  String.valueOf(contador));
        textView.setText(String.valueOf(contador));
    }

    public void irActivity2 (View view){
        Intent intent = new Intent(this, MainActivity2.class);
        startActivity(intent);
    }

    public void irActivity3(View view) {

        EditText editText = findViewById(R.id.editTextNombre);
        String texto = editText.getText().toString();

        Persona persona = new Persona("Julio César");

        Intent intent = new Intent(this, MainActivity3.class);
        intent.putExtra("texto", texto);
        //se envia un objeto
        intent.putExtra("alumna", persona);
        startActivity(intent);

    }
}