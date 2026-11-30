# Tarea 30 - Adivina el número multijugador TCP

### Gabriela Martínez Menegatty

## 1. Descripción

Esta práctica consiste en ampliar el juego de adivinar
un número de la Tarea 28, permitiendo que varios
jugadores puedan jugar simultáneamente.

Cada jugador dispone de su propio hilo, número
secreto y contador de intentos.

Además, el servidor almacena un récord compartido
que corresponde al jugador que ha acertado el número
en menos intentos.

## 2. Protocolo de comunicación

La comunicación se realiza mediante TCP, utilizando
texto plano y el puerto `8080`.

| Cliente envía | Servidor responde |
|---|---|
| HOLA nombre | OK Hola, nombre |
| Número inferior al secreto | MAYOR |
| Número superior al secreto | MENOR |
| Número correcto | ACIERTO en N intentos |
| RECORD | Récord actual o mensaje indicando que no existe |
| ADIOS | OK Hasta luego |
| Comando antes de identificarse | Identifícate con HOLA |
| Comando incorrecto |Comando no válido |

## 3. Estructura del proyecto

| Clase            | Función |
|------------------|---|
| `Servidor.java`  | Acepta conexiones y crea los hilos. |
| `Jugadores.java` | Gestiona la partida de cada jugador. |
| `Record.java`    | Almacena y actualiza el récord. |
| `Cliente.java`   | Permite al usuario comunicarse con el servidor. |

## 4. Funcionamiento del servidor

- Escucha conexiones en el puerto `8080`.
- Crea un hilo independiente por cada jugador.
- Genera un número aleatorio entre 1 y 100 para cada partida.
- Permite que varios jugadores jueguen simultáneamente.
- Comparte un único objeto de la clase `Record`.
- Gestiona las desconexiones inesperadas de los clientes.

## 5. Gestión de los hilos

La clase `Jugadores` hereda de `Thread`.

Cada vez que se conecta un cliente, el servidor crea
un nuevo objeto `Jugadores` y lo inicia mediante `start()`.

De esta manera, los jugadores pueden jugar sin tener
que esperar a que los demás terminen sus partidas.

## 6. Gestión del récord

El récord se almacena en un objeto compartido por
todos los jugadores.

Inicialmente, el número de intentos del récord es 0,
lo que indica que todavía ningún jugador ha acertado.

Los métodos que consultan y actualizan el récord
utilizan `synchronized` para evitar problemas de
concurrencia.

Si dos jugadores aciertan simultáneamente, el récord
conserva el menor número de intentos.

En caso de empate, se mantiene el récord anterior.

## 7. Gestión de excepciones

- `IOException`: gestiona los errores de comunicación
  y las desconexiones inesperadas.
- `NumberFormatException`: detecta los comandos que
  no corresponden a números válidos.

La desconexión de un jugador no debe afectar a las
partidas de los demás jugadores.

## 8. Prueba de funcionamiento con Netcat

Para realizar las pruebas se ha utilizado Ubuntu
mediante WSL.

Primero se compilan las clases:

```bash
javac *.java
```

Después se ejecuta el servidor:

```bash
java Servidor
```

Desde otras terminales se conectan los jugadores:

```bash
nc -v localhost 8080
```

### Partida realizada

```
Identifícate con HOLA
HOLA Juan
OK Hola, Juan
45
MAYOR
70
MAYOR
80
MAYOR
85
MENOR
83
MENOR
82
MENOR
81
ACIERTO en 7 intentos
RECORD
Récord: 5 intentos (Ana)
ADIOS
OK Hasta luego
```

### Resultado de la partida

| Dato | Resultado |
|---|---|
| Jugador | Juan |
| Número secreto | 81 |
| Número de intentos | 7 |
| Jugador con el récord | Ana |
| Récord | 5 intentos |
| Conexión finalizada | Correctamente |

Juan ha acertado el número en 7 intentos, pero el
récord pertenece a Ana, que consiguió acertar en
5 intentos.

Por tanto, el récord no se modifica, ya que Juan
ha necesitado más intentos que Ana.

## 9. Conclusión

Con esta práctica hemos aprendido a desarrollar
un servidor TCP multijugador utilizando hilos.

También hemos aplicado la sincronización mediante
`synchronized` para proteger un recurso compartido
y evitar problemas de concurrencia.

Finalmente, hemos utilizado Netcat para comprobar
el funcionamiento del protocolo, las partidas
independientes y la gestión del récord.