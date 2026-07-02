package com.excel.unitconverter

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.contentValuesOf
import com.excel.unitconverter.ui.theme.UnitConverterTheme
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.foundation.BorderStroke
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.Sync


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitConverterTheme {
                uniconv()
            }
        }
    }
    @SuppressLint("SuspiciousIndentation")
    @Composable
    fun uniconv() {
            var ip by remember { mutableStateOf("") }
            var op by remember { mutableStateOf("") }
            var ipunit by remember { mutableStateOf("") }
            var opunit by remember { mutableStateOf("") }
            var expandedin by remember { mutableStateOf(false) }
            var expandedout by remember { mutableStateOf(false) }
            var conversionfactor by remember { mutableStateOf(0.001) }
            var oconversionfactor by remember { mutableStateOf(0.001) }
            var inunitname by remember { mutableStateOf("Select") }
            var outunitname by remember { mutableStateOf("Select") }
            var context= LocalContext.current
            var dispout  by remember { mutableStateOf("") }
        fun converting() {
            val inputvalue = ip.toDoubleOrNull()?: 0.0
            val outputvalue = inputvalue * conversionfactor / oconversionfactor
            op = outputvalue.toString()
            dispout=opunit


        }
        val customtext = TextStyle(
            fontFamily = FontFamily.Monospace,
            fontSize = 20.sp,
            color = Color.Black
        )
        val customtext2 = TextStyle(
            fontFamily = FontFamily.Monospace,
            fontSize = 20.sp,
            color = Color.White
        )



            Column(
                modifier = Modifier.fillMaxSize()
                , verticalArrangement = Arrangement.Center
                , horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Unit Converter", modifier = Modifier.padding(20.dp),style= customtext)
                Spacer(modifier = Modifier.height(25.dp))
                OutlinedTextField(value = ip,shape = RoundedCornerShape(15.dp), onValueChange =
                    {
                        ip=it
                    },
                    label ={Text("Enter value")},)
                Spacer(modifier = Modifier.height(18.dp))
                Row() {
                    Box {
                        Button(onClick = { expandedin=true},
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White,
                                contentColor = Color.Black),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(2.dp, Color.LightGray)) {
                            Icon(Icons.Filled.Balance, contentDescription = null)
                            Text(inunitname)
                            Icon(Icons.Filled.ArrowDropDown, contentDescription = null)
                        }
                        DropdownMenu(expanded = expandedin, onDismissRequest = { expandedin=false }) {
                            DropdownMenuItem(text = { Text("Gram") },
                                onClick = { ipunit="Gram"
                                expandedin=false
                                conversionfactor=0.001
                                    inunitname=ipunit
                                })
                            DropdownMenuItem(text = { Text("Kilogram") },
                                onClick = { ipunit="Kilogram"
                                    expandedin=false 
                                conversionfactor=1.0
                                    inunitname=ipunit
                                    })
                            DropdownMenuItem(text = { Text("Milligram") },
                                onClick = { ipunit="Milligram"
                                    expandedin=false
                                conversionfactor=0.000001
                                    inunitname=ipunit})
                            DropdownMenuItem(text = { Text("Ton") },
                                onClick = { ipunit="Ton"
                                    expandedin=false
                                conversionfactor=1000.0
                                    inunitname=ipunit})


                        }

                    }
                    Spacer(modifier = Modifier.width(18.dp))
                    Box {
                        Button(onClick = { expandedout=true},
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White,contentColor = Color.Black),
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(2.dp, Color.LightGray)) {
                            Icon(Icons.Filled.Balance, contentDescription = null)
                            Text(outunitname)
                            Icon(Icons.Filled.ArrowDropDown, contentDescription = null)
                        }
                        DropdownMenu(expanded = expandedout, onDismissRequest = { expandedout=false }) {
                        DropdownMenuItem(text = { Text("Gram") },
                            onClick = { opunit="Gram"
                                expandedout=false
                                oconversionfactor=0.001
                                outunitname=opunit
                                })
                        DropdownMenuItem(text = { Text("Kilogram") },
                            onClick = { opunit="Kilogram"
                                expandedout=false
                                oconversionfactor=1.0
                                outunitname=opunit })
                        DropdownMenuItem(text = { Text("Milligram") },
                            onClick = { opunit="Milligram"
                                expandedout=false
                                oconversionfactor=0.000001
                                outunitname=opunit })
                        DropdownMenuItem(text = { Text("Ton") },
                            onClick = { opunit="Ton"
                                expandedout=false
                                oconversionfactor=1000.0
                                outunitname=opunit })


                    }


                    }
                    Spacer(modifier = Modifier.height(18.dp))
                }
                Spacer(modifier = Modifier.height(30.dp))
                Button(onClick = { converting() }) {
                    Icon(Icons.Filled.Sync, contentDescription = null)
                    Text(text = "CONVERT",style= customtext2)
                }


                Text(text = "Output : $op  $dispout", modifier = Modifier.padding(40.dp),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 20.sp)
            }
    }
        @Preview(showBackground = true)
        @Composable
        fun uniconvPreview() {
            uniconv()
        }
    }


