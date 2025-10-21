package com.app.bankmaser

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.app.bankmaser.ui.theme.LightRed

@Composable
fun Services(imageId: Int, info: String, modifier: Modifier = Modifier,    onClick: () -> Unit = {} ) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(15.dp)
//            .clip(CircleShape)
            .clip(RoundedCornerShape(16.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = ripple(
                    bounded = true,
                    color =LightRed.copy(alpha = 0.5f)
                )
            ) {
                onClick()
            }
    ) {
        Image(
            painterResource(imageId),
            contentDescription = info,
            modifier = Modifier
                .size(40.dp)

        )
        Text(
            text = info,
            textAlign = TextAlign.Center,
            modifier= Modifier.padding(5.dp)

        )

    }
}
