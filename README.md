  Aplicación de consola CRUD programada en Java que implementa el patrón DAO con guardado en memoria y manejo de excepciones.

  La aplicación cuenta con funcionalidades de:
    - Registrar vehículo donde podemos guardar algún vehículo dentro de la lista "Vehículos" y no se permiten IDs duplicados.
    - Buscar por id donde se busca algún Vehículo por id o en el caso de no existir se notifica por consola.
    - Listar todos donde devuelve una lista nueva de Vehículos o en caso de estar vacía se le avisa al usuario.
    - Actualizar donde gracias a los métodos set de la clase Vehículo podemos cambiar los valores o en caso contrario arrojará que no existe un vehículo con ese id.
    - Borrar donde se pedirá que exista tal vehículo para poder ser borrado correctamente.
