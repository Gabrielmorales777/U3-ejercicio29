# U3-ejercicio29
# 📐 Figuras Geométricas y Cálculo de Superficies

Ejercicio de **Programación Orientada a Objetos en Java** que modela una jerarquía de figuras geométricas aplicando **herencia**, **clases abstractas** y **polimorfismo**. La clase base `FiguraGeometrica` concentra lo que todas las figuras comparten (el color), mientras que cada subclase sobrescribe el cálculo del área y del perímetro con su propia fórmula matemática.

## 🎯 Objetivo

Calcular las propiedades geométricas de distintas figuras a partir de un concepto base común, reutilizando código mediante herencia y resolviendo cada cálculo según el tipo real de la figura.

## ✨ Características

- Clase base abstracta `FiguraGeometrica` con el atributo `color` y los métodos abstractos `calcularArea()` y `calcularPerimetro()`.
- Subclases `Circulo` (radio), `Rectangulo` (base y altura) y `Triangulo` (tres lados, con fórmula de Herón).
- Sobrescritura de métodos con `@Override` en cada subclase.
- Uso de `super` en los constructores para reutilizar la inicialización de la clase base.
- Procesamiento polimórfico: un único arreglo de `FiguraGeometrica` recorrido con un solo bucle.
- Validación de medidas (positivas y finitas) y de la desigualdad triangular.
- Atributos privados con getters, siguiendo el principio de encapsulamiento.

## 📚 Conceptos aplicados

Herencia · Clases abstractas · Sobrescritura de métodos · Polimorfismo · Constructores y `super` · Encapsulamiento · Validación de datos

![U3 ejercicio29](U3%20ejercicio29.png)
