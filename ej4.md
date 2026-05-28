# Practica Parcial 1 de Objetos II

## Consideraciones Iniciales

- El código entregado debe compilar obligatoriamente. Un parcial entregado cuyo código no compila queda desaprobado automáticamente.
- Se realizará un control exhaustivo, incluyendo distintas herramientas de análisis estático de código para identificar posibles copias entre las soluciones entregadas.
- La solución debe aplicar patrones de diseño apropiados para la problemática planteada.
- El código entregado debe tener los test suficientes que garanticen un 75% de cobertura de código.
- No se aceptan entregas fuera de plazo ni que no estén correctamente subidas al repositorio del classroom de la materia.

# 🎮 Videojuegos en la Tienda Virtual 🕹️

Un propietario de una tienda virtual de videojuegos nos pidió que modelemos un sistema que le permita gestionar y recomendar videojuegos a sus clientes. Nuestro propietario siempre quiere que todos los clientes estén contentos con su elección de juego 😊.

---

## 🎯 ¿Cuál es tu Preferencia de Videojuegos?

Cada cliente tiene sus **preferencias de videojuegos**. Existen los siguientes tipos de preferencias:

- 🟢 **Todo vale**: cualquier videojuego le interesa. Este es el criterio por defecto de todos los clientes ya que el propietario no conoce sus gustos desde el principio.
- 🏆 **Género específico**: le interesan solo los videojuegos de un género particular (ej. "Acción", "Aventura", "Deportes").
- 🎨 **Desarrollador Favorito**: prefieren juegos de ciertos desarrolladores. En este criterio se debe poder configurar una lista con los desarrolladores favoritos (ej. "Nintendo", "Electronic Arts", "Rockstar Games").
- 💬 **Opinión de la Crítica**: el cliente busca juegos que tengan una buena calificación en reseñas.

---

## 📦 Videojuegos

Cada videojuego tiene definido un **nombre**, **desarrollador**, **género** y **calificación promedio**. Podríamos definir cualquier videojuego como relevante, pero más adelante pueden surgir nuevas categorías. 
Se considera que un videojuego es **de alta calidad** si tiene una calificación promedio mayor a 8.0 🎖️. 
Cada videojuego puede "mejorarse" con ciertos contenidos adicionales que pueden aumentar su atractivo. A continuación se presentan algunos contenidos:

- Misiones extra: 100
- Contenido descargable: 200
- Expansión del juego: 300

## 👥 Clientes

De los clientes solo nos interesa su **ID** 🎟️ y su **preferencia de videojuegos**. Cada cliente puede cambiar su preferencia cuando lo desee.  
Su **ID, en cambio, nunca se puede cambiar**.  
Por otro lado, también lleva el registro de los **videojuegos recomendados** 📜. 
Cada cliente debe poder recibir la lista de sus videojuegos recomendados incluyendo la calificación total de cada uno.

---

## 🛍️ El Propietario de la Tienda

El propietario de la tienda es quien nos encargó el sistema y quien tiene la **lista de videojuegos disponibles** 📒. Se permite agregar nuevos videojuegos.

Cuando el propietario ejecuta la acción de **recomendar un videojuego a un cliente**, sucede lo siguiente:

- Busca en su lista el **primer videojuego adecuado** que encuentre para el cliente basado en su preferencia.
- Según su criterio, le puede añadir uno o varios contenidos adicionales (y relevantes) para mejorar la experiencia del videojuego.
- En caso de que **ningún videojuego resulte adecuado**, se debe generar un videojuego de emergencia con:
  - **nombre**: “aventura sin fin"
  - **desarrollador**: “Tienda Virtual”.
  - **género**: “Aventura”.
  - **calificación promedio**: 5.0.

## Restricciones de Diseño
- No se permite modificar los videojuegos base cada vez que el propietario decide agregar contenidos adicionales al momento de recomendarlos al cliente.
- El sistema debe estar preparado para incorporar nuevos contenidos y tipos de videojuegos en el futuro sin romper el código existente.
- Las responsabilidades deben estar correctamente distribuidas entre objetos.

## Tests
Para asegurar que el sistema sea robusto y que logre al menos un 75% de cobertura, se deben implementar tests unitarios que verifiquen:

- La correcta asignación y modificación de preferencias de clientes.
- La lógica de búsqueda de videojuegos según las preferencias de los clientes.
- La correcta creación y manejo de videojuegos de emergencia en caso de que no se encuentren alternativas adecuadas.
- La adición de nuevos contenidos a los videojuegos y su efectividad en el cálculo del nuevo atractivo.
- La correcta gestión de la lista de videojuegos recomendados para cada cliente.

Asegúrate de esquematizar y estructurar correctamente el código, aplicando patrones de diseño como Strategy, Template Method y Decorator donde corresponda.