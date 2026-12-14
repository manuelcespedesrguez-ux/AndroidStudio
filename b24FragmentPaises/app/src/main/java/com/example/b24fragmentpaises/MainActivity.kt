package com.example.b24fragmentpaises

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.FragmentContainerView

class MainActivity : AppCompatActivity() {

    private var esTablet = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        esTablet = resources.configuration.screenWidthDp >= 600

        val contenedorDetalle = findViewById<FragmentContainerView>(R.id.fragmentDetalle)
        val separador = findViewById<View>(R.id.separador)

        if (!esTablet) {
            contenedorDetalle.visibility = View.GONE
            separador.visibility = View.GONE
        }

        val listView = findViewById<ListView>(R.id.listViewPaises)
        val listaPaises = Pais.obtenerListaPaises()

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            listaPaises
        )
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val paisSeleccionado = listaPaises[position]

            if (esTablet) {
                val detalleFragment = supportFragmentManager
                    .findFragmentById(R.id.fragmentDetalle) as? DetallePaisFragment
                detalleFragment?.mostrarDatosPais(paisSeleccionado)
            } else {
                val intent = Intent(this, DetalleActivity::class.java)
                intent.putExtra("PAIS_SELECCIONADO", paisSeleccionado)
                startActivity(intent)
            }
        }
    }
}