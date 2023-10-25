package com.example.musicplayer

import kotlin.properties.Delegates

class SongCard {
    lateinit var title: String
    var songURI by Delegates.notNull<Int>()

}