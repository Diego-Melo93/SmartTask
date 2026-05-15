package activities

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.smarttask.app.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnNovaTarefa = findViewById<Button>(R.id.button)

        btnNovaTarefa.setOnClickListener {
            val intent = Intent(this, AddTaskActivity::class.java)
            startActivity(intent)
        }
    }

    // ETAPA 8: Atualizar a lista ao retornar (Ciclo de Vida)
    override fun onResume() {
        super.onResume()
        val sharedPref = getSharedPreferences("TarefasApp", Context.MODE_PRIVATE)
        val novaTarefa = sharedPref.getString("ultima_tarefa", null)

        if (novaTarefa != null) {
            // Aqui os dados salvos na Etapa 7 são recuperados para exibição
        }
    }
}