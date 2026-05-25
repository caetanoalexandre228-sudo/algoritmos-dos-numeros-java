# Algoritmos dos Números com Implementação em Java

Trabalho académico desenvolvido no âmbito da Unidade Curricular de **Algoritmo e Estrutura de Dados II**, da Licenciatura em Engenharia Informática do Instituto Politécnico da Universidade Kimpa Vita.

**Docente:** Joaquim João Nsaku Ventura  
**Ano Lectivo:** 2025/2026

---

## Elementos do Grupo

- [Alexandre Pedro Zage]
- [António Neves José]
- [Gonçalves Pinto Domingos]
- [Ramos Brito F.K Lumuangano]
- [Mário Cardoso António]
---

## Sobre o Projecto

Este projecto implementa em Java os principais algoritmos da teoria dos números, com aplicação em criptografia assimétrica. Os algoritmos cobertos incluem:

- Máximo Divisor Comum (método directo)
- Algoritmo de Euclides
- Teste de Primalidade
- Factorização de Inteiros
- Congruência Modular
- Pequeno Teorema de Fermat
- Teorema Chinês do Resto
- Função Totiente de Euler
- Sistema RSA (versão didáctica)

---

## Estrutura do Projecto

```
algoritmos-dos-numeros-java/
├── src/
│   ├── Main.java
│   ├── mdc/
│   │   └── MaximoDivisorComum.java
│   ├── euclides/
│   │   └── AlgoritmoEuclides.java
│   ├── primos/
│   │   ├── TestePrimalidade.java
│   │   └── FactorizacaoInteiros.java
│   ├── modular/
│   │   ├── Congruencia.java
│   │   ├── Fermat.java
│   │   └── TeoremaChinesResto.java
│   ├── euler/
│   │   └── TotienteEuler.java
│   └── rsa/
│       └── RSA.java
└── README.md
```

---

## Requisitos

- Java JDK 17 ou superior (o projecto foi desenvolvido com JDK 25)
- IntelliJ IDEA, Eclipse, NetBeans ou qualquer IDE com suporte a Java

---

## Como Compilar e Executar

### Pelo IntelliJ IDEA

1. Abre o IntelliJ IDEA
2. Clica em **Open** e selecciona a pasta do projecto
3. Aguarda o IntelliJ indexar o projecto
4. Abre o ficheiro `src/Main.java`
5. Clica no botão verde **Run** (triângulo) no canto superior direito
6. O programa abre na consola com um menu interactivo

### Pela linha de comandos

```bash
# Entrar na pasta do projecto
cd algoritmos-dos-numeros-java

# Compilar todos os ficheiros
javac -d out src/Main.java src/mdc/*.java src/euclides/*.java src/primos/*.java src/modular/*.java src/euler/*.java src/rsa/*.java

# Executar o programa
java -cp out Main
```

---

## Como Usar o Programa

Ao executar o programa, aparece um menu com as seguintes opções:

```
===== ALGORITMOS DOS NÚMEROS =====
1. Máximo Divisor Comum (método simples)
2. Algoritmo de Euclides
3. Teste de Primalidade
4. Fatorização de Inteiros
5. Congruência Modular
6. Pequeno Teorema de Fermat
7. Teorema Chinês do Resto
8. Função Totiente de Euler
9. Sistema RSA
0. Sair
```

Escreve o número da opção pretendida e carrega Enter. O programa pede os dados necessários e apresenta o resultado.

---

## Exemplos de Entrada e Saída

### Opção 1 — Máximo Divisor Comum
```
Digite o primeiro número: 12
Digite o segundo número: 18
MDC(12, 18) = 6
```

### Opção 2 — Algoritmo de Euclides
```
Digite o primeiro número: 48
Digite o segundo número: 18
MDC pelo Algoritmo de Euclides: 6
```

### Opção 3 — Teste de Primalidade
```
Digite um número: 97
97 é primo.
```

### Opção 4 — Fatorização de Inteiros
```
Digite um número: 60
Fatores primos de 60: 2 2 3 5
```

### Opção 5 — Congruência Modular
```
Digite o número a: 17
Digite o módulo m: 12
17 mod 12 = 5
```

### Opção 6 — Pequeno Teorema de Fermat
```
Digite a base: 3
Digite o expoente: 6
Digite o módulo: 7
3^6 mod 7 = 1
```

### Opção 7 — Teorema Chinês do Resto
```
Quantas congruências? 2
Resto 1: 2
Módulo 1: 3
Resto 2: 3
Módulo 2: 5
Solução: x = 8
```

### Opção 8 — Função Totiente de Euler
```
Digite um número: 10
φ(10) = 4
```

### Opção 9 — Sistema RSA
```
Digite o primo p: 3
Digite o primo q: 11
Chave pública:  (e=3, n=33)
Chave privada:  (d=7, n=33)
Digite a mensagem (número menor que 33): 7
Mensagem cifrada:   13
Mensagem decifrada: 7
```

---

## Relatório

O relatório técnico completo está disponível no ficheiro `Relatorio_Algoritmos_Numeros.docx`.

---

## Tecnologias Utilizadas

- Java JDK 25
- IntelliJ IDEA
- GitHub
