package com.app.bankmaser.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.bankmaser.R

@Composable
fun outlineTextField(hint: String,value:String,onValueChange:(String)->Unit,modifier: Modifier=Modifier) {
    val helpfont = dimensionResource(id = R.dimen.text_size_small).value.sp

    OutlinedTextField(
        value=value,
        onValueChange =onValueChange,
        Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        label = { Text(text = hint, fontSize = helpfont) },
        placeholder = { Text(stringResource(R.string.username), fontSize = helpfont) },
        )
}