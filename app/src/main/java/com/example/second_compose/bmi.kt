//package com.example.second_compose
//
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.activity.enableEdgeToEdge
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.foundation.text.KeyboardOptions
//import com.example.second_compose.ui.theme.Second_composeTheme
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            Second_composeTheme {
//                Surface(
//                    modifier = Modifier.fillMaxSize(),
//                    color = MaterialTheme.colorScheme.background
//                ) {
//                    BMICalculator()
//                }
//            }
//        }
//    }
//}
//
//@Composable
//fun BMICalculator() {
//
//    var heightInput by remember { mutableStateOf("") }
//    var weightInput by remember { mutableStateOf("") }
//    var bmi by remember { mutableStateOf<Double?>(null) }
//
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(20.dp),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Text("BMI Calculator", style = MaterialTheme.typography.headlineMedium)
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        OutlinedTextField(
//            value = heightInput,
//            onValueChange = { heightInput = it },
//            label = { Text("Height (m)") },
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
//            singleLine = true
//        )
//
//        Spacer(modifier = Modifier.height(10.dp))
//
//        OutlinedTextField(
//            value = weightInput,
//            onValueChange = { weightInput = it },
//            label = { Text("Weight (kg)") },
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
//            singleLine = true
//        )
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        Button(onClick = {
//            val height = heightInput.toDoubleOrNull()
//            val weight = weightInput.toDoubleOrNull()
//
//            if (height != null && weight != null && height > 0) {
//                val calculatedBmi = weight / (height * height)
//                bmi = String.format("%.2f", calculatedBmi).toDouble()
//            } else {
//                bmi = null
//            }
//        }) {
//            Text("Calculate")
//        }
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        bmi?.let {
//            Text("Your BMI: $it", style = MaterialTheme.typography.bodyLarge)
//
//            val category = when {
//                it < 18.5 -> "Underweight"
//                it in 18.5..24.9 -> "Normal weight"
//                it in 25.0..29.9 -> "Overweight"
//                else -> "Obese"
//            }
//
//            Text("Category: $category", style = MaterialTheme.typography.bodyMedium)
//        }
//    }
//}
//
//@Preview(showBackground = true)
//@Composable
//fun BMICalculatorPreview() {
//    Second_composeTheme {
//        BMICalculator()
//    }
//}
