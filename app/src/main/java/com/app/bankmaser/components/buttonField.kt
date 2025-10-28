package com.app.bankmaser.components

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.bankmaser.ui.theme.Red
import com.app.bankmaser.ui.theme.White

@Composable
fun ButtonField (lable:String, isLoginEnabled: Boolean, context: Context, modifier: Modifier = Modifier) {
    Button(
        onClick = { Toast.makeText(context, "login clicked", Toast.LENGTH_SHORT).show()},
        modifier
            .fillMaxWidth()
            .padding(top = 30.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Red,
            disabledContainerColor = Red.copy(alpha = 0.5f),
        )
        , enabled = isLoginEnabled,
        shape = RoundedCornerShape(12.dp)

    ) {
        Text(text = lable, color = White, fontSize = 15.sp)
    }
}
