package com.example.propertylist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.propertylist.ui.PropertyListViewModel
import com.example.propertylist.ui.compose.ButtonSection
import com.example.propertylist.ui.compose.PropertyItem
import com.example.propertylist.ui.theme.PropertylistTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PropertylistTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel = PropertyListViewModel()
                    val propertyListMelbourne = viewModel.propertyListMelbourne.collectAsState()
                    val propertyListNearby = viewModel.propertyListNearby.collectAsState()

                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {
                        Text(
                            text = "Properties in Melbourne",
                            style = MaterialTheme.typography.titleLarge
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                        propertyListMelbourne.value.forEach { property ->
                            PropertyItem(
                                property = property,
                                saveButtonText = "Save",
                            )
                            Spacer(modifier = Modifier.padding(vertical = 8.dp))
                        }

                        Text(
                            text = "Properties in nearby suburbs",
                            style = MaterialTheme.typography.titleLarge
                        )
                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                        propertyListNearby.value.forEach { property ->
                            PropertyItem(
                                property = property,
                                saveButtonText = "Save",
                            )
                            Spacer(modifier = Modifier.padding(vertical = 8.dp))
                        }

                        ButtonSection(
                            clear = {},
                            refresh = { viewModel.refresh() }
                        )
                    }
                }
            }
        }
    }
}
