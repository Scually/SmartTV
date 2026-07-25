package com.example.nefis

import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import android.net.Uri
import android.util.Log
import android.widget.MediaController
import android.widget.TextView
import android.widget.VideoView

class PlayActivity : FragmentActivity() {

    companion object{
        const val MOVIE_EXTRA="extra:movie"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_play)

        // 1. Enlazamos el VideoView y los nuevos TextViews del XML
        val videoView = findViewById<VideoView>(R.id.videoView)
        val tvTitulo = findViewById<TextView>(R.id.tvTituloVideo)
        val tvDescripcion = findViewById<TextView>(R.id.tvDescripcionVideo)

        // 2. Recibimos el objeto de tipo Video
        val video: Video? = intent.getParcelableExtra<Video>(PlayActivity.MOVIE_EXTRA)

        var path = ""
        if (video != null) {
            // 3. ¡NUEVO! Asignamos el título y la descripción a la pantalla
            tvTitulo.text = video.title
            tvDescripcion.text = video.description

            // Armamos la ruta del archivo local
            path = "android.resource://" + packageName + "/" + video.video
        }

        val uri = Uri.parse(path)

        // 4. Tu configuración del MediaController (¡se queda intacta!)
        val mediaController = MediaController(this)
        mediaController.setAnchorView(videoView)
        videoView.setMediaController(mediaController)

        // 5. Iniciamos la reproducción
        videoView.setVideoURI(uri)
        videoView.requestFocus()
        videoView.start()
    }
}