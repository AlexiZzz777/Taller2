# Taller 02 - La fonda del Papu

## Descripción

Programa en Java que permite llevar un registro de los choripanes y terremotos consumidos por los participantes de una fonda.

El programa está desarrollado con Programación Orientada a Objetos, sin utilizar herencia ni colecciones dinámicas. Los datos se almacenan en arreglos de tamaño máximo 200.

## Funciones del programa

- Ver los registros de choripanes y terremotos.
- Agregar, editar y eliminar consumos.
- Calcular la cantidad total de choripanes y terremotos.
- Calcular consumos y calorías por participante.
- Calcular cuántos días un participante consumió 2 litros o más de terremoto en una misma fecha.
- Guardar los cambios en `Consumido.txt`.

## Archivos del proyecto

- `Main.java`: contiene los menús, la lectura y escritura de archivos y las métricas.
- `Consumo.java`: representa un consumo y calcula sus calorías.
- `Participante.java`: representa a un participante.
- `Participantes.txt`: almacena los nombres de los participantes.
- `Consumido.txt`: almacena los consumos registrados.

Las tres clases Java pertenecen al paquete `taller2`.

## Formato de los archivos

**Participantes.txt**: un nombre por línea.

```text
Koshao
Lemus
MrNacho
```

**Consumido.txt**: un consumo por línea, separado por punto y coma.

```text
Choripan;Koshao;10;3;2026-09-16
Terremoto;Lemus;0.5;2026-09-16
```

La fecha se escribe como `AAAA-MM-DD`.

## Cómo ejecutar el proyecto

### En Eclipse

1. Clonar o descargar el repositorio de GitHub.
2. Abrir Eclipse y crear un proyecto Java.
3. Crear el paquete `taller2` dentro de `src`.
4. Colocar `Main.java`, `Consumo.java` y `Participante.java` dentro de ese paquete.
5. Colocar `Participantes.txt` y `Consumido.txt` en la carpeta principal del proyecto (directorio de trabajo).
6. Ejecutar `Main.java` como aplicación Java.

### Desde la terminal

Desde la carpeta principal del proyecto, con los archivos `.txt` en esa misma carpeta y los `.java` en `taller2/`:

```bash
javac taller2/*.java
java taller2.Main
```

## Uso

Al iniciar, el programa carga los archivos y muestra el menú principal:

```text
Menu La Fonda del Papu
1. Ver registros
2. Actualizar registros
3. Calcular metricas
4. Salir
```

Las opciones se seleccionan ingresando su número. Los cambios en los consumos se guardan en `Consumido.txt`.

## Consideraciones

- Capacidad máxima de 200 participantes y 200 consumos.
- Se utilizan arreglos estáticos y clases con atributos privados.
- Los cálculos de calorías son:
  - Choripán: `(largo * ancho) / 3`.
  - Terremoto: `(litros * 10) / 3`.
- Un día ebrio se cuenta si la suma de terremotos de un participante llega a 2 litros o más en la misma fecha.
