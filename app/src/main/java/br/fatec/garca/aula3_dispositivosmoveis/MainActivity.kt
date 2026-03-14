package br.fatec.garca.aula3_dispositivosmoveis

import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import br.fatec.garca.aula3_dispositivosmoveis.ui.theme.Aula3_DispositivosMoveisTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Aula3_DispositivosMoveisTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LazyColumn(modifier = Modifier.padding(innerPadding)) {
                        item{exercicio1()}
                        item{exercicio2()}
                        item{exercicio3()}
                        item{exercicio4()}
                        item{exercicio5()}
                        item{exercicio6("Peso", "100 KG")}
                        item{exercicio7("Ricardo Santos","Scania R450",Color.LightGray)}
                        item{exercicio8()}
                        item{exercicio9("Alerta!")}
                        item{exercicio10("Ricardo")}
                        item{exercicio11("Soja", 1200, "Marília", true)}
                    }
                }
            }
        }
    }
}







