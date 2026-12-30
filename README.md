# Sistema de Controle de Estacionamento (Java CLI)

Aplicação de console desenvolvida em **Java puro** para simular o fluxo de atendimento, cálculo tarifário e fechamento de caixa de um estacionamento rotativo.

Este projeto foi construído de forma prática ("na mão", sem frameworks) para consolidar fundamentos de programação imperativa, controle de fluxo, validação de entradas e boas práticas de código limpo.

---

## Regras de Negócio Implementadas

### 1. Tarifas por Categoria de Veículo
* **1 - Moto:** R\$ 3,00 / hora
* **2 - Carro:** R\$ 5,00 / hora
* **3 - Caminhonete:** R\$ 8,00 / hora
* **0 - Encerrar expediente:** Finaliza os atendimentos e gera o relatório consolidado.

### 2. Cálculo de Permanência e Descontos
* **Intervalo válido:** O tempo de permanência deve estar entre **1 e 1.440 minutos** (24 horas). Entradas fora desse limite são rejeitadas até que um valor válido seja informado.
* **Arredondamento de hora:** A cobrança é feita por hora cheia, arredondando frações para cima (`Math.ceil`). Exemplo: 61 minutos equivalem a 2 horas cobradas.
* **Descontos progressivos:**
    * Acima de **6 horas** cobradas: **10%** de desconto sobre o valor bruto.
    * Acima de **12 horas** cobradas: **20%** de desconto sobre o valor bruto.

---

## Conceitos Técnicos Aplicados
* **Eliminação de números mágicos:** Uso de constantes imutáveis (`final`) em `UPPER_SNAKE_CASE` para tarifas, limites de tempo e faixas de desconto.
* **Estruturas de repetição e decisão:** Controle de fluxo principal com `do-while`, validação defensiva de entradas com `while`, seleção de categorias com `switch-case` e regras condicionais encadeadas.
* **Precisão matemática e formatação:** *Casting* explícito para evitar divisão inteira, arredondamento com `Math.ceil`, padronização numérica com `Locale.US` e saídas formatadas com `printf`.
* **Proteção contra casos de borda:** Tratamento para evitar divisão por zero caso o expediente seja encerrado sem nenhum veículo atendido.

---

## Exemplo de Execução (Console)

```text
SISTEMA DE ESTACIONAMENTO

1 - Moto
2 - Carro
3 - Caminhonete
0 - Encerrar expediente

Digite o código do tipo do veículo: 2
Digite o tempo de permanência em minutos: 400
Tipo de veículo: 2
Tempo de permanência (minutos): 400

--- COMPROVANTE ---
Veículo: Carro
Horas cobradas: 7
Valor bruto: R\$ 35.00
Desconto: R\$ 3.50
Valor final: R\$ 31.50

Digite o código do tipo do veículo: 0
-- RELATÓRIO FINAL ---
Veículos atendidos: 1
Motos: 0 (0.00%)
Carros: 1 (100.00%)
Caminhonetes: 0 (0.00%)

Faturamento bruto: R\$ 35.00
Total de descontos: R\$ 3.50
Faturamento líquido: R\$ 31.50
Valor médio: R\$ 31.50
Maior pagamento: R\$ 31.50
```

---

## Como Executar

1. Certifique-se de ter o **JDK 17+** instalado na sua máquina.
2. Clone o repositório:
   ```bash
   git clone https://github.com
   ```
3. Compile e execute a classe principal `SistemaEstacionamento.java` na sua IDE de preferência (IntelliJ IDEA, Eclipse, VS Code) ou via terminal:
   ```bash
   javac src/br/com/adanson/estacionamento/SistemaEstacionamento.java
   java -cp src br.com.adanson.estacionamento.SistemaEstacionamento
   ```

---

## Autor

**Ádanson Fernando** — Engenheiro de Computação  
[LinkedIn](https://www.linkedin.com/in/adanson-tech/) | [GitHub](https://github.com/Adanson2022)
