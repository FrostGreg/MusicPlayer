package com.example.musicplayer

import android.media.MediaPlayer
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.SeekBar
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    var mediaPlayer: MediaPlayer? = null
    lateinit var playButton: ImageButton
    lateinit var seekBar: SeekBar
    lateinit var musicTitle: TextView

    lateinit var runnable: Runnable
    private var handler = Handler(Looper.myLooper()!!)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        playButton = findViewById(R.id.play_btn)
        seekBar = findViewById(R.id.seekbar)
        musicTitle = findViewById(R.id.musicTitleTV)

        val songTitle = intent.getStringExtra("Title")

        musicTitle.text = songTitle.toString()

        mediaPlayer = MediaPlayer.create(this, R.raw.music)

        seekBar.progress = 0
        seekBar.max = mediaPlayer?.duration!!

        seekBar.setOnSeekBarChangeListener(object: SeekBar.OnSeekBarChangeListener{
            override fun onProgressChanged(p0: SeekBar?, pos: Int, changed: Boolean) {
                if (changed) {
                    mediaPlayer?.seekTo(pos)

                }
            }

            override fun onStartTrackingTouch(p0: SeekBar?) {
            }

            override fun onStopTrackingTouch(p0: SeekBar?) {
            }
        })

        runnable = Runnable {
                seekBar.progress = mediaPlayer?.currentPosition!!
                handler.postDelayed(runnable, 1000)
        }
        handler.postDelayed(runnable, 1000)
        mediaPlayer?.setOnCompletionListener {
            playButton.setImageResource(R.drawable.baseline_play_arrow_50)
            seekBar.progress = 0

        }

    }

    fun onPlayClick() {
        if (!mediaPlayer?.isPlaying!!) {
            mediaPlayer?.start()
            playButton.setImageResource(R.drawable.baseline_pause_50)
        } else {
            mediaPlayer?.pause()
            playButton.setImageResource(R.drawable.baseline_play_arrow_50)
        }
    }

    override fun onStop() {
        mediaPlayer?.release()
        mediaPlayer = null
        handler.removeCallbacksAndMessages(null)
        super.onStop()

    }


}