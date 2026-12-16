# Corrida dos Dragões®

Jogo de corrida feito em Java Swing. Os dragões Vermelho, Azul e Verde são
representados por threads independentes. Cada um percorre 100 metros em passos
de 10 metros, com um intervalo aleatório de 100 a 500 ms entre os passos.

A tela mostra a posição dos dragões em uma pista animada. A thread coordenadora
aguarda todas as threads da corrida com `join()` e informa quando a corrida
termina.

## Como executar

Com o JDK instalado, compile e execute a partir da pasta do projeto:

```powershell
javac -encoding UTF-8 -d bin src\App.java
java -cp bin App
```
