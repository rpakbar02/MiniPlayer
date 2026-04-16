package com.example.miniplayer

import android.media.MediaPlayer
import android.os.Bundle
import android.view.*
import android.widget.Button
import androidx.fragment.app.Fragment

class PlayerFragment : Fragment() {
    private var mediaPlayer: MediaPlayer? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_player, container, false)

        view.findViewById<Button>(R.id.btnPlay).setOnClickListener {
            if (mediaPlayer == null) {
                mediaPlayer = MediaPlayer.create(context, R.raw.lagu_utama)
                mediaPlayer?.setVolume(1.0f, 1.0f)
            }
            mediaPlayer?.start()
        }

        view.findViewById<Button>(R.id.btnPause).setOnClickListener {
            mediaPlayer?.pause()
        }
        return view
    }

    override fun onDestroyView() {
        super.onDestroyView()
        mediaPlayer?.release() // Melepas resource saat pindah fragment
        mediaPlayer = null
    }
}
