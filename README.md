- Diseño de Software - Módulo 4
- Ejercitación 4.E.2 - Patrón Observer
Ejercicio 8: Refactorización de Código Acoplado hacia Bus de Eventos
Contexto del problema:
Una aplicación heredada de gestión de inventarios contiene llamadas directas y rígidas desde la clase de productos hacia el módulo de facturación y el módulo de estadísticas, haciendo que cualquier cambio en los receptores rompa el código principal.

Objetivo de aprendizaje:
Refactorizar un diseño acoplado basado en dependencias directas hacia un patrón Observer basado en interfaces abstractas e inversión de control.

Requisitos funcionales:

Eliminar las referencias directas y llamadas fijas a servicios específicos dentro de la lógica de modificación del inventario.

Proveer una estructura basada en eventos donde el producto actúe como sujeto observable y los módulos externos actúen como observadores independientes.

Restricciones técnicas:

La clase de inventario debe conservar únicamente la responsabilidad de gestionar su propio stock y notificar a su lista abstracta de oyentes.

Ninguna clase consumidora o de negocio debe conocer los detalles concretos de los módulos que reciben las actualizaciones de stock.
***
# Lógica y Funcionamiento del Programa:
Para refactorizar el sistema heredado y desacoplar el control de stock de los módulos externos, apliqué el patrón Observer junto con inversión de control.

- Interfaz Observador: Define el contrato común actualizar(String codigoProducto, String nombreProducto, String tipoMovimiento, int cantidad, int stockActual, double precioUnitario) mediante el cual cualquier módulo externo recibe las novedades de movimiento de inventario.

- Interfaz SujetoObservable: Establece los métodos registrarObservador(), eliminarObservador() y notificarObservadores() para administrar dinámicamente los oyentes activos sin acoplarse a implementaciones concretas.

- Clase ProductoInventario: Implementa SujetoObservable cumpliendo con el principio de responsabilidad única. Se eliminaron todas las dependencias directas hacia facturación o estadísticas; ahora ingresarStock() y retirarStock() únicamente validan y actualizan la cantidad disponible, registran el movimiento y notifican a su lista abstracta de observadores recorriendo una copia segura.

- Clases ModuloFacturacion, ModuloEstadisticas y ModuloReposicion: Son los observadores concretos. Cada uno implementa Observador y ejecuta su propia lógica de negocio al recibir una actualización (emitir comprobantes ante ventas, acumular métricas de flujo o alertar cuando el stock alcanza el punto de pedido), permitiendo sumar o quitar módulos sin modificar ProductoInventario.

- Clase GestorInventario: Representa la lógica de negocio consumidora. Interactúa exclusivamente con ProductoInventario para procesar entradas y salidas de mercadería, desconociendo por completo qué módulos externos reciben las notificaciones.

- Clase Main: En la prueba instancié los productos y los módulos receptores por separado, suscribí los observadores desde afuera mediante inversión de control, ejecuté ventas e ingresos de stock y desuscribí dinámicamente el módulo de facturación de un producto para comprobar la independencia entre componentes.
***
# Ejecucion por consola
![Ejercicio8.png](Ejercicio8.png)