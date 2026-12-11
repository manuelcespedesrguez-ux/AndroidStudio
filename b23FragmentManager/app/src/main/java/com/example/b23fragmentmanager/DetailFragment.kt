package com.example.b23fragmentmanager

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class DetailFragment : Fragment(R.layout.fragment_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val bundle = arguments
        if (bundle != null && bundle.containsKey(KEY_OBRA_NAME)) {
            showSelectedObra(bundle.getString(KEY_OBRA_NAME))
        }
    }

    fun showSelectedObra(obraName: String?) {
        val currentView = view
        if (currentView != null) {
            val textViewObraName = currentView.findViewById<TextView>(R.id.textViewCountryName)
            textViewObraName?.text = obraName
        } else {
            Toast.makeText(activity, "La vista del detalle aún no está creada", Toast.LENGTH_SHORT).show()
        }
    }

    companion object {
        const val KEY_OBRA_NAME = "key_obra_name"
    }
}