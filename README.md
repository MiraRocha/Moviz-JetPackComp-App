# MovizApp - Guia de Estudo de Desenvolvimento Android Moderno

Este projeto é uma aplicação Android nativa que consome a API do **The Movie Database (TMDb)** para listar filmes populares. Serve como um excelente caso de estudo para as tecnologias mais recentes do ecossistema Android.

## 🚀 Tecnologias e Bibliotecas Utilizadas

*   **Linguagem:** Kotlin
*   **Interface (UI):** Jetpack Compose (Moderno e Declarativo)
*   **Carregamento de Imagens:** Coil 3 (Versão mais recente, com suporte para rede separado)
*   **Rede (Networking):** Retrofit 2 & GSON (Para consumir APIs JSON)
*   **Base de Dados Local:** Room (Abstração do SQLite)
*   **Arquitetura:** MVVM (Model-View-ViewModel) + Repository Pattern
*   **Processamento de Anotações:** KSP (Kotlin Symbol Processing - sucessor do Kapt)
*   **Build System:** Gradle (Kotlin DSL) com Version Catalogs (`libs.versions.toml`)

---

## 🏗️ Estrutura e Arquitetura

O projeto segue os princípios de **Clean Architecture** e **Single Source of Truth (SSOT)**:

1.  **Retrofit:** Faz o pedido à API web e converte o JSON em objetos Kotlin (`Movie`).
2.  **Room:** Armazena os dados localmente para que a aplicação possa funcionar offline ou cachear dados.
3.  **Repository:** A "fonte de verdade". Decide se os dados vêm da rede ou da base de dados local.
4.  **ViewModel:** Gere o estado da UI e comunica com o Repository.
5.  **Compose (UI):** Reage às mudanças de estado no ViewModel e desenha o ecrã.

---

## 📝 Tópicos Importantes

### 1. Migração para AGP 9.0+ e Built-in Kotlin
Este projeto utiliza o **Android Gradle Plugin 9.0+**, que introduz o suporte nativo ao Kotlin.
*   **Nota:** Já não é necessário o plugin `kotlin-android`.
*   **KSP:** Foi utilizado o KSP em vez do `kapt` por ser mais rápido e compatível com as versões mais recentes do Kotlin.
*   **Configuração:** No ficheiro `gradle.properties`, foi necessário definir `android.disallowKotlinSourceSets=false` para resolver conflitos entre o KSP e o suporte nativo de Kotlin do AGP.

### 2. Networking com Retrofit
O objeto `RetrofitInstance` é um Singleton que garante que apenas uma instância do cliente de rede existe na aplicação:
```kotlin
object RetrofitInstance {
    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
```

### 3. Coil 3 para Imagens
Ao contrário do Coil 2, o **Coil 3** exige uma dependência específica para suporte de rede:
```kotlin
implementation("io.coil-kt.coil3:coil-network-okhttp:3.4.0")
```
Se esta dependência faltar, as imagens de URLs externas (como as do TMDb) não serão carregadas.

### 4. Room Database e Entidades
Para que o Room funcione, a classe de dados (`Movie`) deve ser anotada com `@Entity`. O identificador principal deve ser marcado com `@PrimaryKey`.
```kotlin
@Entity(tableName = "movies_table")
data class Movie(
    @PrimaryKey val id: Int,
    val title: String,
    // ...
)
```

---

## 🛠️ Como Configurar o Projeto

1.  **Chave da API:** Obtenha uma chave API gratuita em [themoviedb.org](https://www.themoviedb.org/).
2.  **Configuração:** Insira a sua chave nos pedidos do `ApiService` ou `ViewModel`.
3.  **Permissões:** O projeto já inclui a permissão de `INTERNET` no `AndroidManifest.xml`.
4.  **Imagens:** As URLs das imagens do TMDb seguem o padrão: `https://image.tmdb.org/t/p/w500/{poster_path}`.


<img width="506" height="927" alt="Captura de ecrã 2026-04-17 095227" src="https://github.com/user-attachments/assets/ed9346cb-aea5-4409-a286-dcb8a11fb8ee" />
<img width="500" height="935" alt="Captura de ecrã 2026-04-17 095242" src="https://github.com/user-attachments/assets/7051d236-c22c-4dd0-9505-892d65f381ce" />
