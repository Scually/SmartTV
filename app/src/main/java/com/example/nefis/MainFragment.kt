package com.example.nefis

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.leanback.app.BrowseSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.leanback.widget.OnItemViewClickedListener

class MainFragment: BrowseSupportFragment() {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        title = "VideosHub"

        // --- NUEVOS COLORES DE LA INTERFAZ ---
        brandColor = android.graphics.Color.parseColor("#E50914") // Rojo estilo plataforma de streaming
        searchAffordanceColor = android.graphics.Color.parseColor("#2B2B2B") // Gris oscuro para el botón de búsqueda
        // -------------------------------------

        val categories = ArrayObjectAdapter(ListRowPresenter())
        val cardPresenter = Card()

        val misCategorias = mapOf(
            "YouTube" to listOf(
                R.raw.anticonstitucional,
                R.raw.banqueta,
                R.raw.cacahuatazo,
                R.raw.pluche_stayingalive,
                R.raw.porq_es_humillante
            ),
            "Trailers" to listOf(
                R.raw.re_trailer,
                R.raw.avengers_trailer,
                R.raw.backrooms_trialer,
                R.raw.clayface_trailer,
                R.raw.spiderman_trailer
            ),
            "TikTok" to listOf(
                R.raw.fantasma,
                R.raw.bateria,
                R.raw.cinturon,
                R.raw.dicotomia,
                R.raw.esteee
            ),
            "Memes" to listOf(
                R.raw.tutankamon,
                R.raw.eldiablo,
                R.raw.controlar_a_mi,
                R.raw.papayon,
                R.raw.komodo3000
            ),
            "Otros" to listOf(
                R.raw.dare,
                R.raw.lacebolla,
                R.raw.sherk,
                R.raw.eggman,
                R.raw.josetorres
            )
        )

        var idCategoria = 1L

