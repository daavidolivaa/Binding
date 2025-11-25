package es.etg.pdmd.binding

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import es.etg.pdmd.binding.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NOMBRE = "nombre"
        const val EXTRA_APELLIDO = "apellido"
        const val EXTRA_NUMERO = "numero"
    }

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnNavegacion.setOnClickListener {

            val nombre = binding.ptnombre.text.toString()
            val apellido = binding.ptapellido.text.toString()
            val numero =  binding.numnumero.text.toString()

            val intent = Intent(this, SegundaActivity::class.java).apply {
                putExtra(EXTRA_NOMBRE, nombre)
                putExtra(EXTRA_APELLIDO, apellido)
                putExtra(EXTRA_NUMERO, numero)
            }

            startActivity(intent)
        }
    }
}