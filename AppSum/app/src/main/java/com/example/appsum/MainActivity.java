package com.example.appsum;

// Importaciones necesarias para manejar componentes de interfaz gráfica y ciclo de vida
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
    // Declaración de variables globales para manipular la interfaz visual
    private EditText et1; // Primer cuadro de texto de entrada
    private EditText et2; // Segundo cuadro de texto de entrada
    private TextView tv1; // Etiqueta para mostrar el resultado

    // Método principal que se ejecuta al iniciar/crear la actividad
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Habilita la vista de borde a borde (pantalla completa)
        EdgeToEdge.enable(this);

        // Asocia esta clase Java con su diseño visual en XML (activity_main.xml)
        setContentView(R.layout.activity_main);

        // Enlaza los componentes del archivo XML con las variables mediante sus ID
        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        tv1 = findViewById(R.id.tv1);
    }

    // Este método se ejecutará cuando se presione el botón asignado en el XML (android:onClick="sumar")
    public void sumar(View view) {
        // Extrae el texto escrito en ambos campos y lo convierte a String
        String valor1 = et1.getText().toString();
        String valor2 = et2.getText().toString();

        // Convierte las cadenas de texto ingresadas a números enteros
        int nro1 = Integer.parseInt(valor1);
        int nro2 = Integer.parseInt(valor2);

        // Realiza la suma de los números
        int suma = nro1 + nro2;

        // Convierte el valor entero resultante de nuevo a String
        String resu = String.valueOf(suma);

        // Muestra el resultado final en el TextView de la pantalla
        tv1.setText(resu);
    }
}