        for ((nombreCategoria, listaVideos) in misCategorias) {
            val videosAdapter = ArrayObjectAdapter(cardPresenter)

            for ((index, videoRes) in listaVideos.withIndex()) {

                // 1. IMÁGENES COMPLETAS
                val imageRes = when (videoRes) {
                    R.raw.anticonstitucional -> R.mipmap.larregui
                    R.raw.banqueta -> R.mipmap.banqueta
                    R.raw.cacahuatazo -> R.mipmap.cacahuatazo
                    R.raw.pluche_stayingalive -> R.mipmap.junior
                    R.raw.porq_es_humillante -> R.mipmap.monterey

                    R.raw.fantasma -> R.mipmap.fantasma
                    R.raw.bateria -> R.mipmap.bateria
                    R.raw.cinturon -> R.mipmap.cinturon
                    R.raw.dicotomia -> R.mipmap.dicotomia
                    R.raw.esteee -> R.mipmap.esteee

                    R.raw.re_trailer -> R.mipmap.re_trailer
                    R.raw.avengers_trailer -> R.mipmap.avengers_trailer
                    R.raw.backrooms_trialer -> R.mipmap.backrooms_trailer
                    R.raw.clayface_trailer -> R.mipmap.clayface_trailer
                    R.raw.spiderman_trailer -> R.mipmap.spiderman_trailer

                    R.raw.tutankamon -> R.mipmap.tutankamon
                    R.raw.eldiablo -> R.mipmap.eldiablo
                    R.raw.controlar_a_mi -> R.mipmap.controlar_a_mi
                    R.raw.papayon -> R.mipmap.papayon
                    R.raw.komodo3000 -> R.mipmap.komodo3000

                    R.raw.dare -> R.mipmap.dare
                    R.raw.lacebolla -> R.mipmap.lacebolla
                    R.raw.sherk -> R.mipmap.sherk

                    R.raw.eggman -> R.mipmap.eggman
                    R.raw.josetorres -> R.mipmap.josetorres

                    else -> R.mipmap.larregui
                }

                // 2. TÍTULOS COMPLETOS
                val tituloVideo = when (videoRes) {
                    R.raw.anticonstitucional -> "Laguerri en el Torito"
                    R.raw.banqueta -> "Me estoy llendo por la Banqueta"
                    R.raw.cacahuatazo -> "El Cacahuatazo"
                    R.raw.pluche_stayingalive -> "Junior P. Luche"
                    R.raw.porq_es_humillante -> "Por que es Humillante"

                    R.raw.fantasma -> "El Fantasma"
                    R.raw.bateria -> "La Batería"
                    R.raw.cinturon -> "El Cinturón"
                    R.raw.dicotomia -> "La Dicotomía"
                    R.raw.esteee -> "Esteee..."

                    R.raw.re_trailer -> "Resident Evil Trailer"
                    R.raw.avengers_trailer -> "Avengers Trailer"
                    R.raw.backrooms_trialer -> "The Backrooms Trailer"
                    R.raw.clayface_trailer -> "Clayface Trailer"
                    R.raw.spiderman_trailer -> "Spider-Man Trailer"

                    R.raw.tutankamon -> "El Tutankamón"
                    R.raw.eldiablo -> "Soy el Diablo"
                    R.raw.controlar_a_mi -> "Nadie me va a controlar"
                    R.raw.papayon -> "El susto del Papayón"
                    R.raw.komodo3000 -> "Komodo 3000"

                    R.raw.dare -> "Gorillaz - DARE"
                    R.raw.lacebolla -> "Como las Cebollas"
                    R.raw.sherk -> "Sherk"

                    R.raw.eggman -> "El Anuncio de Eggman"
                    R.raw.josetorres -> "José Torres"

                    else -> "Video sin título"
                }

                // 3. DESCRIPCIONES COMPLETAS
                val descripcionVideo = when (videoRes) {
                    R.raw.anticonstitucional -> "El clásico momento de León Larregui argumentando sus derechos en estado inconveniente."
                    R.raw.banqueta -> "'Me estoy yendo por la banqueta'."
                    R.raw.cacahuatazo -> "El épico golpe del cacahuatazo que quedó para la historia del internet."
                    R.raw.pluche_stayingalive -> "Junior bailando al puro estilo de la Familia P. Luche."
                    R.raw.porq_es_humillante -> "Momentos sublimes de la televisión en Monterrey."

                    R.raw.fantasma -> "Aparicion Real."
                    R.raw.bateria -> "Demostrando talento con la batería."
                    R.raw.cinturon -> "Zippo / Cinturon."
                    R.raw.dicotomia -> "Reflexiones muy profundas (o muy graciosas) de TikTok."
                    R.raw.esteee -> "Ese incómodo momento en el que se te va la idea por completo."

                    R.raw.re_trailer -> "Sobrevive al apocalipsis zombie en este avance oficial."
                    R.raw.avengers_trailer -> "Los héroes más poderosos del planeta se reúnen una vez más."
                    R.raw.backrooms_trialer -> "Adéntrate en los espacios liminales y descubre el terror absoluto."
                    R.raw.clayface_trailer -> "El monstruo de barro toma el control de Ciudad Gótica."
                    R.raw.spiderman_trailer -> "El amigable vecino Hombre Araña columpiándose en la gran pantalla."

                    R.raw.tutankamon -> "La legendaria y divertida detención del Tutankamón."
                    R.raw.eldiablo -> "Las intensas pero muy graciosas declaraciones de 'El Diablo'."
                    R.raw.controlar_a_mi -> "Un mensaje muy claro de rebeldía infantil para toda la familia."
                    R.raw.papayon -> "Una broma pesada que terminó en uno de los mejores sustos de internet."
                    R.raw.komodo3000 -> "¿Cuándo recuperaremos la vista? El cohete más brillante de Malcolm el de en medio."

                    R.raw.dare -> "El increíble video musical animado de la icónica banda virtual."
                    R.raw.lacebolla -> "Los ogros son como las cebollas... tienen capas. Una lección inolvidable."
                    R.raw.sherk -> "Las aventuras en el pantano del ogro más famoso y querido."
                    R.raw.eggman -> "El infame y divertidísimo anuncio del Dr. Eggman que rompió el internet."
                    R.raw.josetorres -> "El inconfundible estilo y ritmo del mismísimo José Torres."

                    else -> "Disfruta de este excelente contenido directamente en tu TV."
                }

                // 4. CREACIÓN DEL VIDEO
                val video = Video(
                    title = tituloVideo,
                    subtitle = nombreCategoria,
                    image = imageRes,
                    description = descripcionVideo,
                    video = videoRes
                )
                videosAdapter.add(video)
            }

            val header = HeaderItem(idCategoria, nombreCategoria)
            categories.add(ListRow(header, videosAdapter))

            idCategoria++
        }

        adapter = categories

        onItemViewClickedListener = OnItemViewClickedListener { _, videoItem, _, _ ->
            val intent = Intent(requireContext(), PlayActivity::class.java).apply {
                putExtra(PlayActivity.MOVIE_EXTRA, videoItem as Video)
            }
            startActivity(intent)
        }
    }
}