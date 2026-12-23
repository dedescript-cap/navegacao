 package br.com.treinamento.navegacao

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import br.com.treinamento.navegacao.Projeto3.Projeto3
import br.com.treinamento.navegacao.projeto1.Projeto1
import br.com.treinamento.navegacao.projeto2.Projeto2
import br.com.treinamento.navegacao.projeto4.Projeto4
import br.com.treinamento.navegacao.projeto5.Projeto5
import br.com.treinamento.navegacao.projeto6.Projeto6
import br.com.treinamento.navegacao.ui.theme.NavegacaoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            Projeto1()
//            Projeto2()
//            Projeto3()
//            Projeto4()
//            Projeto5()
            Projeto6()
//            NavegacaoTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NavegacaoTheme {
        Greeting("Android")
    }
}