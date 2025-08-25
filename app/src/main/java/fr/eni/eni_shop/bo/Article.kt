package fr.eni.eni_shop.bo

import java.util.Date

data class Article (
    var id : Long,
    val name : String,
    val description : String,
    val price : Double,
    val urlImage : String,
    val category : String,
    val date : Date
)