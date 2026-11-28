package ec.edu.istg.listas

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //Ajuste de margenes para la barra de estado y navegación
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //Referecniar el listview del layout
        val listView = findViewById<ListView>(R.id.listView)

        //Fuente de datos: el catalogo de dispositivos
        val dispositivo = CatalogoDispositivo.lista

        // Adaptador simple (Comentado): Muestra el toString() de cada tipo de dispositivo
        /*
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            dispositivo
        )
        */

        // Adaptador personalizado con ViewHolder (Muestra imagen, nombre e ID)
        val adapter = DispositivoAdapter(this, dispositivo)

        //Infle el listView asociando el adaptador
        listView.adapter = adapter

        //Evento al tocar un elemento de la vista
        listView.setOnItemClickListener { _, _, position, _ ->
            val d = dispositivo[position]
            Toast.makeText(this, "${d.id}: ${d.nombre}", Toast.LENGTH_LONG).show()
        }

    }
}