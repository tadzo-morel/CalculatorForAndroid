package com.example.projetlabo.ui.theme

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Calculator() {
    var  display by rememberSaveable { mutableStateOf<String>("0") }
    var operator by rememberSaveable { mutableStateOf<Char?>( null) }
    var operand by rememberSaveable { mutableStateOf<Int?>(null) }
    fun Ondigit(c: Char){
        if(display=="0")
            display=c.toString()
        else
            if (operator==null)
                display +=c.toString()
            else{
                if (operand==null){
                    operand=display.toInt()
                    display=c.toString()
                }
                else{
                    display+=c.toString()
                }
            }

    }

    fun onOperator(opt: Char){
        operator=opt
    }
    fun onEquals(){
        var results=0.0
        when(operator){

            '+'->{results=operand!!.toDouble()+display.toDouble() }
            '-'->{results=operand!!.toDouble()+display.toDouble()}
            '*'->{results=operand!!.toDouble()+display.toDouble()}
            '÷'->{results=operand!!.toDouble()+display.toDouble()}


        }
        display=results.toString()
        operator=null
        operand=null
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(15.dp)
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                //.height(100.dp)
                .fillMaxWidth()
                .padding(10.dp)
                .background(
                    Color(0xFFBDBDBD),
                    RoundedCornerShape(topStart = 12.dp, 12.dp)
                ),
            contentAlignment = Alignment.BottomEnd
        ) {
            Text(
                text = display,
                fontSize = 30.sp,
                modifier = Modifier.padding(15.dp)
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
        val btnModifier = Modifier
            .padding(5.dp)
            .weight(1f)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {

            OutlinedButton(
                onClick = {},
                modifier = btnModifier
            ) {
                Text("c")
            }
            OutlinedButton(
                onClick = {},
                modifier = btnModifier
            ) {
                Text("DEL")
            }
            OutlinedButton(
                onClick = {},
                modifier = btnModifier
            ) {
                Text("±")
            }
            OutlinedButton(
                onClick = {onOperator('÷')},
                modifier = btnModifier
            ) {
                Text("÷")
            }
        }


        Spacer(modifier = Modifier.height(5.dp))
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            for (number in listOf<Char>('7','8','9') )
                Button(
                    onClick = {Ondigit(c=number)},
                    modifier = btnModifier
                ) {
                    Text("$number")

                }
            OutlinedButton(
                onClick = {onOperator('*')},
                modifier = btnModifier
            ) {
                Text("*")
            }
        }
        Spacer(modifier = Modifier.height(5.dp))
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            for (number in listOf<Char>('4','5','6'))
                Button(
                    onClick = {Ondigit(c=number)},
                    modifier = btnModifier
                ) {
                    Text("$number")

                }
            OutlinedButton(
                onClick = {onOperator('-')},
                modifier = btnModifier
            ) {
                Text("-")
            }
        }

        Spacer(modifier = Modifier.height(5.dp))
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            for (number in listOf<Char>('1','2','3'))
                Button(
                    onClick = {Ondigit(c=number)},
                    modifier = btnModifier
                ) {
                    Text("$number")

                }
            OutlinedButton(
                onClick = {onOperator('+')},
                modifier = btnModifier
            ) {
                Text("+")
            }
        }
        Spacer(modifier = Modifier.height(5.dp))
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
                Button(
                    onClick = {Ondigit('0')},
                    modifier = btnModifier
                ) {
                    Text("0")

                }

            OutlinedButton(
                onClick = {},
                modifier = btnModifier
            ) {
                Text(".")
            }
            OutlinedButton(
                onClick = {onEquals()},
                modifier = btnModifier
            ) {
                Text("=")
            }
        }

    }
}
