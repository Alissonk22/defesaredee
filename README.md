# Portal de Conscientização em Segurança - Defesa Digital (Android)

Este projeto é um aplicativo nativo para Android que serve como um portal de treinamento e conscientização em Segurança da Informação. O aplicativo foi totalmente adaptado para o contexto de uma **operadora de Internet**, com conteúdo focado em políticas, conformidade e nos riscos específicos do setor.

O objetivo é fornecer aos colaboradores um guia de referência prático e uma ferramenta de aprendizado interativa para reforçar as políticas de segurança da empresa.

## ✨ Funcionalidades

  * **Navegação Intuitiva:** Menu lateral (`Navigation Drawer`) com tópicos organizados em categorias.
  * **Conteúdo Dinâmico:** Todos os textos de treinamento e perguntas do quiz são carregados de arquivos `JSON` locais, permitindo fácil atualização sem alterar o código.
  * **Conteúdo Especializado:** Os tópicos foram escritos com foco nos desafios de uma operadora de Internet, cobrindo:
      * Leis como LGPD e Marco Civil da Internet.
      * A Tríade da Segurança da Informação (CID).
      * Normas como a família ISO 27000.
      * Políticas de Uso Aceitável (PUA), Senhas, MFA, VPN, BYOD.
      * Ameaças como Phishing Direcionado (Spear Phishing), Ransomware e Engenharia Social.
      * Procedimentos de reporte de incidentes.
  * **Quiz Interativo:** Um quiz com pontuação e feedback detalhado para cada resposta, ajudando a reforçar o aprendizado.
  * **Interface Moderna:** Construído com Material Design 3, tema de cores personalizado, modo noturno e ícones vetoriais.
  * **Tela de Abertura Profissional:** Uma `Splash Screen` que usa a API recomendada pelo Google, exibida enquanto o aplicativo carrega.

## 🛠️ Tecnologias Utilizadas

  * **Linguagem:** **Kotlin** (100% do código)
  * **Arquitetura:** Single-Activity com **Navigation Component** e **Fragments**.
  * **Interface Gráfica (UI):**
      * Android Views com **XML**.
      * **Material Design 3 Components**.
      * **View Binding** para acesso seguro às views.
  * **Bibliotecas Principais:**
      * `AndroidX AppCompat` e `Fragment-KTX`.
      * `Navigation Component` para gerenciar o fluxo de telas.
      * `Glide` para carregamento e cache de imagens.
      * `Gson` para parsing de dados JSON.
      * `Core Splashscreen` para a tela de abertura.

## 🚀 Como Executar o Projeto

1.  Clone este repositório:
    ```bash
    git clone https://github.com/tccaetano1/Defesa-Digital
    ```
2.  Abra o projeto no **Android Studio** (versão Iguana | 2023.2.1 ou mais recente).
3.  Aguarde o Gradle sincronizar todas as dependências do projeto.
4.  Conecte um dispositivo físico ou inicie um Emulador Android (API 24 ou superior).
5.  Clique no botão "Run 'app'" (o ícone de play verde ▶️).

## 📂 Estrutura de Arquivos

A estrutura do projeto segue o padrão recomendado para desenvolvimento Android:

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/example/defsadigital/
│   │   │   ├── ContentRepository.kt    # Carrega e gerencia os dados do JSON
│   │   │   ├── MainActivity.kt         # Atividade principal que hospeda a navegação
│   │   │   └── ui/
│   │   │       ├── home/
│   │   │       │   └── ContentFragment.kt  # Fragmento que exibe o conteúdo
│   │   │       └── quiz/
│   │   │           └── QuizFragment.kt     # Fragmento que executa o quiz
│   │   ├── res/
│   │   │   ├── drawable/               # Ícones vetoriais e imagens
│   │   │   ├── layout/                 # Arquivos de layout XML
│   │   │   ├── menu/                   # XML do menu de navegação
│   │   │   ├── navigation/             # Gráfico de navegação (mobile_navigation.xml)
│   │   │   └── values/                 # Cores, strings, temas
│   │   └── assets/
│   │       ├── conteudo.json           # Banco de dados de conteúdo
│   │       └── quiz.json               # Banco de dados do quiz
└── build.gradle.kts                    # Arquivos de build do Gradle
```

## 👨‍💻 Autores

**[Thiago Cardoso Caetano, Alisson Siqueira Silva]**

## 📝 Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE.md` para mais detalhes.

-----
