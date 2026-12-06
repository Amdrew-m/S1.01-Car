# Car

## Descripcion

Este proyecto consiste en la creacion de una clase Car para practicar los modificadores static y final , los
constructores, los metodos y el encanpsulamiento en Java.

#### Estructura del proyecto

* Car.java: contiene la clase Car, sus atributos, constructor,metodos y getters.
* Main.java: contiene el metodo principal para ejecutar y comprobar el funcionamiento del programa.

#### Conceptos aplicados

* static: permite definir atributos y metodos pertenecientes a la clase.
* final: impide reasignar un atributo despues de su inicializacion.
* contructor: permite inicializar los atributos al crear un objeto.
* Encapsulamiento: utilizacion de private para proteger los atributos.
* Getters: metodos publicos que permiten consultar los atributos privados
* Metodos estaticos y de instancia: diferenciacion entre metodos que se invocan desde la clase y metodos que necesitan
  un objeto.
* Instanciacion: creacion de varios objetos de la clase Car.

#### Comprobacion del funcionamiento

Desde main se realizan las siguientes operaciones:

1. Se invoca el metodo estatico brake() directamente desde la clase.
2. Se crean dos instancias de Car con diferentes modelos y potencias.
3. Se invoca el metodo accelerate() desde una instancia.
4. Se consultan los atributos mediante los getters.

Tecnologías

* Java
* IntelliJ IDEA