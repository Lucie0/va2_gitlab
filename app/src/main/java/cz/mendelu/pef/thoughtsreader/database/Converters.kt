package cz.mendelu.pef.thoughtsreader.database

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter

// todo prevod jednim a druhym smerem z listu na string a neopak, dve metody
@ProvidedTypeConverter
class Converters {
    @TypeConverter
    fun fromListToString(value: List<String?>?): String? {
        value?.let {
            var string = ""
            value.forEach {
                string += it
                string += ","
            }
            return string.dropLast(1)
        } ?: run {
            return null
        }
    }

    @TypeConverter
    fun fromStringtoList(value: String?): List<String?>? {
        println("*** FROM STRING TO LIST")
        println("**value:$value")
        value?.let {
            if (value == ","){
                return null
            } else {
                val sequence = value.splitToSequence(",")
                println("seq: ${sequence}")
//                sequence.drop(sequence.count()-1)
                var list = listOf<String>()
                sequence.forEach {
                    println(it)
                    list = list.plus(it)
                }
                println(list)
                list.dropLast(1)
                println(list)
                return list
            }
        } ?: run {
            return null
        }
    }


}