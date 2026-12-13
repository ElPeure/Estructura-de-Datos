# Grafos en Java: distancia de colaboración entre artistas y caminos más cortos

Laboratorio 3 de Estructuras de Datos y Algoritmos (UDP, 2022). El enunciado está en el PDF del repositorio.

## 1. Distancia de colaboración (`Grafo_asc.java`)

Inspirado en un sistema de recomendación tipo Spotify. A partir de una lista de canciones con sus artistas se arma un grafo: dos artistas quedan conectados si colaboraron en alguna canción. Luego se calcula la distancia entre un "artista 0" y una lista de artistas.

- Distancia 1: colaboraron directamente.
- Distancia 2: tienen un colaborador en común.
- `Infinity`: no hay ningún camino entre ellos.

Ejemplo de entrada y salida:

```
Dave Brubeck
5 3
...
Dave Brubeck: 0
Dua Lipa: Infinity
Charlie Byrd: 2
```

## 2. Caminos más cortos (`DijikistraAlgoritmo.java`)

Recibe un grafo dirigido con pesos (vértices, aristas y costos) y calcula la distancia más corta desde un vértice a todos los demás. Usa listas de adyacencia y un orden topológico (DFS con una pila) para recorrer el grafo y relajar las aristas.

## Cómo correrlo

```bash
javac Grafo_asc.java && java Grafo_asc
javac DijikistraAlgoritmo.java && java ShortestPath
```

Ambos programas leen los datos por consola.
