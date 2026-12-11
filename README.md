# GameNews - Felipe Ortiz Muniz de Melo - 843689

Aplicativo Android (Kotlin + Jetpack Compose) que exibe uma lista de notícias sobre jogos, permite marcar favoritos, ver os favoritos e o detalhe de cada notícia. As notícias ficam em `app/src/main/assets/news.json`. A tela **Jogos grátis** busca as ofertas ativas na API pública da GamerPower (`GET https://www.gamerpower.com/api/giveaways`, sem chave).

## Stack

- Kotlin + Jetpack Compose (Material 3), sem layouts XML
- Navigation 3 em uma única `Activity` (`MainActivity`)
- `ViewModel` + `StateFlow` (estados `Loading`, `Error`, `Success` e lista vazia)
- Coroutines (`Dispatchers.IO`) para ler o JSON local e chamar a API (`HttpURLConnection`)
- `kotlinx.serialization` para desserializar notícias, ofertas da API e as chaves de navegação
- Coil para carregar as imagens das ofertas
- AGP 9.2, Kotlin 2.3, Gradle 9.6 (via wrapper), compileSdk / targetSdk 37, minSdk 24

## Estrutura principal

```
app/src/main/
├── assets/news.json                     # notícias em JSON (8 itens)
└── java/com/example/gamenews/
    ├── MainActivity.kt                  # única Activity, chama setContent
    ├── model/News.kt                    # data class @Serializable (author e image opcionais)
    ├── model/Giveaway.kt                # oferta da API (campos opcionais, "N/A" vira null)
    ├── data/NewsRepository.kt           # lê e desserializa o JSON em Dispatchers.IO
    ├── data/GiveawayRepository.kt       # GET na API GamerPower em Dispatchers.IO
    └── ui/
        ├── GameNewsApp.kt               # chaves de navegação + NavDisplay (Navigation 3)
        ├── UiState.kt                   # Loading / Error / Success compartilhado
        ├── NewsViewModel.kt             # estado das notícias e favoritos
        ├── GiveawayViewModel.kt         # estado dos jogos grátis
        ├── theme/Theme.kt
        ├── components/                  # lista (LazyColumn), card, imagem, favorito, estados
        └── screens/                     # NewsListScreen, FavoritesScreen, NewsDetailScreen, GiveawaysScreen
```

As imagens de capa das notícias 6, 7 e 8 (coletadas do blog da Instant Gaming) ficam em `app/src/main/res/drawable/` (`news_zombie_games.jpg`, `news_mythology_games.jpg`, `news_october_games.jpg`) — as notícias funcionam offline; só a tela de jogos grátis precisa de internet. O app não usa chaves de API nem escreve logs.

## Pré-requisitos

- Android Studio (recomendado: a versão mais recente estável) **ou** apenas o JDK 17+ + Gradle wrapper para build via linha de comando.
- JDK 17+ configurado (`JAVA_HOME`).
- Um emulador Android (API 24+) ou um dispositivo físico com depuração USB habilitada.

A internet é usada pelo Gradle para baixar as dependências e pelo app na tela de jogos grátis.

## Como testar pelo Android Studio (mais simples)

1. Abra o Android Studio → **Open** → selecione a pasta raiz do projeto (`AC322B_avaliacao_parcial`).
2. Aguarde o Gradle sincronizar (primeira vez baixa as dependências, precisa de internet).
3. Selecione um emulador na barra superior (ou conecte um celular Android com depuração USB) e clique em **Run ▶** (ou Shift+F10).
4. O app `GameNews` abre mostrando a lista de notícias.

## Como testar via linha de comando (sem abrir o Android Studio)

Na raiz do projeto:

```bash
# Windows
gradlew.bat assembleDebug

# Linux/Mac
./gradlew assembleDebug
```

O APK de debug é gerado em:

```
app/build/outputs/apk/debug/app-debug.apk
```

Para instalar num emulador/dispositivo já conectado (com `adb` no PATH):

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Para rodar os testes/checagens de compilação sem gerar o APK:

```bash
gradlew.bat compileDebugKotlin
```

## Roteiro de teste manual (fluxo esperado)

1. **Lista de notícias**: ao abrir o app, a tela inicial mostra um indicador de carregamento e depois uma `LazyColumn` com 8 notícias, cada card com categoria, título, resumo, data e imagem de capa. Se o JSON não puder ser lido, aparece uma mensagem de erro com botão **Tentar novamente**.
2. **Favoritar**: toque na estrela de qualquer card — ela alterna entre vazia/preenchida (estado em memória no `NewsViewModel`, não persiste entre reaberturas do app).
3. **Favoritos**: toque na estrela da barra superior para abrir a tela de favoritos. Sem favoritos, aparece uma mensagem de lista vazia.
4. **Abrir detalhe**: toque em qualquer card — abre o detalhe com categoria, título, autor (ou "Autor não informado"), data, imagem e o texto completo.
5. **Voltar**: use a seta da barra superior ou o voltar do sistema; o estado de favorito é mantido.
6. **Jogos grátis**: toque no controle da barra superior. Aparece o carregamento e depois um card por oferta com imagem, tipo, valor original, plataformas, descrição, instruções, datas, quantidade de resgates, status e botões para resgatar ou abrir no GamerPower. Sem internet aparece a mensagem de erro com **Tentar novamente**.
7. **Testes**: `gradlew.bat test` valida a desserialização do `news.json` e da resposta da API.
