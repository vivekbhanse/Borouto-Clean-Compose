package com.reminder.borutoapp.data.local

import androidx.room.TypeConverters

class DatabaseConverter {
    private val separator = ","

    @TypeConverters
    fun convertListToString(list: List<String>): String {
        val stringBuilder = StringBuilder()
        for (item in list) {
            stringBuilder.append(item).append(separator)
        }
        stringBuilder.setLength(stringBuilder.length - separator.length)
        return stringBuilder.toString()

    }
    @TypeConverters
    fun convertStringToList(string: String): List<String> {
        return string.split(separator)
    }

}