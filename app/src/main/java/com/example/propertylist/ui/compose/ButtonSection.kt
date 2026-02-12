package com.example.propertylist.ui.compose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ButtonSection(
    clear: () -> Unit,
    refresh: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly) {
        Button(
            onClick = { clear() },
            modifier = Modifier.width(150.dp)
        ) {
            Text(text = "Clear")
        }
        Button(
            onClick = { refresh() },
            modifier = Modifier.width(150.dp)
        ) {
            Text(text = "Refresh")
        }
    }
}
