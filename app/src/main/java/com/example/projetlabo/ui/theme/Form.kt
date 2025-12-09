package com.example.projetlabo.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Form() {
    Column {
        Text(
            "Grand Titre",
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 32.dp),
            textAlign = TextAlign.Center

        )

        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = "texte ecrit",
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = "texte ecrit",
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
        )
        Row(
            // horizontalArrangement = Arrangement.SpaceAround,
            modifier = Modifier.padding(12.dp)
        ) {
            OutlinedTextField(
                value = "texte ecrit", onValueChange = {}, modifier = Modifier.width(180.dp)

            )
            Spacer(modifier = Modifier.width(25.dp))
            OutlinedTextField(
                value = "texte ecrit", onValueChange = {}, modifier = Modifier.width(180.dp)
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        Box(
            contentAlignment = Alignment.Center
        ){

        Button(
            onClick = {},
            modifier = Modifier
                .height(100.dp)
                .width(160.dp)
                .background(
                    Color(0xFFBDBDBD)
                )
                .padding(12.dp)
            ) {
            Text("bouton")
        }
        }

    }
}
