package ec.edu.istg.listas

object CatalogoDispositivo {
    val lista : List<Dispositivo> = listOf(
        Dispositivo(
            id = 1,
            nombre = "Teléfono",
            imagen = R.mipmap.ic_telefono
        ),
        Dispositivo(
            id =2,
            nombre = "Tablet",
            imagen = R.mipmap.ic_tablet
        ),
        Dispositivo(
            id=3,
            nombre="Visor XR",
            imagen = R.mipmap.ic_visor_xr
        )
    )
    fun buscarPorId(id: Int): Dispositivo? = lista.find { it.id == id }
}