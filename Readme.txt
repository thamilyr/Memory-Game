<h1 align="center">🧠 Jogo da Memória — Console</h1>

<p align="center">
  <strong>Jogo da memória interativo via terminal com persistência em disco e suporte a múltiplos jogos pausados.</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17+-red?logo=java&style=for-the-badge"/>
  <img src="https://img.shields.io/badge/Maven-Build-blue?logo=apachemaven&style=for-the-badge"/>
  <img src="https://img.shields.io/badge/Persistence-Serializable-green?style=for-the-badge"/>
  <img src="https://img.shields.io/badge/Console-Application-black?style=for-the-badge"/>
</p>

---

## 📌 Sobre o projeto

Este projeto implementa um jogo da memória totalmente jogável via console, com foco em:

* Persistência de dados em disco
* Gerenciamento de múltiplas partidas
* Continuidade de jogos pausados
* Organização orientada a objetos

Desenvolvido como parte de um desafio prático, aplicando conceitos de Java e boas práticas de programação.

---

## 🚀 Funcionalidades

* Criar coleções personalizadas de cartas
* Iniciar novas partidas
* Continuar jogos pausados
* Persistir o estado do jogo entre execuções
* Contabilizar jogadas (tentativas)
* Calcular percentual de acerto
* Remover cartas pareadas do tabuleiro
* Suporte a múltiplos jogos armazenados
* Reembaralhamento opcional ao retomar o jogo

---

## 🖥 Menu principal

```text
=============================
       CARDÁPIO PRINCIPAL
=============================
1 - Criar coleção de cartas
2 - Iniciar jogo
3 - Continuar jogo pausado
4 - Sair
=============================
```

---

## 🛠 Tecnologias utilizadas

* Java 17+
* Maven
* Programação Orientada a Objetos
* Serialização (persistência em disco)

---

## ▶️ Como executar o projeto

### 1. Clone o repositório

```bash id="clone1"
git clone https://github.com/thamilyr/seu-repo.git
```

### 2. Acesse o diretório

```bash id="cd1"
cd seu-repo
```

### 3. Compile o projeto

```bash id="build1"
mvn clean install
```

### 4. Execute a aplicação

```bash id="run1"
mvn exec:java
```

---

## 📁 Estrutura do projeto (exemplo)

```text
src/
 ├── main/
 │   ├── java/
 │   │   ├── model/
 │   │   ├── service/
 │   │   ├── repository/
 │   │   └── Main.java
```

---

## 📊 O que aprendi

* Manipulação de arquivos e persistência em Java
* Organização de código em camadas
* Aplicação de orientação a objetos
* Estruturação de aplicações em console
* Controle de fluxo e estado de aplicações

---

## 👩‍💻 Autora

**Thamily Gimenes Rissi**

---

## ⭐ Possíveis melhorias futuras

* Interface gráfica (JavaFX ou Web)
* API REST com Spring Boot
* Salvamento em banco de dados
* Testes automatizados
