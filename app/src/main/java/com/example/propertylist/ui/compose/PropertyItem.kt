package com.example.propertylist.ui.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.propertylist.R
import com.example.propertylist.model.Agency
import com.example.propertylist.model.BrandingColors
import com.example.propertylist.model.Property

@Composable
fun PropertyItem(
    property: Property,
    saveButtonText: String,
) {
    val isPreview = LocalInspectionMode.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .clip(RoundedCornerShape(16))
            .border(
                width = 2.dp,
                color = Color.Gray,
                shape = RoundedCornerShape(16),
            )
            .padding(4.dp)
            .background(Color.White)
    ) {
        if (isPreview) {
            Image(
                painter = painterResource(id = R.drawable.preview_image),
                contentDescription = "Property Image",
            )
        } else {
            AsyncImage(
                model = property.mainImage,
                contentDescription = "Property Image",
            )
        }

        Column {
            BrandingStrip(
                agency = property.agency,
                isPreview = isPreview
            )
            Column(
                modifier = Modifier
                    .padding(horizontal = 8.dp)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "Price: ${property.price}",
                    style = MaterialTheme.typography.labelMedium
                )
                Text(
                    text = "Auction: ${property.auctionAt}",
                    style = MaterialTheme.typography.bodySmall
                )
                ElevatedButton(
                    onClick = {},
                    modifier = Modifier.height(24.dp),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text(
                        text = saveButtonText,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
private fun BrandingStrip(
    agency: Agency,
    isPreview: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color(android.graphics.Color.parseColor(agency.brandingColors.primary))),
        horizontalArrangement = Arrangement.Center

    ) {
        if (isPreview) {
            Image(
                painter = painterResource(id = R.drawable.preview_logo),
                contentDescription = "Agency Logo",
                modifier = Modifier
                    .height(24.dp)
                    .padding(4.dp)
            )
        } else {
            AsyncImage(
                model = agency.logo,
                contentDescription = "Agency Logo",
                modifier = Modifier
                    .height(24.dp)
                    .padding(4.dp)
            )
        }
    }
}

@Preview
@Composable
private fun PropertyItemPreview() {
    PropertyItem(
        property = Property(
            id = "1",
            agency = Agency(
                brandingColors = BrandingColors(
                    primary = "#57B5E0"
                ),
                logo = "res.com/preview_logo"
            ),
            price = "$526,500",
            mainImage = "res.com/preview_image",
            auctionAt = "/Date(1722633600000+0000)/"
        ),
        saveButtonText = "Save"
    )
}
