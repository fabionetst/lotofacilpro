package br.com.utilsoft.lotofacilpro

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import br.com.utilsoft.lotofacilpro.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // Instancia o nosso motor matemático escrito em Kotlin
    private val gerador = GeradorLotofacil()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Conecta o código Kotlin ao desenho visual (activity_main.xml)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 2. Atualiza o texto de status no topo da tela
        binding.txtStatusCpp.text = "Motor Kotlin Lotofacil Ativo!"

        // 3. Fica "escutando" o toque no botão GERAR JOGO OTIMIZADO
        binding.btnGerar.setOnClickListener {
            executarGerador()
        }
    }

    // Função responsável por ler os dados da tela, enviar para o motor e mostrar a resposta
    private fun executarGerador() {
        val textoUltimo = binding.edtUltimoConcurso.text.toString()

        // Transforma o texto digitado em uma lista numérica válida (1 a 25, sem repetidos)
        val ultimoConcurso: IntArray = textoUltimo
            .trim()
            .split("\\s+".toRegex())
            .mapNotNull { it.toIntOrNull() }
            .filter { it in 1..25 }
            .distinct()
            .toIntArray()

        // Listas vazias para fixas e excluídas (prontas para expansão futura)
        val fixas = intArrayOf()
        val excluidas = intArrayOf()

        // Lê se a chave (Switch) de filtros na tela está marcada
        val usarFiltros = binding.switchFiltros.isChecked

        // Chama diretamente a função da nossa classe GeradorLotofacil
        val dezenas = gerador.gerarJogoFiltrado(
            ultimoConcurso = ultimoConcurso,
            fixas = fixas,
            excluidas = excluidas,
            usarFiltros = usarFiltros
        )

        // Formata os 15 números em 3 linhas de 5 colunas com 2 dígitos (ex: "05")
        val linhasFormatadas = dezenas.toList()
            .chunked(5)
            .joinToString("\n") { linha ->
                linha.joinToString("   ") { num ->
                    String.format("%02d", num)
                }
            }

        // Exibe o resultado na tela
        binding.txtDezenasGeradas.text = linhasFormatadas

        // Atualiza a linha de estatísticas no rodapé do cartão
        exibirResumo(dezenas, ultimoConcurso)
    }

    // Função auxiliar que faz a conferência matemática do jogo gerado
    private fun exibirResumo(dezenas: IntArray, ultimo: IntArray) {
        val soma = dezenas.sum()
        val pares = dezenas.count { it % 2 == 0 }
        val impares = 15 - pares
        val repetidas = dezenas.count { it in ultimo }

        binding.txtResumoEstatistico.text =
            "Soma: $soma | Pares: $pares | Ímpares: $impares | Repetidas: $repetidas"
    }
}
