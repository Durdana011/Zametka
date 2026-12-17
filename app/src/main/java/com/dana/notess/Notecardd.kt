package com.dana.notess

import android.icu.text.CaseMap
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@Composable
fun HomePage() {
    var selectedList = rememberSaveable { mutableStateListOf<NoteModeL>() }
    Scaffold() { innerPadding ->
        LazyVerticalGrid(
            verticalArrangement = Arrangement.spacedBy(15.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .padding(innerPadding)
        )
        {
            items(count = 4) {
                Notecard(
                    note = notes[it],
                    isDone = selectedList.contains(notes[it]),
                    onClick = {
                        var isAdded = selectedList.contains(notes[it])
                        if(isAdded) selectedList.remove(notes[it])
                        else selectedList.add(notes[it])
                    }
                )
            }
        }
    }
}


@Composable
fun Notecard(note: NoteModeL, isDone: Boolean, onClick: () -> Unit) {
    Card(
        elevation = CardDefaults.cardElevation(
            defaultElevation = 5.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = if (isDone==true) Color.Yellow else Color.Red
        )
        ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() },
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Checkbox(checked = isDone, onCheckedChange = { onClick() })
            Column() {
                Text(
                    text = note.title,
                    textDecoration = if (isDone)
                        TextDecoration.LineThrough
                    else TextDecoration.Underline
                )

                Text(
                    text = note.date,
                    textDecoration = if (isDone)
                        TextDecoration.LineThrough
                    else TextDecoration.None
                )

                Text(
                    text = note.status,
                    textDecoration = if (isDone)
                        TextDecoration.LineThrough
                    else TextDecoration.None
                )
            }
        }
    }
}
