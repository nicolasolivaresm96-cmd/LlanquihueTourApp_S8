# LlanquihueTourApp - Semana 8

## Descripción

LlanquihueTourApp es una aplicación desarrollada en Java para gestionar distintas entidades de una agencia de turismo.

El sistema permite registrar:

- Guías turísticos
- Vehículos
- Colaboradores externos

Además, utiliza conceptos de Programación Orientada a Objetos como interfaces, herencia, polimorfismo, colecciones dinámicas e interfaz gráfica mediante JOptionPane.

---

## Funcionalidades

- Agregar guías turísticos.
- Agregar vehículos.
- Agregar colaboradores externos.
- Mostrar todas las entidades registradas.
- Identificar el tipo de cada entidad utilizando `instanceof`.

---

## Estructura del proyecto

```
src
│
├── model
│   ├── Registrable.java
│   ├── RecursoAgencia.java
│   ├── GuiaTuristico.java
│   ├── Vehiculo.java
│   └── ColaboradorExterno.java
│
├── data
│   └── GestorEntidades.java
│
└── ui
    └── Main.java
```

---

## Clases e interfaces utilizadas

### Interfaz

- Registrable

### Clase abstracta

- RecursoAgencia

### Clases

- GuiaTuristico
- Vehiculo
- ColaboradorExterno
- GestorEntidades
- Main

---

## Tecnologías utilizadas

- Java 17
- IntelliJ IDEA
- JOptionPane (Swing)
- ArrayList

---

## Cómo ejecutar el programa

1. Abrir el proyecto en IntelliJ IDEA.
2. Ejecutar la clase `Main.java` ubicada en el paquete `ui`.
3. Utilizar el menú para registrar entidades y visualizar la información.

---

## Autor

Nicolás Alejandro Olivares Menares

Desarrollo Orientado a Objetos I  
Duoc UC