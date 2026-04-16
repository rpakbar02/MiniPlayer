package com.example.miniplayer

import android.Manifest
import android.content.pm.PackageManager
import android.media.MediaRecorder
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.core.app.ActivityCompat
import androidx.fragment.app.Fragment

class RecorderFragment : Fragment() {
    private var recorder: MediaRecorder? = null
    private var path: String = ""

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_recorder, container, false)
        path = "${requireContext().externalCacheDir?.absolutePath}/rekaman.3gp"

        view.findViewById<Button>(R.id.btnStart).setOnClickListener {
            if (ActivityCompat.checkSelfPermission(requireContext(), Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(requireActivity(), arrayOf(Manifest.permission.RECORD_AUDIO), 101)
            } else {
                startRecording()
            }
        }

        view.findViewById<Button>(R.id.btnStop).setOnClickListener {
            stopRecording()
        }
        return view
    }

    private fun startRecording() {
        recorder = MediaRecorder().apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP)
            setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB)
            setOutputFile(path)
            prepare()
            start()
        }
        Toast.makeText(context, "Merekam...", Toast.LENGTH_SHORT).show()
    }

    private fun stopRecording() {
        recorder?.stop()
        recorder?.release()
        recorder = null
        Toast.makeText(context, "Berhenti. Tersimpan di cache", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        recorder?.release()
        recorder = null
    }
}