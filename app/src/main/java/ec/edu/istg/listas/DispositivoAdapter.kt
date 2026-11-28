package ec.edu.istg.listas

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class DispositivoAdapter(
    context: Context,
    private val dispositivos: List<Dispositivo>
) : ArrayAdapter<Dispositivo>(context, 0, dispositivos) {

    // ViewHolder: guarda las referencias para no llamar a findViewById por cada scroll
    private class ViewHolder(view: View) {
        val imgDispositivo: ImageView = view.findViewById(R.id.imgDispositivo)
        val tvNombre: TextView = view.findViewById(R.id.tvNombre)
        val tvId: TextView = view.findViewById(R.id.tvId)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            // Primera vez: se infla el layout y se crea el ViewHolder
            view = LayoutInflater.from(context)
                .inflate(R.layout.item_dispositivo, parent, false)
            holder = ViewHolder(view)
            view.tag = holder

        } else {
            // View reciclada: se reutiliza el ViewHolder guardado
            view = convertView
            holder = view.tag as ViewHolder
        }

        val dispositivo = getItem(position) ?: dispositivos[position]
        holder.imgDispositivo.setImageResource(dispositivo.imagen)
        holder.tvNombre.text = dispositivo.nombre
        holder.tvId.text = "ID: ${dispositivo.id}"

        return view
    }
}