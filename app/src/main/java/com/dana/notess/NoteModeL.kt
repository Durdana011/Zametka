package com.dana.notess

import android.icu.text.CaseMap

data class NoteModeL(
    val id: Int,
    val title: String,
    val date: String,
    val status: String,
)


var notes=listOf(
    NoteModeL(id = 0, title = "Do homework", date = "20:22", status = "done"),
    NoteModeL(id = 1, title = "Look after your pet", date = "11:43", status = "finish"),
    NoteModeL(id = 2, title = "Wash the dishes", date = "12:45", status = "done"),
    NoteModeL(id = 3, title = "Something", date = "16:25", status = "finish"),
)
