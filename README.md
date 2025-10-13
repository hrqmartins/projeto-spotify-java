# Spotify Artist Search

![Java](https://img.shields.io/badge/Java-21-blue?logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-4.0.0-red?logo=apachemaven&logoColor=white)
![Spotify](https://img.shields.io/badge/Spotify_API-green?logo=spotify&logoColor=white)
![Status](https://img.shields.io/badge/status-concluído-brightgreen)

Um projeto desenvolvido em Java que demonstra a integração com a **API Web do Spotify**. A aplicação permite que o usuário busque por um artista e, em troca, exibe suas informações de popularidade, imagem de perfil e uma lista de seus álbuns mais recentes.

Este projeto foi criado não apenas como uma solução para o Checkpoint de Java da FIAP, mas também como uma peça de portfólio para demonstrar habilidades em consumo de APIs, gerenciamento de dependências com Maven e arquitetura de software em camadas.

---

## ✨ Funcionalidades Principais

* **Autenticação Segura**: Conexão com a API do Spotify utilizando o fluxo de autenticação *Client Credentials*.
* **Busca de Artistas**: Pesquisa dinâmica de artistas pelo nome.
* **Visualização de Dados**: Exibição de informações relevantes como:
    * Nome do Artista
    * Nível de Popularidade no Spotify
    * URL da Imagem de Perfil
* **Listagem de Álbuns**: Apresentação dos 10 álbuns mais recentes do artista, incluindo ano de lançamento e tipo (álbum, single, etc.).
* **Interface Interativa**: Utilização de `JOptionPane` (Java Swing) para uma interação simples e direta com o usuário.

## 📸 Demonstração

A aplicação funciona em um loop interativo:

1.  O usuário insere o nome de um artista.
2.  Os dados são buscados e exibidos no console.
3.  O programa pergunta se o usuário deseja realizar uma nova busca.

## 🛠️ Tecnologias e Ferramentas

* **Linguagem**: Java 21
* **Gerenciador de Dependências**: Apache Maven
* **Bibliotecas Principais**:
    * [spotify-web-api-java](https://github.com/spotify-web-api-java/spotify-web-api-java): Um wrapper Java de alta qualidade para a API Web do Spotify.
    * **Java Swing**: Para a interface gráfica com o usuário via `JOptionPane`.
    * **SLF4J**: Para logging de eventos da aplicação.

## 🚀 Como Executar o Projeto

Siga os passos abaixo para configurar e rodar o projeto em sua máquina local.

### **Pré-requisitos**

* **Java Development Kit (JDK) 21** ou superior.
* **Apache Maven** instalado e configurado no PATH do sistema.
* Uma conta no **Spotify for Developers** para obter as credenciais da API.

### **Passos para Configuração**

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/hrqmartins/projeto-spotify-java.git
    cd projeto-spotify-java
    ```

2.  **Crie um App no Spotify Developer Dashboard:**
    * Acesse o [Dashboard do Spotify para Desenvolvedores](https://developer.spotify.com/dashboard).
    * Clique em "Create App", preencha as informações e crie seu aplicativo.
    * Anote o seu **Client ID** e **Client Secret**.

3.  **Insira suas credenciais:**
    * Abra o arquivo `src/main/java/br/com/fiap/auth/SpotifyAuth.java`.
    * Substitua os valores das variáveis `clientId` e `clientSecret` pelas suas credenciais:
        ```java
        private static final String clientId = "SEU_CLIENT_ID_AQUI";
        private static final String clientSecret = "SEU_CLIENT_SECRET_AQUI";
        ```

4.  **Compile o projeto com Maven:**
    ```bash
    mvn clean install
    ```

5.  **Execute a aplicação:**
    * Você pode executar a classe `TesteSpotify.java` diretamente da sua IDE (IntelliJ, Eclipse, etc.).
    * Ou, execute via Maven no terminal:
        ```bash
        mvn exec:java -Dexec.mainClass="br.com.fiap.main.TesteSpotify"
        ```

## 🏗️ Estrutura do Projeto

O projeto segue uma arquitetura em camadas para separar responsabilidades, tornando o código mais limpo, organizado e fácil de manter.

```
.
└── src
    └── main
        └── java
            └── br
                └── com
                    └── fiap
                        ├── api         # (Model) - Classes de modelo que representam os dados (ex: Artista).
                        ├── auth        # (Configuration) - Classe responsável pela autenticação na API.
                        ├── main        # (Controller/View) - Ponto de entrada da aplicação e interação com o usuário.
                        └── services    # (Service) - Camada de serviço que contém a lógica de negócio e a comunicação com a API.
```

A separação de pacotes garante que:
* `SpotifyAuth` cuida exclusivamente da autenticação.
* `SpotifyService` é o único que interage com a API para buscar dados.
* `Artista` é um POJO (Plain Old Java Object) que apenas armazena os dados.
* `TesteSpotify` gerencia o fluxo da aplicação e a interação com o usuário.

---

_Este projeto foi desenvolvido com dedicação como parte do aprendizado contínuo em Análise e Desenvolvimento de Sistemas._
