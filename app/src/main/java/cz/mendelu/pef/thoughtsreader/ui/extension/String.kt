package cz.mendelu.pef.thoughtsreader.ui.extension

fun String.removeDashesFromText(): String {
    return this.replace("_", " ")
}
