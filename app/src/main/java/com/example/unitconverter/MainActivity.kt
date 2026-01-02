package com.example.unitconverter

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.round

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

fun Convert(inputUnit: String, outputUnit: String): Double {
    var conversionFactor = 1.0

    if (inputUnit == "Meter") {
        conversionFactor = when (outputUnit) {
            "Centimeter" -> 100.0
            "Millimeter" -> 1000.0
            "Foot" -> 3.28084
            "Inch" -> 39.3701
            "Kilometer" -> 0.001
            "Yard" -> 1.09361
            "Mile" -> 0.000621371
            "Meter" -> 1.0
            else -> 1.0
        }
    } else if (inputUnit == "Centimeter") {
        conversionFactor = when (outputUnit) {
            "Meter" -> 0.01
            "Millimeter" -> 10.0
            "Foot" -> 0.0328084
            "Inch" -> 0.393701
            "Kilometer" -> 0.00001
            "Yard" -> 0.0109361
            "Mile" -> 0.00000621371
            "Centimeter" -> 1.0
            else -> 1.0
        }
    } else if (inputUnit == "Millimeter") {
        conversionFactor = when (outputUnit) {
            "Meter" -> 0.001
            "Centimeter" -> 0.1
            "Foot" -> 0.00328084
            "Inch" -> 0.0393701
            "Kilometer" -> 0.000001
            "Yard" -> 0.00109361
            "Mile" -> 0.000000621371
            "Millimeter" -> 1.0
            else -> 1.0
        }
    } else if (inputUnit == "Foot") {
        conversionFactor = when (outputUnit) {
            "Meter" -> 0.3048
            "Centimeter" -> 30.48
            "Millimeter" -> 304.8
            "Inch" -> 12.0
            "Kilometer" -> 0.0003048
            "Yard" -> 0.333333
            "Mile" -> 0.000189394
            "Foot" -> 1.0
            else -> 1.0
        }
    } else if (inputUnit == "Inch") {
        conversionFactor = when (outputUnit) {
            "Meter" -> 0.0254
            "Centimeter" -> 2.54
            "Millimeter" -> 25.4
            "Foot" -> 0.0833333
            "Kilometer" -> 0.0000254
            "Yard" -> 0.0277778
            "Mile" -> 0.0000157828
            "Inch" -> 1.0
            else -> 1.0
        }
    } else if (inputUnit == "Kilometer") {
        conversionFactor = when (outputUnit) {
            "Meter" -> 1000.0
            "Centimeter" -> 100000.0
            "Millimeter" -> 1000000.0
            "Foot" -> 3280.84
            "Inch" -> 39370.1
            "Yard" -> 1093.61
            "Mile" -> 0.621371
            "Kilometer" -> 1.0
            else -> 1.0
        }
    } else if (inputUnit == "Yard") {
        conversionFactor = when (outputUnit) {
            "Meter" -> 0.9144
            "Centimeter" -> 91.44
            "Millimeter" -> 914.4
            "Foot" -> 3.0
            "Inch" -> 36.0
            "Kilometer" -> 0.0009144
            "Mile" -> 0.000568182
            "Yard" -> 1.0
            else -> 1.0
        }
    } else if (inputUnit == "Mile") {
        conversionFactor = when (outputUnit) {
            "Meter" -> 1609.34
            "Centimeter" -> 160934.0
            "Millimeter" -> 1609340.0
            "Foot" -> 5280.0
            "Inch" -> 63360.0
            "Kilometer" -> 1.60934
            "Yard" -> 1760.0
            "Mile" -> 1.0
            else -> 1.0
        }
    }

    return conversionFactor
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UnitConverter() {
    val focusManager = LocalFocusManager.current

    var input by remember { mutableStateOf("") }
    var iExpandable by remember { mutableStateOf(false) }
    var oExpandable by remember { mutableStateOf(false) }
    var inputUnit by remember { mutableStateOf("Select") }
    var outputUnit by remember { mutableStateOf("Select") }

    val units = remember {
        listOf(
            "Meter", "Centimeter", "Millimeter", "Kilometer", "Inch", "Foot", "Yard", "Mile"
        )
    }

    val inputDouble = input.toDoubleOrNull()
    val conversionFactor = remember(inputUnit, outputUnit) { Convert(inputUnit, outputUnit) }
    val rawOutput = if (inputDouble != null && inputUnit != "Select" && outputUnit != "Select") {
        inputDouble * conversionFactor
    } else {
        0.0
    }
    val outputFormatted = remember(rawOutput) { formatSmart(rawOutput) }

    val titleStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontSize = 28.sp
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            "Unit Converter",
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            "Length conversions",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Card(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(16.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        "Convert like a pro",
                        style = titleStyle,
                        color = MaterialTheme.colorScheme.primary
                    )

                    OutlinedTextField(
                        value = input,
                        onValueChange = { new ->
                            SuggestionHygieneNumeric(new) { input = it }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Enter value") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        shape = RoundedCornerShape(14.dp),
                        supportingText = { Text("Tip: Pick units first, then type your value.") }
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        UnitDropdown(
                            title = "From",
                            value = inputUnit,
                            expanded = iExpandable,
                            onToggle = { iExpandable = !iExpandable },
                            onDismiss = { iExpandable = false },
                            options = units,
                            onSelect = {
                                inputUnit = it
                                iExpandable = false
                                focusManager.clearFocus()
                            },
                            modifier = Modifier.weight(1f)
                        )

                        IconButton(
                            onClick = {
                                val tmp = inputUnit
                                inputUnit = outputUnit
                                outputUnit = tmp
                                focusManager.clearFocus()
                            }
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.outline_swap_horiz_24),
                                contentDescription = "Swap units"
                            )
                        }

                        UnitDropdown(
                            title = "To",
                            value = outputUnit,
                            expanded = oExpandable,
                            onToggle = { oExpandable = !oExpandable },
                            onDismiss = { oExpandable = false },
                            options = units,
                            onSelect = {
                                outputUnit = it
                                oExpandable = false
                                focusManager.clearFocus()
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Divider(color = MaterialTheme.colorScheme.outlineVariant)

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        tonalElevation = 2.dp,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                "Result",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )

                            val showHint = inputUnit == "Select" || outputUnit == "Select"
                            val resultText =
                                if (showHint) "Select units to see the result."
                                else "$outputFormatted $outputUnit"

                            Text(
                                resultText,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )

                            if (inputDouble == null && input.isNotBlank()) {
                                Text(
                                    "Please enter a valid number.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                input = ""
                                inputUnit = "Select"
                                outputUnit = "Select"
                                focusManager.clearFocus()
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Reset")
                        }

                        OutlinedButton(
                            onClick = { focusManager.clearFocus() },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("Done")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun UnitDropdown(
    title: String,
    value: String,
    expanded: Boolean,
    onToggle: () -> Unit,
    onDismiss: () -> Unit,
    options: List<String>,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(6.dp))

        Box {
            FilledTonalButton(
                onClick = onToggle,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    value,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Icon(Icons.Default.ArrowDropDown, contentDescription = "Dropdown")
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = onDismiss
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = { onSelect(option) }
                    )
                }
            }
        }
    }
}

private fun formatSmart(value: Double): String {
    val scaled = round(value * 10000.0) / 10000.0
    val s = scaled.toString()
    return if (s.contains('.')) s.trimEnd('0').trimEnd('.') else s
}

private fun SuggestionHygieneNumeric(raw: String, onClean: (String) -> Unit) {
    val cleaned = raw.filter { it.isDigit() || it == '.' || it == '-' }
        .let { s ->
            val minusHandled = if (s.count { it == '-' } > 1) s.replace("-", "") else s
            val dotHandled = if (minusHandled.count { it == '.' } > 1) {
                val first = minusHandled.indexOf('.')
                minusHandled.substring(0, first + 1) + minusHandled.substring(first + 1).replace(".", "")
            } else minusHandled
            dotHandled
        }

    onClean(cleaned)
}

@Composable
fun UnitConverterTheme(content: @Composable () -> Unit) {
    val scheme = lightColorScheme(
        primary = Color(0xFFB71C1C),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFFDAD6),
        onPrimaryContainer = Color(0xFF410002),

        secondary = Color(0xFFC62828),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFFFDAD6),
        onSecondaryContainer = Color(0xFF410002),

        tertiary = Color(0xFF8E0000),
        onTertiary = Color(0xFFFFFFFF),

        background = Color(0xFFFFFBFF),
        onBackground = Color(0xFF1C1B1F),

        surface = Color(0xFFFFFBFF),
        onSurface = Color(0xFF1C1B1F),
        surfaceVariant = Color(0xFFF4DDDB),
        onSurfaceVariant = Color(0xFF524342),

        outline = Color(0xFF857371),
        outlineVariant = Color(0xFFD7C1BE),

        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF)
    )

    MaterialTheme(
        colorScheme = scheme,
        typography = Typography(),
        content = content
    )
}
