package com.example.b24fragmentpaises

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetallePaisFragment : Fragment() {

    private var ivBandera: ImageView? = null
    private var tvNombre: TextView? = null
    private var tvCapital: TextView? = null
    private var tvPoblacion: TextView? = null
    private var tvSuperficie: TextView? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_detalle_pais, container, false)
        ivBandera = view.findViewById(R.id.ivBandera)
        tvNombre = view.findViewById(R.id.tvNombre)
        tvCapital = view.findViewById(R.id.tvCapital)
        tvPoblacion = view.findViewById(R.id.tvPoblacion)
        tvSuperficie = view.findViewById(R.id.tvSuperficie)

        arguments?.let { args ->
            val nombre = args.getString("NOMBRE")
            if (nombre != null) {
                ivBandera?.setImageResource(args.getInt("BANDERA"))
                tvNombre?.text = nombre
                tvCapital?.text = "Capital: ${args.getString("CAPITAL")}"
                tvPoblacion?.text = "Población: ${args.getString("POBLACION")} hab."
                tvSuperficie?.text = "Superficie: ${args.getString("SUPERFICIE")}"
            }
        }

        return view
    }

    fun mostrarDatosPais(pais: Pais) {
        ivBandera?.setImageResource(pais.banderaResId)
        tvNombre?.text = pais.nombre
        tvCapital?.text = "Capital: ${pais.capital}"
        tvPoblacion?.text = "Población: ${pais.poblacion} hab."
        tvSuperficie?.text = "Superficie: ${pais.superficie}"
    }
}