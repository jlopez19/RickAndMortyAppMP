package com.jlopez.rickandmortyapp.data.remote.dto

import com.squareup.moshi.JsonClass

data class InfoDto(val count: Int, val pages: Int, val next: String?, val prev: String?)