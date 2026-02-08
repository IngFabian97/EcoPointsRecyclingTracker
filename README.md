# EcoPointsRecyclingTracker

## Acerca del Proyecto

Este es un proyecto de Java guiado para construir un sistema de seguimiento de reciclaje para el programa EcoPoints de tu consejo local. El objetivo es motivar a los hogares a reciclar más otorgándoles eco puntos cada vez que reciclen artículos como plástico, papel, vidrio o metal. Estos puntos podrán ser canjeados por recompensas posteriormente.

## Descripción General

Los desarrolladores junior construirán una aplicación Java basada en consola que rastree las actividades de reciclaje de cada hogar y calcule los eco puntos ganados. La aplicación facilitará que los miembros de la comunidad vean cuánto han contribuido a un vecindario más limpio y verde.

**Duración estimada:** 60 minutos

## Tareas del Proyecto

### Tarea 1: Crear Clases

Construir clases bien estructuradas:

**Household (Hogar)** con los siguientes atributos:
- ID único
- Nombre
- Dirección
- Fecha de inscripción

**RecyclingEvent (Evento de Reciclaje)** con los siguientes atributos:
- Tipo de material (plástico, vidrio, metal, papel)
- Peso en kilogramos
- Fecha de reciclaje
- Eco puntos ganados

Utilizar encapsulación para proteger los datos y mantener el código organizado.

### Tarea 2: Crear Colecciones

Usar ArrayList y HashMap:
- **HashMap:** Almacenar múltiples hogares asignados a su ID único
- **ArrayList:** Almacenar múltiples eventos de reciclaje por hogar

### Tarea 3: Registrar Hogares

- Crear nuevos perfiles de hogares con ID único, nombre, dirección y fecha de inscripción
- Utilizar la API de Date & Time para registrar fechas de inscripción
- Añadir el hogar a la colección

### Tarea 4: Registrar Eventos de Reciclaje

Permitir a los usuarios registrar cada evento de reciclaje, incluyendo:
- Tipo de material (plástico, vidrio, metal, papel)
- Peso en kilogramos
- Fecha de reciclaje

Aplicar una regla simple: **10 eco puntos por kilogramo (kg) reciclado**
- Actualizar el saldo total de eco puntos de cada hogar
- Añadir el evento de reciclaje a la colección

### Tarea 5: Almacenar Datos

- Guardar perfiles de hogares y registros de reciclaje en archivos usando Java File I/O
- Asegurar que los datos persistan cuando el programa se cierre

### Tarea 6: Mostrar Registros

Mostrar los siguientes resultados según la opción seleccionada:
- Todos los hogares registrados
- Todos los eventos de reciclaje de un hogar
- Peso total reciclado por un hogar
- Eco puntos totales ganados por un hogar

### Tarea 7: Generar Reportes

Producir reportes simples tales como:
- Hogar con el mayor total de eco puntos
- Peso total de reciclaje comunitario

### Tarea 8: Implementar Manejo de Errores

Usar manejo de excepciones para:
- Capturar entradas inválidas (como pesos negativos)
- Manejar IDs de hogares duplicados
- Gestionar errores de lectura/escritura de archivos

## Estructura del Proyecto

```
EcoPointsRecyclingTracker/
├── README.md
├── src/
│   ├── Household.java
│   ├── RecyclingEvent.java
│   └── EcoPointsApp.java
└── data/
    ├── households.txt
    └── recycling_events.txt
```

## Conceptos Clave de Java

Este proyecto proporciona práctica con:
- **Programación Orientada a Objetos:** Clases, encapsulación, constructores y métodos
- **Colecciones:** ArrayList y HashMap
- **API de Date & Time:** LocalDate y otras clases de fecha/hora
- **File I/O:** Lectura y escritura de archivos
- **Manejo de Excepciones:** Try-catch y validación de entrada
- **Interacción con el Usuario:** Entrada/salida por consola

## Requisitos

- Java 8 o superior
- IDE de Java (IntelliJ IDEA, Eclipse o similar)

## Cómo Ejecutar

1. Clonar o descargar el repositorio
2. Abrir el proyecto en tu IDE favorito
3. Compilar las clases Java
4. Ejecutar `EcoPointsApp.java`
5. Seguir el menú interactivo en la consola

## Características Principales

✅ Registro de hogares con ID único  
✅ Seguimiento de eventos de reciclaje  
✅ Cálculo automático de eco puntos  
✅ Generación de reportes  
✅ Persistencia de datos en archivos  
✅ Manejo robusto de errores  
✅ Interfaz amigable por consola

## Notas Importantes

- La regla de puntos es: **10 eco puntos por kilogramo reciclado**
- Los datos se guardan automáticamente en archivos para persistencia
- Todos los hogares deben tener un ID único
- Las entradas negativas o inválidas deben ser rechazadas

## Autor

Fabian Guarin

---

**¡Ayudemos a nuestra comunidad a reciclar y ganar eco puntos!** ♻️