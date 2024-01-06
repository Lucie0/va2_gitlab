package cz.mendelu.pef.thoughtsreader.vision

import com.google.mlkit.vision.label.ImageLabel
import com.google.mlkit.vision.text.Text

interface OnImageFoundListener {
//    fun imageFound(text: Text)
    fun imageFound(labels: List<ImageLabel>)
    fun onFailure(exception: Exception)
}