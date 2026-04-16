package com.example.miniplayer

import android.media.SoundPool
import android.os.Bundle
import android.view.*
import android.widget.Button
import androidx.fragment.app.Fragment

class SoundFragment : Fragment() {
    private var soundPool: SoundPool? = null
    private var soundIds = IntArray(3)

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_sound, container, false)

        soundPool = SoundPool.Builder().setMaxStreams(3).build()
        soundIds[0] = soundPool?.load(context, R.raw.efek1, 1) ?: 0
        soundIds[1] = soundPool?.load(context, R.raw.efek2, 1) ?: 0
        soundIds[2] = soundPool?.load(context, R.raw.efek3, 1) ?: 0

        view.findViewById<Button>(R.id.btnSfx1).setOnClickListener { soundPool?.play(soundIds[0], 1f, 1f, 0, 0, 1f) }
        view.findViewById<Button>(R.id.btnSfx2).setOnClickListener { soundPool?.play(soundIds[1], 1f, 1f, 0, 0, 1f) }
        view.findViewById<Button>(R.id.btnSfx3).setOnClickListener { soundPool?.play(soundIds[2], 1f, 1f, 0, 0, 1f) }

        return view
    }

    override fun onDestroyView() {
        super.onDestroyView()
        soundPool?.release()
        soundPool = null
    }
}