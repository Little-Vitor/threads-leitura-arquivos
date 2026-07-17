THREADS
=======

Exemplo de uso de threads em Java para leitura concorrente de
arquivos de texto. O programa varre um diretorio, e para cada arquivo
.txt encontrado, dispara uma nova thread que le o conteudo do arquivo
caractere por caractere.


COMO FUNCIONA
-------------

1. Lista os arquivos do diretorio informado
2. Para cada arquivo .txt, imprime o nome do arquivo e inicia uma
   Thread que le seu conteudo via FileInputStream
3. As threads rodam concorrentemente - a ordem de impressao dos nomes
   de arquivo pode variar entre execucoes


STACK
-----

- Java (JDK 21, testado com Eclipse Temurin - deve funcionar em
  qualquer JDK 8+)
- Projeto originalmente criado no Eclipse (arquivos .project/.classpath)


ESTRUTURA
---------

Threads/            Projeto Eclipse (codigo-fonte)
`-- src/Thread/Thread1.java

arquivos/           Arquivos de texto de exemplo usados pelo programa
|-- exemplo1.txt
`-- exemplo2.txt


COMO COMPILAR E RODAR
----------------------

Pre-requisito: JDK 8 ou superior instalado.

Compilar (a partir da pasta Threads/):
   javac -d bin -encoding UTF-8 src/Thread/Thread1.java

Rodar, apontando para a pasta de arquivos de exemplo (relativa a esta
pasta):
   java -cp bin Thread.Thread1 ../arquivos

Se nenhum diretorio for passado como argumento, o programa usa
"arquivos" (relativo ao diretorio de onde o comando e executado).


OBSERVACOES
-----------

- O caminho do diretorio era originalmente fixo
  (C:\Users\Vitinho\Documents\Compilador\arquivos), o que so
  funcionava na maquina original. Foi ajustado para aceitar o
  diretorio como argumento de linha de comando, com fallback para uma
  pasta relativa "arquivos".

- O conteudo lido por cada thread e armazenado em uma variavel
  estatica compartilhada (conteudo) - como varias threads escrevem
  nela concorrentemente, o valor final nao e confiavel para uso real.
  Isso e uma limitacao do design original (exemplo didatico de
  concorrencia), nao um bug introduzido nesta revisao.
