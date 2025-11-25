package es.etg.pdmd.binding

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import es.etg.pdmd.binding.databinding.ActivitySegundaBinding

class SegundaActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySegundaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySegundaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nombre = intent.getStringExtra(MainActivity.EXTRA_NOMBRE)
        val apellido = intent.getStringExtra(MainActivity.EXTRA_APELLIDO)
        val numero = intent.getStringExtra(MainActivity.EXTRA_NUMERO)

        binding.tvnombre.text = nombre
        binding.tvapellido.text = apellido
        binding.tvnumero.text = numero

        binding.btnNavegacion2.setOnClickListener {
            finish()
        }
    }
}
