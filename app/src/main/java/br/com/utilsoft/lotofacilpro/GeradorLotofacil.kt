package br.com.utilsoft.lotofacilpro

// Classe responsável por todo o cálculo estatístico e geração de jogos da Lotofácil
class GeradorLotofacil {

    // =====================================================================
    // 1. FUNÇÕES AUXILIARES DE ESTATÍSTICA
    // =====================================================================

    // Verifica se um número é primo (02, 03, 05, 07, 11, 13, 17, 19, 23)
    private fun ehPrimo(n: Int): Boolean {
        if (n <= 1) return false // 0 e 1 não são primos
        var i = 2
        while (i * i <= n) {
            if (n % i == 0) return false // Encontrou divisor, não é primo
            i++
        }
        return true
    }

    // Verifica se o número está na MOLDURA (16 bordas do volante 5x5)
    // Miolo são apenas: 7, 8, 9, 12, 13, 14, 17, 18, 19
    private fun ehMoldura(n: Int): Boolean {
        return (n <= 5) || (n >= 21) || (n % 5 == 1) || (n % 5 == 0)
    }

    // Conta a maior sequência seguida dentro de um jogo ordenado
    private fun maiorSequencia(jogoOrdenado: List<Int>): Int {
        var maxSeq = 1   // Recorde de sequência no jogo
        var atualSeq = 1 // Contagem da sequência atual

        for (i in 1 until jogoOrdenado.size) {
            // Verifica se o número atual é o anterior + 1
            if (jogoOrdenado[i] == jogoOrdenado[i - 1] + 1) {
                atualSeq++
                if (atualSeq > maxSeq) maxSeq = atualSeq
            } else {
                atualSeq = 1 // Reinicia contagem se quebrou a sequência
            }
        }
        return maxSeq
    }

    // =====================================================================
    // 2. MOTOR DE GERAÇÃO COM FILTROS (MONTE CARLO FILTRADO)
    // =====================================================================
    fun gerarJogoFiltrado(
        ultimoConcurso: IntArray,
        fixas: IntArray,
        excluidas: IntArray,
        usarFiltros: Boolean
    ): IntArray {

        // Converte os arrays para Sets (conjuntos) para deixar a busca muito mais rápida
        val setUltimo = ultimoConcurso.toSet()
        val setFixas = fixas.toSet()
        val setExcluidas = excluidas.toSet()

        // Monta a urna apenas com dezenas livres (de 1 a 25)
        val urna = (1..25).filter { num ->
            num !in setFixas && num !in setExcluidas
        }.toMutableList()

        val faltamSortear = 15 - setFixas.size
        var melhorJogo = IntArray(0)
        var tentativas = 0
        val maxTentativas = 50000 // Evita travamento por excesso de filtros

        while (tentativas < maxTentativas) {
            tentativas++

            // Embaralha a urna, pega o que falta, junta com as fixas e ordena
            urna.shuffle()
            val jogo = (setFixas + urna.take(faltamSortear)).sorted()

            // Se os filtros estiverem desligados, retorna o jogo direto
            if (!usarFiltros) return jogo.toIntArray()

            // Calcula os indicadores estatísticos do jogo gerado
            val soma = jogo.sum()
            val pares = jogo.count { it % 2 == 0 }
            val primos = jogo.count { ehPrimo(it) }
            val moldura = jogo.count { ehMoldura(it) }
            val repetidas = jogo.count { it in setUltimo }
            val seqMax = maiorSequencia(jogo)

            // AVALIAÇÃO DOS 6 FILTROS HISTÓRICOS DA LOTOFÁCIL
            val okPares     = pares in 6..9
            val okSoma      = soma in 180..215
            val okPrimos    = primos in 4..6
            val okMoldura   = moldura in 9..11
            val okSequencia = seqMax <= 5
            val okRepetidas = setUltimo.isEmpty() || (repetidas in 8..10)

            // Se passou nos 6 filtros, retorna o jogo aprovado
            if (okPares && okSoma && okPrimos &&
                okMoldura && okSequencia && okRepetidas) {
                return jogo.toIntArray()
            }

            melhorJogo = jogo.toIntArray() // Guarda como reserva caso atinja o limite
        }

        return melhorJogo
    }
}
