package com.example.practicacalculadora

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicacalculadora.ui.theme.PracticaCalculadoraTheme

@Composable
fun Calculator(modifier: Modifier = Modifier) {
    var display by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableStateOf("") }
    var operator by remember { mutableStateOf("") }
    var newNumber by remember { mutableStateOf(true) }
    var memory by remember { mutableDoubleStateOf(0.0) }
    val isMemoryEmpty = memory == 0.0

    fun onNumeroClick(numero: String) {
        if (newNumber) {
            display = numero
            newNumber = false
        } else {
            display += numero
        }
    }

    fun onOperadorClick(op: String) {
        firstNumber = display
        operator = op
        newNumber = true
    }

    fun onBorrarUltimoDigito() {
        if (display.length > 1) {
            display = display.dropLast(1)
        } else {
            display = "0"
            newNumber = true
        }
    }

    fun onLimpiarClick() {
        display = "0"
        firstNumber = ""
        operator = ""
        newNumber = true
    }

    fun onMemoryClear() { memory = 0.0 }
    fun onMemoryRecall() { display = if (memory % 1 == 0.0) memory.toInt().toString() else memory.toString(); newNumber = true }
    fun onMemoryStore() { memory = display.toDoubleOrNull() ?: 0.0 }
    fun onMemoryAdd() { memory += display.toDoubleOrNull() ?: 0.0 }
    fun onMemorySubtract() { memory -= display.toDoubleOrNull() ?: 0.0 }


    Column(
        modifier = modifier.padding(8.dp)
    ) {
        MemoryPanel(
            onMemoryClear = { onMemoryClear() },
            onMemoryRecall = { onMemoryRecall() },
            onMemoryStore = { onMemoryStore() },
            onMemoryAdd = { onMemoryAdd() },
            onMemorySubtract = { onMemorySubtract() },
            enabledMC = !isMemoryEmpty,
            enabledMR = !isMemoryEmpty,
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = display,
                style = MaterialTheme.typography.headlineLarge,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
        }
        NumberPanel(
            onNumberClick = { numero ->
                onNumeroClick(numero)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )
        OperationsPanel(
            onOperatorClick = { operator ->
                onOperadorClick(operator)
            },
            onIgualClick = {
                if (firstNumber.isNotEmpty() && operator.isNotEmpty()) {
                    val num1 = firstNumber.toDoubleOrNull() ?: 0.0
                    val num2 = display.toDoubleOrNull() ?: 0.0
                    val resultado = when (operator) {
                        "+" -> num1 + num2
                        "-" -> num1 - num2
                        "*" -> num1 * num2
                        "/" -> if (num2 != 0.0) num1 / num2 else Double.POSITIVE_INFINITY
                        else -> 0.0
                    }
                    display = if (resultado % 1 == 0.0) {
                        resultado.toInt().toString()
                    } else {
                        resultado.toString()
                    }
                    firstNumber = ""
                    operator = ""
                    newNumber = true
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )
        ClearPanel(
            onClearOneClick = {
                onBorrarUltimoDigito()
            },
            onClearAllClick = {
                onLimpiarClick()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        )
    }
}

@Composable
fun MemoryPanel(
    onMemoryClear: () -> Unit,
    onMemoryRecall: () -> Unit,
    onMemoryStore: () -> Unit,
    onMemoryAdd: () -> Unit,
    onMemorySubtract: () -> Unit,
    enabledMC: Boolean,
    enabledMR: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
    ) {
        TextButton(
            text = "MC",
            onClick = { onMemoryClear() },
            modifier = Modifier.weight(1f)
        )
        TextButton(
            text = "MR",
            onClick = { onMemoryRecall() },
            modifier = Modifier.weight(1f)
        )
        TextButton(
            text = "MS",
            onClick = { onMemoryStore() },
            modifier = Modifier.weight(1f)
        )
        TextButton(
            text = "M+",
            onClick = { onMemoryAdd() },
            modifier = Modifier.weight(1f)
        )
        TextButton(
            text = "M-",
            onClick = { onMemorySubtract() },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun NumberPanel(
    onNumberClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        TextButton(
            text = "1",
            onClick = { onNumberClick("1") },
            modifier = modifier.weight(1f)
        )
        TextButton(
            text = "2",
            onClick = { onNumberClick("2") },
            modifier = modifier.weight(1f)
        )
        TextButton(
            text = "3",
            onClick = { onNumberClick("3") },
            modifier = modifier.weight(1f)
        )
    }
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        TextButton(
            text = "4",
            onClick = { onNumberClick("4") },
            modifier = modifier.weight(1f)
        )
        TextButton(
            text = "5",
            onClick = { onNumberClick("5") },
            modifier = modifier.weight(1f)
        )
        TextButton(
            text = "6",
            onClick = { onNumberClick("6") },
            modifier = modifier.weight(1f)
        )
    }
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        TextButton(
            text = "7",
            onClick = { onNumberClick("7") },
            modifier = modifier.weight(1f)
        )
        TextButton(
            text = "8",
            onClick = { onNumberClick("8") },
            modifier = modifier.weight(1f)
        )
        TextButton(
            text = "9",
            onClick = { onNumberClick("9") },
            modifier = modifier.weight(1f)
        )
    }
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        TextButton(
            text = "0",
            onClick = { onNumberClick("0") },
            modifier = modifier.weight(1f)
        )
    }
}

@Composable
fun OperationsPanel(
    onOperatorClick: (operation: String) -> Unit,
    onIgualClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row {
        TextButton(
            text = "+",
            onClick = { onOperatorClick("+") },
            modifier = Modifier
                .weight(1f)
                .padding(8.dp),
        )
        TextButton(
            text = "-",
            onClick = { onOperatorClick("-") },
            modifier = Modifier
                .weight(1f)
                .padding(8.dp),
        )
        TextButton(
            text = "*",
            onClick = { onOperatorClick("*") },
            modifier = Modifier
                .weight(1f)
                .padding(8.dp),
        )
        TextButton(
            text = "/",
            onClick = { onOperatorClick("/") },
            modifier = Modifier
                .weight(1f)
                .padding(8.dp),
        )
    }
    Row {
        TextButton(
            text = "=",
            onClick = { onIgualClick() },
            modifier = Modifier
                .weight(1f)
                .padding(8.dp),
        )
    }
}

@Composable
fun ClearPanel(
    onClearOneClick: () -> Unit,
    onClearAllClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row {
        TextButton(
            text = "C",
            onClick = { onClearOneClick() },
            modifier = modifier.weight(1f)
        )
        TextButton(
            text = "CE",
            onClick = { onClearAllClick() },
            modifier = modifier.weight(1f)
        )
    }
}

@Preview
@Composable
fun OperationsPanelPreview() {
    PracticaCalculadoraTheme {
        OperationsPanel(
            onOperatorClick = {},
            onIgualClick = {}
        )
    }
}

@Preview
@Composable
fun ClearPanelPreview() {
    PracticaCalculadoraTheme {
        ClearPanel(
            onClearOneClick = {},
            onClearAllClick = {}
        )
    }
}

@Preview
@Composable
fun NumberPanelPreview() {
    PracticaCalculadoraTheme {
        NumberPanel(onNumberClick = {})
    }
}

@Preview
@Composable
fun CalculatorPreview() {
    PracticaCalculadoraTheme {
        Calculator()
    }
}

@Composable
fun TextButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier
    ) {
        Text(
            text,
            fontSize = 16.sp,
        )
    }
}