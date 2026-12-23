package br.com.treinamento.navegacao.projeto1.telas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import br.com.treinamento.navegacao.projeto1.navegacao.Rotas

@Composable
fun TelaInicio(navController: NavController){

    val existeHistorico = navController.previousBackStackEntry != null

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text(
            text = "Tela Inicial",
            fontSize = 26.sp
        )

        Button(onClick = {
            navController.navigate("tela_perfil")
        }) { Text("Perfil") }
        Button(onClick = {
            navController.navigate("tela_configuracao")
        }) { Text("Configuração") }

        Button(onClick = {
                navController.popBackStack()
            },
                enabled = existeHistorico
            ) { Text("Voltar") }

        Button(onClick = {
            navController.navigate("tela_inicial"){
                popUpTo(Rotas.INICIO){ inclusive = true}
            }
        }) { Text("Apagar histórico de navegação") }

    }

}
