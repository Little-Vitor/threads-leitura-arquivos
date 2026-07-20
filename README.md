# Threads — Leitura Concorrente de Arquivos

Exemplo de uso de **threads em Java** para leitura concorrente de arquivos de texto. O programa varre um diretório e, para cada arquivo `.txt` encontrado, dispara uma nova thread que lê o conteúdo do arquivo caractere por caractere.

## Como funciona

1. Lista os arquivos do diretório informado.
2. Para cada arquivo `.txt`, imprime o nome do arquivo e inicia uma `Thread` que lê seu conteúdo via `FileInputStream`.
3. As threads rodam concorrentemente — a ordem de impressão dos nomes de arquivo pode variar entre execuções.

## Stack

- Java (JDK 21, testado com Eclipse Temurin — deve funcionar em qualquer JDK 8+)
- Projeto originalmente criado no Eclipse (arquivos `.project`/`.classpath`)

## Estrutura

```
Threads/            Projeto Eclipse (código-fonte)
└── src/Thread/Thread1.java

arquivos/           Arquivos de texto de exemplo usados pelo programa
├── exemplo1.txt
└── exemplo2.txt
```

## Como compilar e rodar

**Pré-requisito:** JDK 8 ou superior instalado.

Compilar (a partir da pasta `Threads/`):

```bash
javac -d bin -encoding UTF-8 src/Thread/Thread1.java
```

Rodar, apontando para a pasta de arquivos de exemplo (relativa a esta pasta):

```bash
java -cp bin Thread.Thread1 ../arquivos
```

Se nenhum diretório for passado como argumento, o programa usa `arquivos` (relativo ao diretório de onde o comando é executado).

## Observações

- O caminho do diretório era originalmente fixo (`C:\Users\Vitinho\Documents\Compilador\arquivos`), o que só funcionava na máquina original. Foi ajustado para aceitar o diretório como argumento de linha de comando, com fallback para uma pasta relativa `arquivos`.
- O conteúdo lido por cada thread é armazenado em uma variável estática compartilhada (`conteudo`) — como várias threads escrevem nela concorrentemente, o valor final não é confiável para uso real. Isso é uma limitação do design original (exemplo didático de concorrência), não um bug.

## Licença

[MIT](LICENSE).
