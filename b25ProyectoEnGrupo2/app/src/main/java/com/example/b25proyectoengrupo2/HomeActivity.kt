package com.example.b25proyectoengrupo2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class HomeActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore
    private val nombreColeccion = "items_grupo"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        val emailUsuario = intent.getStringExtra("EMAIL_USUARIO")
            ?: auth.currentUser?.email
            ?: "Usuario"

        val tvBienvenida = findViewById<TextView>(R.id.tvBienvenida)
        val etTitulo = findViewById<EditText>(R.id.etTitulo)
        val etDescripcion = findViewById<EditText>(R.id.etDescripcion)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar)
        val btnLeer = findViewById<Button>(R.id.btnLeer)
        val etIdBorrar = findViewById<EditText>(R.id.etIdBorrar)
        val btnBorrar = findViewById<Button>(R.id.btnBorrar)
        val tvDocumentos = findViewById<TextView>(R.id.tvDocumentos)
        val btnCerrarSesion = findViewById<Button>(R.id.btnCerrarSesion)

        tvBienvenida.text = "Conectado: $emailUsuario"

        btnGuardar.setOnClickListener {
            val titulo = etTitulo.text.toString().trim()
            val descripcion = etDescripcion.text.toString().trim()

            if (titulo.isEmpty() || descripcion.isEmpty()) {
                Toast.makeText(this, "Rellena ambos campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val documento = hashMapOf(
                "titulo" to titulo,
                "descripcion" to descripcion,
                "creadoPor" to emailUsuario,
                "fechaCreacion" to System.currentTimeMillis()
            )

            db.collection(nombreColeccion)
                .add(documento)
                .addOnSuccessListener { docRef ->
                    Toast.makeText(this, "Creado ID: ${docRef.id}", Toast.LENGTH_SHORT).show()
                    etTitulo.text.clear()
                    etDescripcion.text.clear()
                    leerDocumentos(tvDocumentos)
                }
                .addOnFailureListener { e ->
                    Toast.makeText(this, "Error al guardar: ${e.message}", Toast.LENGTH_LONG).show()
                }
        }

        btnLeer.setOnClickListener {
            leerDocumentos(tvDocumentos)
        }

        btnBorrar.setOnClickListener {
            val idDoc = etIdBorrar.text.toString().trim()
            if (idDoc.isEmpty()) {
                Toast.makeText(this, "Escribe el ID del documento a borrar", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            db.collection(nombreColeccion)
                .document(idDoc)
                .delete()
                .addOnSuccessListener {
                    Toast.makeText(this, "Documento eliminado", Toast.LENGTH_SHORT).show()
                    etIdBorrar.text.clear()
                    leerDocumentos(tvDocumentos)
                }
                .addOnFailureListener { e ->
                    Toast.makeText(this, "Error al borrar: ${e.message}", Toast.LENGTH_LONG).show()
                }
        }

        btnCerrarSesion.setOnClickListener {
            auth.signOut()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        leerDocumentos(tvDocumentos)
    }

    private fun leerDocumentos(tvDocumentos: TextView) {
        db.collection(nombreColeccion)
            .get()
            .addOnSuccessListener { querySnapshot ->
                if (querySnapshot.isEmpty) {
                    tvDocumentos.text = "No hay documentos en la colección '$nombreColeccion'."
                    return@addOnSuccessListener
                }

                val builder = StringBuilder()
                for (doc in querySnapshot.documents) {
                    val titulo = doc.getString("titulo") ?: ""
                    val descripcion = doc.getString("descripcion") ?: ""
                    val creadoPor = doc.getString("creadoPor") ?: ""
                    builder.append("ID: ${doc.id}\n")
                    builder.append("Título: $titulo\n")
                    builder.append("Descripción: $descripcion\n")
                    builder.append("Autor: $creadoPor\n")
                    builder.append("-----------------------------\n")
                }
                tvDocumentos.text = builder.toString()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error al leer: ${e.message}", Toast.LENGTH_LONG).show()
            }
    }
}