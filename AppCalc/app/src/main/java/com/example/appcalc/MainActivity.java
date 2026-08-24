package com.example.appcalc;

// Importaciones necesarias para manejar la interfaz gráfica y los eventos de Android
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;

public class MainActivity extends AppCompatActivity {
    // Declaración de variables globales para interactuar con los elementos del diseño XML
    private EditText et1; // Primer campo de texto de entrada
    private EditText et2; // Segundo campo de texto de entrada
    private TextView tv1; // Etiqueta para mostrar el resultado

    // Método de ciclo de vida que se ejecuta cuando se crea la pantalla
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Habilita el diseño de borde a borde en la pantalla
        EdgeToEdge.enable(this);

        // Asocia esta clase Java con su diseño visual (activity_main.xml)
        setContentView(R.layout.activity_main);

        // Enlaza los objetos Java con las vistas definidas en el XML mediante sus IDs
        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        tv1 = findViewById(R.id.tv1);
    }

    // Método para realizar la suma de los dos valores
    public void sumar(View view) {
        // Obtiene el texto ingresado en cada EditText y lo convierte a String
        String valor1 = et1.getText().toString();
        String valor2 = et2.getText().toString();

        // Convierte las cadenas de texto a enteros para operar matemáticamente
        int nro1 = Integer.parseInt(valor1);
        int nro2 = Integer.parseInt(valor2);

        // Realiza la operación
        int suma = nro1 + nro2;

        // Convierte el resultado numérico a texto para mostrarlo en pantalla
        String resu = String.valueOf(suma);

        // Muestra el resultado en el TextView
        tv1.setText(resu);
    }

    // Método para realizar la resta de los dos valores
    public void restar(View view) {
        String valor1 = et1.getText().toString();
        String valor2 = et2.getText().toString();

        int nro1 = Integer.parseInt(valor1);
        int nro2 = Integer.parseInt(valor2);

        int resta = nro1 - nro2;

        String resu = String.valueOf(resta);
        tv1.setText(resu);
    }

    // Método para realizar la multiplicación de los dos valores
    public void multiplicar(View view) {
        String valor1 = et1.getText().toString();
        String valor2 = et2.getText().toString();

        int nro1 = Integer.parseInt(valor1);
        int nro2 = Integer.parseInt(valor2);

        int multi = nro1 * nro2;

        String resu = String.valueOf(multi);
        tv1.setText(resu);
    }

    // Método para realizar la división entera de los dos valores
    public void dividir(View view) {
        String valor1 = et1.getText().toString();
        String valor2 = et2.getText().toString();

        int nro1 = Integer.parseInt(valor1);
        int nro2 = Integer.parseInt(valor2);

        int div = nro1 / nro2; // Nota: Descarta los decimales al usar variables tipo 'int'

        String resu = String.valueOf(div);
        tv1.setText(resu);
    }

    // Método para limpiar los campos de texto de la interfaz
    public void limpiar(View view) {
        et1.setText(""); // Vacía el primer campo de entrada
        et2.setText(""); // Vacía el segundo campo de entrada
        tv1.setText(""); // Borra el resultado mostrado
    }
}