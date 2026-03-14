package br.fatec.garca.aula3_dispositivosmoveis

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.ButtonDefaults

@Composable
fun exercicio1() {
    Column {
        Text("Texto1", fontSize = 12.sp)
        Text("Texto2", fontSize = 16.sp)
        Text("Texto3", fontSize = 20.sp)
        Text("Texto4", fontSize = 24.sp)
    }
}

@Composable
fun exercicio2() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(15.dp)
                .background(Color.Blue, shape = CircleShape)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text("Aula 3")
    }
}

@Composable
fun exercicio3() {
    Column(
        modifier = Modifier.fillMaxHeight()
    ){
        Text("Dispositivos Móveis")
    }
}

@Composable
fun exercicio4() {
    Box(modifier = Modifier.fillMaxSize()) {
        Text(
            "Centro",
            modifier = Modifier.align(Alignment.Center)
        )
        Text(
            "Canto inferior direito",
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}

@Composable
fun exercicio5() {
    Button(
        onClick = {},
        colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
    ) {
        Text("Clique")
    }
}

@Composable
fun exercicio6(titulo: String, valor: String) {
    Column {
        Text(titulo, fontWeight = FontWeight.Bold)
        Text(valor)
    }
}

@Composable
fun exercicio7(nome: String, veiculo: String, corFundo: Color) {

    Card(
        modifier = Modifier.padding(8.dp),
        colors = CardDefaults.cardColors(containerColor = corFundo)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Motorista: $nome", fontWeight = FontWeight.Bold)
            Text("Veiculo: $veiculo", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun exercicio8() {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("A")
        Text("B")
        Text("C")
    }
}

@Composable
fun exercicio9(mensagem: String) {

    Box(
        modifier = Modifier
            .background(Color(0xFFFFF9C4))
            .border(2.dp, Color(0xFFFF9800))
            .padding(16.dp)
    ) {
        Text(mensagem)
    }
}

@Composable
fun exercicio10(nome: String) {

    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Motorista"
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(nome)
    }
}

@Composable
fun exercicio11(
    produto: String,
    peso: Int,
    destino: String,
    prioritario: Boolean
) {

    val corIndicador = if (prioritario) Color.Green else Color.Gray

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(12.dp)
                .background(corIndicador)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Text(
                produto,
                fontWeight = FontWeight.Bold
            )
            Text("Peso: $peso KG")
            Text("Destino: $destino")
        }
    }
}