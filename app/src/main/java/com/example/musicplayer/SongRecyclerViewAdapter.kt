package com.example.musicplayer

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SongRecyclerViewAdapter(context: Context,
                              private var data: ArrayList<SongCard>): RecyclerView.Adapter<SongRecyclerViewAdapter.SongViewHolder>() {

    private var layoutInflater: LayoutInflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SongViewHolder {
        val itemView = layoutInflater.inflate(R.layout.song_card_layout, parent, false)
        return SongViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: SongViewHolder, position: Int) {
        holder.bind(data[position])
    }

    override fun getItemCount(): Int {
        return data.size
    }

    class SongViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
//        private var imageView: ImageView
        private var textView: TextView

        init {
//            imageView = itemView.findViewById(R.id.songImageView)
            textView = itemView.findViewById(R.id.songTitleTV)
        }

        fun bind(song: SongCard) {
            textView.text = song.title
        }

    }

}