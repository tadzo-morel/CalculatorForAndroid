package com.example.projetlabo.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Calculator() {
    // Les états de la calculatrice. `rememberSaveable` est utilisé pour conserver l'état
    // lors des changements de configuration (ex: rotation de l'écran).
    var display by rememberSaveable { mutableStateOf("0") }
    var operator by rememberSaveable { mutableStateOf<Char?>(null) }
    var operand by rememberSaveable { mutableStateOf<Double?>(null) }

    // --- Fonctions logiques de la calculatrice ---

    /**
     * Gère l'appui sur un chiffre.
     */
    fun onDigit(c: Char) {
        if (operator == null) {
            if (display == "0") {
                display = c.toString()
            } else {
                display += c.toString()
            }
        } else {
            if (operand == null) {
                operand = display.toDoubleOrNull()
                display = c.toString()
            } else {
                display += c.toString()
            }
        }
    }

    /**
     * Gère l'appui sur un opérateur.
     */
    fun onOperator(opt: Char) {
        operator = opt
    }

    /**
     * Gère l'appui sur le bouton "=".
     */
    fun onEquals() {
        val currentOperand = display.toDoubleOrNull()
        if (operand != null && currentOperand != null && operator != null) {
            val results: Double = when (operator) {
                '+' -> operand!! + currentOperand
                '-' -> operand!! - currentOperand
                '*' -> operand!! * currentOperand
                '÷' -> {
                    if (currentOperand == 0.0) {
                        display = "Error" // Affiche une erreur au lieu de planter
                        return
                    }
                    operand!! / currentOperand
                }
                else -> 0.0
            }
            display = results.toString()
            operator = null
            operand = null
        }
    }

    /**
     * Gère l'appui sur le bouton "C" (Clear).
     */
    fun onClear() {
        display = "0"
        operator = null
        operand = null
    }

    /**
     * Gère l'appui sur le bouton "DEL" (Delete).
     */
    fun onDelete() {
        if (display.length > 1) {
            display = display.dropLast(1)
        } else {
            display = "0"
        }
    }

    /**
     * Gère l'appui sur le bouton "+/-" (Toggle Sign).
     */
    fun onToggleSign() {
        if (display != "0" && display.isNotEmpty() && display != "Error") {
            display = if (display.startsWith("-")) {
                display.removePrefix("-")
            } else {
                "-$display"
            }
        }
    }

    /**
     * Gère l'appui sur le bouton "." (Decimal).
     */
    fun onDecimal() {
        if (!display.contains(".")) {
            display += "."
        }
    }


    // --- Interface Utilisateur (UI) ---
    Column(
        modifier = Modifier
            .fillMaxSize() // Remplir toute la taille pour le responsive
            .padding(8.dp)
    ) {
        // Afficheur de la calculatrice
        Box(
            modifier = Modifier
                .weight(2f) // Poids de 2 pour prendre plus de place verticalement
                .fillMaxWidth()
                .background(
                    Color(0xFFBDBDBD),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(horizontal = 15.dp, vertical = 20.dp),
            contentAlignment = Alignment.BottomEnd
        ) {
            val textSize = when {
                display.length > 15 -> 30.sp
                display.length > 10 -> 45.sp
                else -> 60.sp
            }
            Text(
                text = display,
                fontSize = textSize,
                textAlign = TextAlign.End,
                maxLines = 1,
                softWrap = false,
            )
        }

        // Modificateur pour les rangées de boutons, avec un poids pour le responsive vertical
        val rowModifier = Modifier
            .fillMaxWidth()
            .weight(1f)
        // Modificateur pour les boutons, pour qu'ils remplissent la hauteur de leur rangée
        val btnModifier = Modifier
            .weight(1f)
            .fillMaxHeight()

        // Espacement entre les rangées
        val rowSpacing = 8.dp

        // Rangée 1: C, DEL, ±, ÷
        Row(modifier = rowModifier, horizontalArrangement = Arrangement.spacedBy(rowSpacing)) {
            OutlinedButton(onClick = { onClear() }, modifier = btnModifier) { Text("C") }
            OutlinedButton(onClick = { onDelete() }, modifier = btnModifier) { Text("DEL") }
            OutlinedButton(onClick = { onToggleSign() }, modifier = btnModifier) { Text("±") }
            OutlinedButton(onClick = { onOperator('÷') }, modifier = btnModifier) { Text("÷") }
        }

        // Rangée 2: 7, 8, 9, *
        Row(modifier = rowModifier, horizontalArrangement = Arrangement.spacedBy(rowSpacing)) {
            for (number in listOf('7', '8', '9')) {
                Button(onClick = { onDigit(c = number) }, modifier = btnModifier) { Text("$number") }
            }
            OutlinedButton(onClick = { onOperator('*') }, modifier = btnModifier) { Text("*") }
        }

        // Rangée 3: 4, 5, 6, -
        Row(modifier = rowModifier, horizontalArrangement = Arrangement.spacedBy(rowSpacing)) {
            for (number in listOf('4', '5', '6')) {
                Button(onClick = { onDigit(c = number) }, modifier = btnModifier) { Text("$number") }
            }
            OutlinedButton(onClick = { onOperator('-') }, modifier = btnModifier) { Text("-") }
        }

        // Rangée 4: 1, 2, 3, +
        Row(modifier = rowModifier, horizontalArrangement = Arrangement.spacedBy(rowSpacing)) {
            for (number in listOf('1', '2', '3')) {
                Button(onClick = { onDigit(c = number) }, modifier = btnModifier) { Text("$number") }
            }
            OutlinedButton(onClick = { onOperator('+') }, modifier = btnModifier) { Text("+") }
        }

        // Rangée 5: 0, ., =
        Row(modifier = rowModifier, horizontalArrangement = Arrangement.spacedBy(rowSpacing)) {
            Button(onClick = { onDigit('0') }, modifier = btnModifier.weight(2.1f)) { Text("0") } // Poids de 2.1 pour occuper 2 espaces + espacement
            OutlinedButton(onClick = { onDecimal() }, modifier = btnModifier) { Text(".") }
            OutlinedButton(onClick = { onEquals() }, modifier = btnModifier) { Text("=") }
        }
    }
}
