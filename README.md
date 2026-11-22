# 🍀 Lotofácil Pro (Android / Kotlin)

Aplicativo Android nativo desenvolvido 100% em **Kotlin** para geração otimizada de apostas da **Lotofácil**, utilizando simulação de Monte Carlo combinada com filtros estatísticos baseados nos padrões históricos mais frequentes da modalidade.

---

## 📋 Sobre o Projeto

O **Lotofácil Pro** nasceu com o objetivo de auxiliar apostadores a gerar combinações equilibradas de 15 dezenas (entre 01 e 25), evitando jogos estatisticamente improváveis (como sequências muito longas, excesso de números pares/ímpares ou somas fora da curva normal).

Originalmente prototipado com motor matemático em C++ (via Android NDK/JNI), o projeto foi totalmente refatorado para uma arquitetura limpa e nativa em **Kotlin**, mantendo alta performance de processamento e facilidade de manutenção.

---

## ✨ Funcionalidades

* **Gerador Inteligente (Monte Carlo Filtrado):** Realiza até 50.000 simulações instantâneas por clique até encontrar uma combinação que atenda simultaneamente a todos os critérios estatísticos configurados.
* **Análise do Último Concurso:** Permite informar as 15 dezenas do concurso anterior para controlar a taxa de repetição de números.
* **Chave de Ativação de Filtros:** Possibilidade de alternar entre geração 100% aleatória ou geração otimizada com os 6 filtros estatísticos ativos.
* **Suporte Preparado para Fixas e Excluídas:** Estrutura interna já pronta para receber dezenas obrigatórias (fixas) e bloqueadas (excluídas).
* **Resumo Estatístico em Tempo Real:** Exibe automaticamente após cada geração:
    * Soma total das 15 dezenas
    * Quantidade de números Pares e Ímpares
    * Quantidade de dezenas repetidas em relação ao último concurso
* **Interface Moderna (Material Design):** Layout responsivo em cartões (`MaterialCardView`) com visualização clara em formato de volante (3 linhas × 5 colunas).

---

## 🧮 Os 6 Filtros Estatísticos Aplicados

Quando a opção de filtros está ativada, o motor (`GeradorLotofacil.kt`) valida cada combinação gerada contra os seguintes parâmetros históricos:

| Filtro | Regra Aplicada | Objetivo Estatístico |
| :--- | :--- | :--- |
| **1. Paridade** | Entre **6 e 9** dezenas pares | Evitar jogos totalmente pares ou totalmente ímpares. |
| **2. Soma das Dezenas** | Entre **180 e 215** | Manter o jogo dentro da zona central da curva de Gauss da Lotofácil. |
| **3. Números Primos** | Entre **4 e 6** dezenas primos | Equilibrar a presença de primos (`02, 03, 05, 07, 11, 13, 17, 19, 23`). |
| **4. Moldura vs. Miolo** | Entre **9 e 11** dezenas na moldura | Balancear as 16 dezenas das bordas do volante contra as 9 centrais. |
| **5. Sequência Máxima** | Máximo de **5** números seguidos | Evitar combinações improváveis como `01 02 03 04 05 06 07`. |
| **6. Repetidas do Anterior** | Entre **8 e 10** dezenas repetidas | Seguir a tendência histórica de repetição entre concursos consecutivos *(ativo quando o último concurso é informado)*. |

---

## 🏗️ Arquitetura e Estrutura do Projeto

O projeto segue a separação de responsabilidades entre interface visual e regras de negócio:

```text
app/src/main/
├── java/br/com/utilsoft/lotofacilpro/
│   ├── MainActivity.kt         # Controlador da interface, leitura de inputs e formatação do volante
│   └── GeradorLotofacil.kt     # Motor matemático, validações estatísticas e simulação Monte Carlo
├── res/
│   └── layout/
│       └── activity_main.xml   # Layout XML construído com Material Components e ScrollView
└── AndroidManifest.xml         # Configurações principais e declaração da Activity
```

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Kotlin
* **SDK Android:** Compile SDK 36+ / Min SDK 24+
* **Interface:** XML Layouts + Google Material Components (`MaterialCardView`, `MaterialButton`, `SwitchMaterial`)
* **View Binding:** Habilitado (`viewBinding = true`) para acesso seguro e tipado aos componentes de tela
* **IDE:** Android Studio

---

## 🚀 Como Executar o Projeto

1. Clone este repositório:
   ```bash
   git clone https://github.com/fabionetst/lotofacilpro
   ```
2. Abra o **Android Studio** e selecione **File > Open**, apontando para a pasta clonada.
3. Aguarde a sincronização automática do **Gradle**.
4. Conecte um dispositivo Android físico (com Depuração USB ativa) ou inicie um **Emulador (AVD)**.
5. Clique no botão **Run (`▶`)** na barra superior.

---

## 🗺️ Próximos Passos (Roadmap)

* [ ] Adicionar campos visuais na tela para seleção de dezenas **Fixas** e **Excluídas**.
* [ ] Permitir a geração de múltiplos jogos simultâneos (ex: 5, 10 ou 20 apostas) com exibição em lista (`RecyclerView`).
* [ ] Adicionar botão para **Copiar** ou **Compartilhar** os jogos gerados via WhatsApp.
* [ ] Implementar conferidor automático de acertos (11, 12, 13, 14 e 15 pontos).
* [ ] Buscar automaticamente o resultado do último concurso via API.

---

## ⚠️ Aviso Legal

Este aplicativo é uma ferramenta de apoio estatístico e recreativo. Loterias são jogos de azar baseados em sorteios aleatórios; o uso de filtros estatísticos não garante premiações. Jogue com responsabilidade.
