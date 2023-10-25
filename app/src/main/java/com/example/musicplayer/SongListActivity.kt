package com.example.musicplayer

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.musicplayer.databinding.ActivitySongListBinding

class SongListActivity : AppCompatActivity() {


    private lateinit var binding: ActivitySongListBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySongListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var songList = ArrayList<SongCard>()
        var songNames = resources.getStringArray(R.array.song_names)

        for(songNum in songNames.indices) {
            val songCard = SongCard()
            songCard.songURI = resources.getIdentifier("@raw/music", "raw", packageName)
            songCard.title = songNames[songNum]

            songList.add(songCard)
        }

        val recyclerView = findViewById<RecyclerView>(R.id.songRV)

        recyclerView.layoutManager = LinearLayoutManager(this)
        val projectAdapter = SongRecyclerViewAdapter(this, songList)
        recyclerView.adapter = projectAdapter
    }

    fun onSongClick(view: View) {
        val intent = Intent(this, MainActivity::class.java)
        val bundle = Bundle()
        bundle.putString("Title", view.findViewById<TextView>(R.id.songTitleTV).text.toString())
        intent.putExtras(bundle)
        startActivity(intent)
    }


}