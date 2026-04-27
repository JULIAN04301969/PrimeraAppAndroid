package com.ejemplo.primeraapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

/**
 * Actividad principal de la aplicación PrimeraAppAndroid.
 * Muestra un mensaje de bienvenida con las máximas del desarrollador.
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        // Llamada obligatoria a la superclase para restaurar estado
        super.onCreate(savedInstanceState)

        // Vincula el archivo de layout activity_main.xml
        setContentView(R.layout.activity_main)

        // La lógica de interfaz se define en el layout; no se requiere código adicional.
        // Aporte de jocampo: se confirma que el layout se carga correctamente
    }
}