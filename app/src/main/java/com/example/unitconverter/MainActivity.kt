package com.example.unitconverter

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.unitconverter.ui.theme.UnitConverterTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitConverterTheme {
                    UnitConverter()
            }
        }
    }
}

@Composable
fun Convert(inputUnit: String, outputUnit: String): Double {
    var conversionFactor = 1.0

    if (inputUnit == "Meter") {
        if (outputUnit == "Centimeter") conversionFactor = 100.0
        else if (outputUnit == "Millimeter") conversionFactor = 1000.0
        else if (outputUnit == "Foot") conversionFactor = 3.28084
        else if (outputUnit == "Inch") conversionFactor = 39.3701
        else if (outputUnit == "Meter") conversionFactor = 1.0
    }

    else if (inputUnit == "Centimeter") {
        if (outputUnit == "Meter") conversionFactor = 0.01
        else if (outputUnit == "Millimeter") conversionFactor = 10.0
        else if (outputUnit == "Foot") conversionFactor = 0.0328084
        else if (outputUnit == "Inch") conversionFactor = 0.393701
        else if (outputUnit == "Centimeter") conversionFactor = 1.0
    }

    else if (inputUnit == "Millimeter") {
        if (outputUnit == "Meter") conversionFactor = 0.001
        else if (outputUnit == "Centimeter") conversionFactor = 0.1
        else if (outputUnit == "Foot") conversionFactor = 0.00328084
        else if (outputUnit == "Inch") conversionFactor = 0.0393701
        else if (outputUnit == "Millimeter") conversionFactor = 1.0
    }

    else if (inputUnit == "Foot") {
        if (outputUnit == "Meter") conversionFactor = 0.3048
        else if (outputUnit == "Centimeter") conversionFactor = 30.48
        else if (outputUnit == "Millimeter") conversionFactor = 304.8
        else if (outputUnit == "Inch") conversionFactor = 12.0
        else if (outputUnit == "Foot") conversionFactor = 1.0
    }

    else if (inputUnit == "Inch") {
        if (outputUnit == "Meter") conversionFactor = 0.0254
        else if (outputUnit == "Centimeter") conversionFactor = 2.54
        else if (outputUnit == "Millimeter") conversionFactor = 25.4
        else if (outputUnit == "Foot") conversionFactor = 0.0833333
        else if (outputUnit == "Inch") conversionFactor = 1.0
    }

    return conversionFactor
}


@Composable
fun UnitConverter(){

    var input by remember { mutableStateOf("") }
    var iExpandable by remember { mutableStateOf(false)}
    var oExpandable by remember { mutableStateOf(false)}
    var output by remember { mutableStateOf(0.00)}
    var inputUnit by remember { mutableStateOf("Select") }
    var outputUnit by remember { mutableStateOf("Select") }
    var conversionFactor by remember { mutableStateOf(0.00) }

    var customTextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontSize = 32.sp,
    )



    Column( modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally) {

        var context= LocalContext.current

        Text("Unit Converter" , style = customTextStyle)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField( value = input, onValueChange = { input = it }, placeholder = {Text("Enter Value")})
        Spacer(modifier = Modifier.height(16.dp))
        Row {
            Box {
                Button(onClick = {
                    if (iExpandable == false) iExpandable = true
                    else iExpandable = false
                })
                {
                    Text(inputUnit)
                    Icon(
                        Icons.Default.ArrowDropDown,
                        contentDescription = "Arrow Drop Down"
                    )
                }
                DropdownMenu(expanded = iExpandable, onDismissRequest = { iExpandable = false }) {
                    DropdownMenuItem(
                        text = { Text("Meter") },
                        onClick = { inputUnit = "Meter"
                            iExpandable = false})
                    DropdownMenuItem(
                        text = { Text("Centimeter") },
                        onClick = { inputUnit = "Centimeter"
                            iExpandable = false})
                    DropdownMenuItem(
                        text = { Text("Millimeter") },
                        onClick = { inputUnit = "Millimeter"
                            iExpandable = false})
                    DropdownMenuItem(
                        text = { Text("Inch") },
                        onClick = { inputUnit = "Inch"
                            iExpandable = false})
                    DropdownMenuItem(
                        text = { Text("Foot") },
                        onClick = { inputUnit = "Foot"
                            iExpandable = false})
                }
            }

            Spacer(modifier = Modifier.width(32.dp))

            Box {
                Button(onClick = {
                    if (oExpandable == false) oExpandable = true
                    else oExpandable = false
                })
                {
                    Text(outputUnit)
                    Icon(
                        Icons.Default.ArrowDropDown,
                        contentDescription = "Arrow Drop Down"
                    )
                }
                DropdownMenu(expanded = oExpandable, onDismissRequest = { oExpandable = false }) {
                    DropdownMenuItem(
                        text = { Text("Meter") },
                        onClick = { outputUnit = "Meter"
                            oExpandable = false})
                    DropdownMenuItem(
                        text = { Text("Centimeter") },
                        onClick = { outputUnit = "Centimeter"
                            oExpandable = false})
                    DropdownMenuItem(
                        text = { Text("Millimeter") },
                        onClick = { outputUnit = "Millimeter"
                            oExpandable = false})
                    DropdownMenuItem(
                        text = { Text("Inch") },
                        onClick = { outputUnit = "Inch"
                            oExpandable = false})
                    DropdownMenuItem(
                        text = { Text("Foot") },
                        onClick = { outputUnit = "Foot"
                            oExpandable = false})
                }
            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        conversionFactor = Convert(inputUnit, outputUnit)

        val inputDouble = input.toDoubleOrNull()
        conversionFactor = Convert(inputUnit, outputUnit)
        output = if (inputDouble != null && inputUnit != "Select" && outputUnit != "Select") {
            inputDouble * conversionFactor
        } else {
            0.0
        }

        if( outputUnit != "Select" && inputUnit != "Select" && output != null)
        Text("Result : $output $outputUnit", style = MaterialTheme.typography.bodyMedium )

    }
}

@Preview(showBackground = true)
@Composable
fun UnitConverterPreview(){
    UnitConverter()
}