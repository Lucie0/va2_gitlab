package cz.mendelu.pef.mlkit

import com.google.mlkit.vision.text.Text

// Listener step 32
interface OnTextFoundListener {
    fun textFound(text: Text)
    fun onFailure(exception: Exception)
}