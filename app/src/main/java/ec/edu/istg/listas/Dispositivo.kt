package ec.edu.istg.listas

import androidx.annotation.DrawableRes

data class Dispositivo(
    val id: Int,
    val nombre: String,
    @field:DrawableRes val imagen: Int
) {
    override fun toString(): String = "$nombre"
}