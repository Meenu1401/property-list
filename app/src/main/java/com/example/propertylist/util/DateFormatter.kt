package com.example.propertylist.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateFormatter {
    fun dateFromDotNetDate(dotNetDate: String): Date {
        val startIndex = dotNetDate.indexOf("(") + 1
        val endIndex = dotNetDate.indexOf("+")
        val date = dotNetDate.substring(startIndex, endIndex)
        val unixTime = date.toLong()
        return Date(unixTime)
    }

    fun Date.formattedDateFromString(): String {
        return SimpleDateFormat("d MMM", Locale.getDefault()).format(this)
    }
}
