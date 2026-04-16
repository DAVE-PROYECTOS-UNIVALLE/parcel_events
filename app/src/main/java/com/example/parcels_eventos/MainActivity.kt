package com.example.parcels_eventos


import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.gson.Gson

class MainActivity : AppCompatActivity() {
    lateinit var btnEnviar : Button
    lateinit var ivAuto: ImageView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        btnEnviar = findViewById(R.id.btnEnviar)
        ivAuto = findViewById(R.id.ivAuto)

        btnEnviar.setOnClickListener {
            // usando JSON
            val miCarro = Vehiculo("Jeep", "Cherokee", 2000)
            // Convertir objeto a String
            val gson = Gson()
            val objetoString = gson.toJson(miCarro)
            // Configurar el salto a LoginActivity
            val intent = Intent(this, LoginActivity::class.java)

            // usando parcelable
            val auto2= Vehiculo2("nissan", "versa", 200)



            intent.putExtra("bundle_vehiculo", objetoString)
            intent.putExtra("vehiculodos", auto2)
            startActivity(intent)
        }

        // --- EVENTOS EN LA IMAGEN ---

        // 1. Click Normal: Mensaje simple
        ivAuto.setOnClickListener {
            Toast.makeText(this, "Click simple en la imagen", Toast.LENGTH_SHORT).show()
        }

        // 2. Click Largo (OnLongClick): Útil para acciones secundarias
        ivAuto.setOnLongClickListener {
            Toast.makeText(this, "¡Evento de Click Largo detectado!", Toast.LENGTH_LONG).show()
            true // 'true' indica que consumimos el evento aquí
        }

        // 3. Touch (OnTouch): Detecta estados del dedo (Presionar/Soltar)
        ivAuto.setOnTouchListener { v, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    // Al tocar (Presionar hacia abajo)
                    v.alpha = 0.6f // Efecto visual opaco
                    Toast.makeText(this, "Tocando imagen...", Toast.LENGTH_SHORT).show()
                }
                MotionEvent.ACTION_UP -> {
                    // Al soltar el dedo
                    v.alpha = 1.0f // Restaurar transparencia
                    Toast.makeText(this, "Soltaste la imagen", Toast.LENGTH_SHORT).show()
                }
            }
            false // 'false' permite que el OnClickListener normal siga funcionando
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}