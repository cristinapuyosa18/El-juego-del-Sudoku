# Proyecto-Sudoku-Solver

## Autora:
- Cristina Puyosa carnet: 23-10395

----------------------------------------------------
## Descripción

Se implementó un **solucionador de Sudoku 9×9 en Kotlin** utilizando **retroceso (backtracking) con poda de búsqueda**.

El programa recibe una cadena de **81 caracteres numéricos**, donde:

- `0` representa una celda vacía.
- `1..9` representan valores ya fijados.

El algoritmo completa el tablero respetando las reglas del Sudoku:

- No repetir números en **filas**
- No repetir números en **columnas**
- No repetir números en **subcuadros 3×3**

Si existe solución válida se imprime el tablero completo en **una sola línea**.  
Si el Sudoku es inválido o no tiene solución se imprime: `NOSOLUTION`

---------------------------------------------------

## Estructuras usadas

### tablero: Array<CharArray>

Representa el Sudoku como una matriz **9×9**.

Permite acceso directo a cada celda `(fila, columna)`.

---

### filaUsed, colUsed, boxUsed

Estructuras booleanas que registran qué números ya están utilizados.


filaUsed[f][n]
colUsed[c][n]
boxUsed[b][n]


Estas estructuras permiten verificar restricciones del Sudoku en **tiempo constante O(1)**.

---

### BOX

Tabla precalculada que determina a qué subcuadro pertenece cada celda.


BOX[r][c] → índice del subcuadro


Esto evita recalcular la fórmula `(r/3)*3 + c/3` repetidamente.

-------------------------------------------------------------

## Lógica de Backtracking

El procedimiento general es:

1. Seleccionar una celda vacía.
2. Calcular los valores posibles que no violan restricciones.
3. Probar cada candidato.
4. Continuar recursivamente.
5. Si se alcanza un estado inválido, se deshace la decisión (backtrack).

Esto se implementa en la función:


resolver(e: Estado)


Cuando todas las celdas están llenas, el Sudoku queda resuelto.

-------------------------------------------------------------

## Condiciones de Poda

Para reducir el espacio de búsqueda se aplican las siguientes podas.

### Validación en O(1)

Las restricciones de fila, columna y subcuadro se verifican mediante:


filaUsed
colUsed
boxUsed


Esto evita recorrer el tablero completo en cada verificación.

---

### Heurística MRV (Minimum Remaining Values)

La función `mejorCelda()` selecciona la celda vacía con **menos candidatos posibles**.

Esto reduce el tamaño del árbol de búsqueda porque se priorizan las decisiones más restrictivas.

---

### Detección temprana de contradicciones

Si una celda no tiene candidatos posibles, el algoritmo **abandona inmediatamente ese camino** y retrocede.

Esto evita explorar configuraciones imposibles.

---

### Validación del tablero inicial

Durante la lectura del Sudoku se verifica que los números iniciales no violen ninguna restricción.  
Si ocurre una contradicción se termina el programa.

-------------------------------------------------------------

## Justificación de la eficiencia

El Sudoku tiene un espacio de búsqueda potencial muy grande.  
Sin poda, un algoritmo de fuerza bruta podría intentar hasta:


9^81 combinaciones


La implementación reduce drásticamente este espacio mediante:

1. **Verificación en O(1)** usando estructuras booleanas.
2. **Selección de la celda más restrictiva (MRV)** para disminuir el número de ramas.
3. **Corte inmediato de estados inválidos** cuando una celda no tiene candidatos.

Estas optimizaciones permiten que el algoritmo encuentre soluciones en **tiempos muy bajos incluso para sudokus difíciles**.

-------------------------------------------------------------

## Complejidad

Sea:

- **n = 9** tamaño del tablero
- **E** número de celdas vacías

| Método | Orden | Justificación |
|--------|--------|---------------|
| **lector** | O(n²) | Se recorren las 81 celdas para construir el tablero y validar restricciones. |
| **esSeguro** | O(1) | Consulta directa en estructuras booleanas. |
| **candidatos** | O(9) | Se prueban los números del 1 al 9. |
| **mejorCelda** | O(n²) | Recorre el tablero buscando la celda con menos candidatos. |
| **resolver** | O(9^E) peor caso | Exploración recursiva del árbol de búsqueda con poda. |
| **impresión** | O(n²) | Recorrido del tablero para generar la salida. |
