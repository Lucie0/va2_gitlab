package cz.mendelu.pef.thoughtsreader.ui.elements

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
//import cz.mendelu.pef.thoughtsreader.ui.theme.basicTextColor
//import cz.mendelu.pef.thoughtsreader.ui.theme.getTintColor

@Composable
fun OrangeButton(
    text: String,
    icon:  ImageVector? = null,
    enabled: Boolean = true,
    modifier: Modifier? = Modifier,
    onClick: () -> Unit
){
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
//            containerColor = getTintColor(),
//            contentColor = basicTextColor()
        ),
        contentPadding = PaddingValues(start = if (icon == null) 24.dp else 16.dp, end=24.dp),
        enabled = enabled,
        modifier = Modifier
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = text,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
        }
        Text(text)
    }

}