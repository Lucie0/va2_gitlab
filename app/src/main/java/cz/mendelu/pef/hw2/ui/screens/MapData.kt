package cz.mendelu.pef.hw2.ui.screens

import cz.mendelu.pef.hw2.database.Line
import cz.mendelu.pef.hw2.database.Restaurant

class MapData {
    var restaurants: List<Restaurant> = mutableListOf()
    var bounds: List<Line> = mutableListOf()
}
