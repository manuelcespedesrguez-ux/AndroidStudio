package com.example.b24fragmentpaises

import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class DetalleActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        val pais = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("PAIS_SELECCIONADO", Pais::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("PAIS_SELECCIONADO") as? Pais
        }

        if (savedInstanceState == null && pais != null) {
            val fragment = DetallePaisFragment().apply {
                arguments = Bundle().apply {
                    putString("NOMBRE", pais.nombre)
                    putString("CAPITAL", pais.capital)
                    putString("POBLACION", pais.poblacion)
                    putString("SUPERFICIE", pais.superficie)
                    putInt("BANDERA", pais.banderaResId)
                }
            }
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentDetalle, fragment)
                .commit()
        }
    }
}