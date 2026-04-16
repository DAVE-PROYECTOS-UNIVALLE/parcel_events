package com.example.parcels_eventos

import android.os.Build
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.gson.Gson

class LoginActivity : AppCompatActivity() {
    lateinit var tvMostrar : TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        tvMostrar = findViewById(R.id.tvMostrar)
        // --- 1. RECUPERAR AUTO POR PARCELABLE ---
        val autoParcelable = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra("vehiculodos", Vehiculo2::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Vehiculo2>("vehiculodos")
        }

        // --- 2. RECUPERAR AUTO POR GSON (JSON) ---
        val jsonRecibido = intent.getStringExtra("bundle_vehiculo")
        var autoGson: Vehiculo? = null

        if (jsonRecibido != null) {
            autoGson = Gson().fromJson(jsonRecibido, Vehiculo::class.java)
        }

        // --- 3. UNIR LOS DATOS EN EL TEXTVIEW ---
        val resultado = StringBuilder()

        if (autoParcelable != null) {
            resultado.append("AUTO 1 (Parcelable):\n")
            resultado.append("Modelo: ${autoParcelable.modelo}, Año: ${autoParcelable.anio}\n\n")
        }

        if (autoGson != null) {
            resultado.append("AUTO 2 (GSON):\n")
            resultado.append("Modelo: ${autoGson.modelo}, Año: ${autoGson.anio}")
        }

        if (resultado.isEmpty()) {
            tvMostrar.text = "No se recibieron datos"
        } else {
            tvMostrar.text = resultado.toString()
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}