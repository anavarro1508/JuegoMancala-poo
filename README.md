# MANCALA

## Alumno

* **Nombre:** Sergio Alexis Navarro
* **Legajo:** 200848

---

Implementación en Java del clásico juego de tablero estratégico **Mancala**, desarrollado con arquitectura **MVC** y patrón **Observer**, jugable por consola (con vistas y controladores independientes por jugador).

---

## Objetivo del juego

El objetivo del Mancala es recolectar la **mayor cantidad de fichas posible en la Casa propia** antes de que alguno de los dos jugadores se quede sin fichas en todos los huecos de su fila. Gana el jugador que acumule más puntos al finalizar la ronda.

---

## Jugadores y tablero

* Se juega entre **2 jugadores** por turnos alternados.
* El tablero consta de **14 casilleros** dispuestos en circuito cerrado:
    * **6 huecos** inferiores correspondientes al Jugador 1 (numerados del `1` al `6` de izquierda a derecha).
    * **1 Casa** a la derecha del Jugador 1.
    * **6 huecos** superiores correspondientes al Jugador 2 (numerados del `1` al `6` desde su propia perspectiva).
    * **1 Casa** a la derecha del Jugador 2.
* Al comenzar la ronda, cada uno de los 12 huecos inicia con **4 fichas** y ambas Casas comienzan vacías (`0` fichas), sumando un total de **48 fichas** en juego.

---

## Desarrollo de un turno

### 1. Selección y siembra
* En su turno, el jugador activo elige uno de los **6 huecos** de su propia fila que contenga al menos 1 ficha.
* Retira todas las fichas de ese hueco y las reparte **de a 1 por casillero en sentido antihorario**, avanzando hacia su derecha.

### 2. Salteo de la Casa rival
* Durante el reparto, el jugador deposita fichas en sus propios huecos, en su propia Casa y en los huecos del oponente.
* Si las fichas alcanzan para llegar hasta la **Casa del rival**, esta se **saltea** sin depositar ficha en ella y se continúa repartiendo en el primer hueco propio.

### 3. Cambio de turno
* Si la última ficha repartida cae en un hueco cualquiera sin activar ninguna regla especial, finaliza el movimiento y **pasa el turno** al otro jugador.

---

## Reglas especiales

* **Turno extra:** Si la **última ficha** del reparto cae exactamente dentro de la **Casa propia** del jugador activo, este obtiene automáticamente **otro turno consecutivo**.
* **Captura:** Si la **última ficha** del reparto cae en un hueco de la **propia fila** que estaba vacío (quedando con `1` ficha) y el hueco situado exactamente **enfrente** (perteneciente al rival) contiene al menos `1` ficha, el jugador captura tanto su última ficha como todas las fichas del hueco opuesto, trasladándolas directamente a su **Casa**.

---

## Fin de la ronda y puntuación

* La ronda finaliza inmediatamente cuando, al concluir un movimiento, **todos los huecos de la fila de uno de los jugadores quedan vacíos** (`0` fichas).
* El jugador al que todavía le queden fichas en los huecos de su fila **recolecta todas esas fichas restantes** y las suma directamente a su propia Casa.
* Se comparan los totales de ambas Casas:
    * Gana el jugador con **mayor cantidad de fichas**.
    * Si ambos finalizan con **24 fichas**, la partida termina en **empate**.

---

## Estrategia básica

* **Controlar el primer movimiento:** Elegir el hueco `3` en la jugada inicial deposita la última ficha directamente en la Casa propia, asegurando un turno extra desde el arranque.
* **Preparar capturas:** Vaciar un hueco propio cercano a la Casa mientras el hueco opuesto del rival acumula varias fichas permite realizar capturas de alto valor.
* **Administrar el cierre:** Si vas ganando en puntaje en tu Casa, vaciar tus huecos rápidamente fuerza el fin de la ronda; si vas perdiendo, conviene mantener fichas en juego para seguir capturando.

---

## Arquitectura del proyecto

El proyecto sigue el patrón **Modelo-Vista-Controlador (MVC)** desacoplado mediante el patrón **Observer**, instanciando un controlador y una vista independientes por cada jugador:

| Paquete | Contenido | Responsabilidad |
| :--- | :--- | :--- |
| `ar.unlu.poo.Modelo` | `JuegoMancala`, `Ronda`, `Turno`, `Tablero`, `Casillero`, `Hueco`, `Casa`, `Jugador`, `ResultadoJugada`, `Evento` | Encapsula toda la lógica y reglas del Mancala, la jerarquía polimórfica de casilleros y la gestión de turnos y rondas sin dependencias de interfaz. |
| `ar.unlu.poo.Observer` | `IObservable`, `IObservador` | Define el contrato de suscripción y notificación de eventos entre el Modelo y las vistas. |
| `ar.unlu.poo.Controlador` | `ControladorConsola` | Actúa como intermediario por jugador entre su vista y `JuegoMancala`, validando acciones y exponiendo consultas de solo lectura. |
| `ar.unlu.poo.Vista` | `IVista`, `VistaConsola` | Implementa la interfaz de consola desde la perspectiva de cada jugador y reacciona a los eventos notificados por el Modelo. |
| `ar.unlu.poo` | `Main` | Punto de entrada que instancia los jugadores, el modelo, los dos pares controlador-vista y ejecuta el ciclo principal de turnos. |
## Diagrama UML

![Diagrama UML](diagrama-uml.png)