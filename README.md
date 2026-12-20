# Car

## Descripción

Este proyecto consiste en la creación de una clase `Car` para practicar los modificadores `static` y `final`, los constructores, los métodos y el encapsulamiento en Java.

El ejercicio permite comprender la diferencia entre los atributos que pertenecen a la clase y los que pertenecen a cada instancia, así como su comportamiento al crear varios objetos.

#### Estructura del proyecto

- `Car.java`: contiene la clase `Car`, sus atributos, constructor, métodos y getters.
- `Main.java`: contiene el método principal para crear los vehículos y comprobar el funcionamiento del programa.

#### Conceptos aplicados

- **static:** permite definir atributos y métodos que pertenecen a la clase y no a cada objeto.
- **final:** impide reasignar un atributo después de su inicialización.
- **Constructor:** permite inicializar los atributos al crear un objeto.
- **Encapsulamiento:** utilización de `private` para proteger los atributos.
- **Getters:** métodos públicos que permiten consultar los atributos privados.
- **Métodos estáticos y de instancia:** diferenciación entre métodos que se invocan desde la clase y métodos que necesitan una instancia.
- **Instanciación:** creación de varios objetos de la clase `Car`.

#### Comprobación del funcionamiento

Desde `main()` se realizan las siguientes operaciones:

1. Se invoca el método estático `brake()` directamente desde la clase, sin crear un objeto.
2. Se crean dos instancias de `Car` con diferentes modelos y potencias.
3. Se invoca el método `accelerate()` desde cada instancia.
4. Se consultan los atributos mediante los getters.
5. Se vuelve a consultar el modelo de ambos vehículos después de crear la segunda instancia para comprobar el comportamiento del atributo estático.

#### Observaciones sobre static y final

Durante las pruebas he comprobado que:

- `BRAND` está declarado como `static final`, porque todas las instancias comparten la misma marca y su valor no puede reasignarse.
- `model` está declarado como `static`, por lo que existe una única variable compartida por todos los objetos. Al crear el segundo vehículo, su constructor modifica el valor anterior y ambos coches devuelven el nuevo modelo.
- `power` está declarado como `final` y no es estático. Cada vehículo conserva su propia potencia, que no puede reasignarse después de su inicialización.

Aunque el ejercicio solicita que `model` sea estático, considero que en una aplicación real tendría más sentido que fuera un atributo de instancia, ya que cada vehículo puede tener un modelo diferente.

#### Tecnologías

- Java 21
- IntelliJ IDEA