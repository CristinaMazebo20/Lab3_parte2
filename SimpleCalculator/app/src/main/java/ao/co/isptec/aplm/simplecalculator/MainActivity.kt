package ao.co.isptec.aplm.simplecalculator

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import ao.co.isptec.aplm.simplecalculator.ui.theme.SimpleCalculatorTheme
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Calculator(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Calculator( modifier: Modifier = Modifier) {

        val context = LocalContext.current
        var a by remember { mutableStateOf("") }
        var b by remember { mutableStateOf("") }
        var result by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
            Text(text = "Simple Calculator")
        TextField(value = a, onValueChange = { a = it }, label = { Text("Value A") })
        TextField(value = b, onValueChange = { b = it }, label = { Text("Value B") })

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = {
                val numA = a.toDoubleOrNull() ?: 0.0
                val numB = b.toDoubleOrNull() ?: 0.0
                result = (numA + numB).toString()
            }) {
                Text("+")
            }
            Button(onClick = {
                val numA = a.toDoubleOrNull() ?: 0.0
                val numB = b.toDoubleOrNull() ?: 0.0
                result = (numA - numB).toString()
            }) {
                Text("-")
            }
            Button(onClick = {
                val numA = a.toDoubleOrNull() ?: 0.0
                val numB = b.toDoubleOrNull() ?: 0.0
                result = (numA * numB).toString()
            }) {
                Text("*")
            }
            Button(onClick = {
                val numA = a.toDoubleOrNull() ?: 0.0
                val numB = b.toDoubleOrNull() ?: 0.0
                    if(b.toDoubleOrNull() != 0.0 ) {
                        result = (numA / numB).toString()
                    }
                else{
                        Toast.makeText(context, "Não é possível dividir por zero", Toast.LENGTH_SHORT).show()
                }
            }) {
                Text("%")
            }
        }

        Text("Result: $result")
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    SimpleCalculatorTheme {
        Calculator()
    }
}