package br.com.treinamento.navegacao.Projeto3.rotas

import kotlinx.serialization.Serializable

@Serializable
object FormularioUsuario //rotas sem parametros
@Serializable
data class DadosUsuario(
    val nome: String,
    val idade: Int,
    val cidade: String
)

