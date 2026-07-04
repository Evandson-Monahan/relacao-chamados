# 🛠️ Gerenciador de Chamados por Setores (O "Sistema Bananada" 🍌)

> "Mente vazia, oficina... de besteirinhas."

Em casa de bobeira, não tinha nada pra fazer, as matérias da faculdade acabaram... Resolvi fazer uma besteirinha para me poupar (e ganhar) alguns minutos do dia no trabalho.

---

## 📋 O Problema
No setor de infraestrutura da empresa onde trabalho, diariamente fazemos o download da relação de chamados do **Movidesk** contendo as necessidades das unidades de saúde as quais atendemos. 

O arquivo baixado vem em formato `.xlsx`. O processo manual consistia em abrir o Excel e separar cada uma das unidades de saúde pelo o que chamamos de **"setores"** (divididos em 3 regiões). Essa separação manual levava alguns minutos preciosos todos os dias.

## 🚀 A Solução
Para otimizar esse tempo, criei este sisteminha web para automatizar o processo. 

* **Upload Inteligente:** Você escolhe o arquivo `.xlsx` direto do computador e o sistema faz o processamento.
* **Divisão Automática:** Separa e agrupa os chamados instantaneamente pelos 3 setores com base no banco de dados.
* **Pronto para Impressão:** Gera um layout limpo e formatado para os técnicos que vão para a rua.
* **Controle Remoto (Live Delete):** Quando um chamado pode ser resolvido por mim de forma remota, consigo excluí-lo da lista na hora pelo botão `[X]` lateral, que atualiza os contadores dinamicamente. *Óia, que legal!*

---

## 🛠️ Tecnologias Utilizadas

### Back-end
* **Java** com **Spring Boot** (Spring Data JPA e Spring Web) para uma API robusta.
* **Apache POI** para a engenharia de leitura e manipulação das planilhas Excel.

### Front-end
* **HTML5** & **CSS3**
* **Bootstrap 5** (para uma interface fluida em tela cheia)
* **Thymeleaf** como motor de renderização de templates.
* **JavaScript** nativo para manipulação dinâmica da árvore DOM (exclusão de linhas em tempo real).

### Banco de Dados
* **MySQL** para o mapeamento e relacionamento das unidades de saúde e seus respectivos setores.

---

Foi um projetinho muito legal para passar o tempo e resolver uma dor real do dia a dia de trabalho.

> "Pequenas besteiras, grandes negócios." 😁
