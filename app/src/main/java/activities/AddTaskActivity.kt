package activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.smarttask.app.R

class AddTaskActivity : AppCompatActivity() {
    // ... resto do seu código
    @SuppressLint("WrongViewCast")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Certifique-se que o nome do layout é este mesmo
        setContentView(R.layout.activity_add_task)

        // 1. Capturar os componentes (Etapa 6)
        // Verifique se no XML o id é 'editTextText' ou 'editNomeTarefa'
        val editNome = findViewById<EditText>(R.id.editTextText)
        val btnSalvar = findViewById<Button>(R.id.btnSalvarTarefa)

        // 2. Programar ação de salvar
        btnSalvar.setOnClickListener {
            val nomeTarefa = editNome.text.toString()

            // 3. Validar e Salvar (Etapa 6 e 7)
            if (nomeTarefa.isNotEmpty()) {
                val sharedPreferences = getSharedPreferences("TarefasApp", MODE_PRIVATE)
                val editor = sharedPreferences.edit()

                editor.putString("ultima_tarefa", nomeTarefa)
                editor.apply()

                finish() // Volta para a tela inicial
            } else {
                editNome.error = "Digite o nome da tarefa"
            }
        }
    }
}