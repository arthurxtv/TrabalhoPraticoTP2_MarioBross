# 🍄 Super Mario Bros - TP2 (Scrolling Game)

## 📖 Sobre o Projeto

Este projeto foi desenvolvido como Trabalho Prático 2 (TP2) da disciplina **Linguagens e Técnicas de Programação II** do **CEFET-MG - Unidade Contagem**.

O objetivo foi criar um jogo digital 2D inspirado no clássico **Super Mario Bros**, utilizando a biblioteca **LibGDX** e aplicando conceitos de **Programação Orientada a Objetos (POO)**.

O jogo conta com sistema de movimentação, colisões, inimigos, múltiplas fases, power-ups, efeitos sonoros, transições entre mapas e telas de menu, vitória e game over.

---

## 👨‍💻 Integrantes

* Luiz Gustavo Guedes Barbosa
* Arthur Taveira de Morais
* Pedro Jorge

---

## 🎯 Objetivos

### Objetivo Geral

Desenvolver um jogo 2D com rolagem de cenário (scrolling) utilizando LibGDX e aplicando conceitos de Programação Orientada a Objetos.

### Objetivos Específicos

* Implementar um jogo funcional.
* Aplicar conceitos de POO.
* Desenvolver animações e sistemas de colisão.
* Estruturar o código de forma modular.
* Utilizar Git e GitHub no desenvolvimento.
* Produzir documentação técnica do projeto.

---

## 🚀 Funcionalidades

### Implementadas

✅ Tela inicial com opções de iniciar e sair.

✅ Controle do personagem principal (Mario).

✅ Sistema de rolagem horizontal do cenário.

✅ Sistema de colisão com cenário e inimigos.

✅ Sistema de vidas.

✅ Sistema de pontuação.

✅ Power-ups:

* Pulo mais alto
* Maior velocidade
* Mario maior

✅ Inimigos do tipo Goomba.

✅ Duas fases jogáveis.

✅ Transição entre fases através de canos.

✅ Tela de vitória.

✅ Tela de Game Over.

✅ Música e efeitos sonoros.

---

## 🎮 Controles

| Tecla | Ação                     |
| ----- | ------------------------ |
| ←     | Mover para esquerda      |
| →     | Mover para direita       |
| ↑     | Pular                    |
| ↓     | Entrar em canos          |
| ENTER | Reiniciar após Game Over |

---

## 🏗️ Arquitetura do Projeto

O projeto foi estruturado utilizando os princípios da Programação Orientada a Objetos.

### Principais Classes

| Classe             | Responsabilidade                   |
| ------------------ | ---------------------------------- |
| ObjetosDoJogo      | Controla o ciclo principal do jogo |
| Personagem         | Gerencia o Mario                   |
| Inimigo            | Classe base dos inimigos           |
| Goomba             | Implementação do inimigo Goomba    |
| GerenciadorColisao | Controle de colisões               |
| GerenciadorMapas   | Gerenciamento das fases            |
| GerenciadorMusica  | Controle de músicas e sons         |
| Hud                | Interface do jogador               |
| Menu               | Tela inicial                       |
| GameOver           | Tela de derrota                    |
| TelaVitoria        | Tela de vitória                    |
| TransicaoCano      | Transição entre fases              |

---

## 🛠️ Tecnologias Utilizadas

* Java
* LibGDX
* Tiled Map Editor
* Git
* GitHub

---

## 📂 Estrutura do Projeto

```text
src/
│
├── Personagem
├── Inimigo
├── Goomba
├── GerenciadorColisao
├── GerenciadorMapas
├── GerenciadorMusica
├── Hud
├── Menu
├── GameOver
├── TelaVitoria
├── TransicaoCano
└── ObjetosDoJogo
```

---

## 🧠 Conceitos Aplicados

* Programação Orientada a Objetos
* Herança
* Encapsulamento
* Polimorfismo
* Modularização
* Coleções (ArrayList)
* Gerenciamento de Recursos
* Renderização 2D
* Detecção de Colisões
* Manipulação de Eventos

---

## 🗺️ Sistema de Mapas

O jogo utiliza mapas desenvolvidos no **Tiled**, contendo propriedades específicas para cada bloco:

### Propriedades

| Propriedade | Função                    |
| ----------- | ------------------------- |
| blocked     | Impede passagem           |
| bonus       | Concede power-up          |
| cano        | Permite transição de fase |

---

## 👾 Inimigos

### Goomba

O Goomba possui:

* Movimento automático.
* Área limitada de patrulha.
* Inversão automática de direção ao colidir.
* Pode ser eliminado ao ser pisado.

---

## 🏆 Sistema de Pontuação

O jogador recebe:

| Evento             | Pontos |
| ------------------ | ------ |
| Derrotar um Goomba | +100   |

Além disso, a HUD exibe:

* Pontuação
* Tempo
* Vidas
* Mundo atual
* Bônus ativos

---

## 📈 Requisitos Atendidos

### Requisitos Funcionais

* [x] RF01 - Inicialização do jogo
* [x] RF02 - Implementação do jogador
* [x] RF03 - Sistema de scrolling
* [x] RF04 - Interação com objetos
* [x] RF05 - Sistema de colisão
* [x] RF06 - Sistema de pontuação
* [x] RF07 - Múltiplas fases
* [x] RF08 - Uso de Collections
* [x] RF09 - Uso de Sprites
* [x] RF10 - Arquitetura Orientada a Objetos
* [x] RF11 - Utilização do GitHub

### Requisitos Não Funcionais

* [x] RNF01 - Desempenho
* [x] RNF02 - Usabilidade
* [x] RNF03 - Organização do código
* [x] RNF04 - Portabilidade
* [x] RNF05 - Qualidade visual e sonora

---

## 📸 Capturas de Tela

Adicione aqui as imagens do projeto:

* Menu Inicial
* Início da Fase 1
* Power-up Ativado
* Entrada da Segunda Fase
* Segunda Fase
* Retorno à Primeira Fase
* Tela de Vitória
* Tela de Game Over

---

## ▶️ Como Executar

### Pré-requisitos

* Java 25 ou superior
* IDE Java (IntelliJ IDEA, Eclipse ou VS Code)
* LibGDX configurado

### Execução

1. Clone o repositório:

```bash
git clone https://github.com/luiz9087/TrabalhoPraticoTP2_MarioBross.git
```

2. Abra o projeto na IDE.

3. Configure as dependências do LibGDX.

4. Execute a classe principal do jogo.

---

## 🔗 Repositório

GitHub:

https://github.com/luiz9087/TrabalhoPraticoTP2_MarioBross

---

## 📚 Referências

* Terminal Root — Instalação e Introdução ao LibGDX
* Brent Aureli Codes — Super Mario Bros com LibGDX
* Dermetfan — Tiled Maps e Sistema de Colisão
* Tiled Map Editor

---

## 📄 Licença

Projeto desenvolvido exclusivamente para fins acadêmicos no CEFET-MG.
