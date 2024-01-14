package cz.mendelu.pef.thoughtsreader.mock

import cz.mendelu.pef.thoughtsreader.model.Label

object DatabaseMock {

        private val alcohol = Label(1, "Alcohol")
        private val bar = Label(2, "Bar")
        private val cat = Label(3, "Cat")
        private val hat = Label(4, "Hat")
        private val restaurant = Label(5, "Restaurant")
        private val lunch = Label(6, "Lunch")
        private val pet = Label(7, "Pet")
        private val wetsuit = Label(8, "Wetsuit")

        val all = listOf(
            alcohol,
            bar,
            cat,
            hat,
            restaurant,
            lunch,
            pet,
            wetsuit
        )
}