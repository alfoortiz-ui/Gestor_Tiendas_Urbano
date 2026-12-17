ESPECIFICACIÓN DEL GESTOR DE PRODUCTOS
TIENDAS URBANO – DSY1102
Versión: 1.0
Fecha: 17-12-2026

============================================================
1. PROPÓSITO Y ALCANCE
============================================================

El proyecto consiste en desarrollar una aplicación de escritorio en Java, aplicando Programación Orientada a Objetos (POO), para administrar el catálogo y el inventario de productos de Tiendas Urbano.

Tiendas Urbano comercializa prendas de vestir. Para este ejercicio, el gestor permitirá registrar, listar en una tabla, modificar y eliminar productos, manteniendo sus datos, tallas y stock. No se implementará una función independiente de búsqueda ni un módulo de consultas.

El alcance corresponde al gestor de productos solicitado para la evaluación DSY1102. No incluye una tienda electrónica completa, carrito de compras, pagos reales, cuentas de clientes ni despacho de pedidos.

La aplicación debe:
- Utilizar Java y conceptos de POO.
- Mantener una clase abstracta Producto y clases hijas especializadas.
- Utilizar una base de datos relacional MySQL u Oracle.
- Mantener la información después de cerrar y volver a abrir la aplicación.
- Contar con una interfaz gráfica coherente con la identidad visual de Tiendas Urbano.
- Registrar la talla correspondiente a cada tipo de prenda.

IMPORTANTE:
Este documento define el diseño funcional y técnico esperado. No afirma que todas las clases o métodos ya estén implementados. Los nombres pueden ajustarse a la estructura real del código, manteniendo las responsabilidades descritas.

============================================================
2. TIPOS DE PRODUCTOS
============================================================

El sistema manejará tres tipos de productos:

1. PrendaSuperior
   Ejemplos: poleras, blusas y camisas.

2. PrendaExterior
   Ejemplos: chaquetas, parkas y blazers.

3. PrendaInferior
   Ejemplos: pantalones, faldas y shorts.

Todos comparten los datos generales definidos en Producto, pero cada subtipo mantiene sus propios atributos específicos.

============================================================
3. MODELO DE CLASES
============================================================

3.1. INTERFAZ Calculable (solo si la pauta exige su implementación)

Responsabilidad:
Definir un comportamiento común relacionado con el precio del producto.

Método:
- double calcularPrecioVenta()
  Puede devolver el precio almacenado en Producto mediante getPrecio(). Como el modelo solicitado ya no incluye costo de adquisición, no corresponde aplicar los antiguos factores de margen.

Si la pauta no exige esta interfaz, puede omitirse para evitar una abstracción innecesaria.

3.2. CLASE ABSTRACTA Producto

Responsabilidad:
Representar los datos y comportamientos comunes de todos los productos. No debe instanciarse directamente; se deben crear objetos de sus clases hijas.

Atributos (únicos atributos comunes):
- int id
  Identificador único del producto.
- String nombre
  Nombre del producto.
- double precio
  Precio del producto.
- int stock
  Cantidad de unidades disponibles.

Constructor solicitado:
public Producto(int id, String nombre, double precio, int stock) {
    this.id = id;
    this.nombre = nombre;
    this.precio = precio;
    this.stock = stock;
}

Métodos:
- Getters y setters para los cuatro atributos comunes.
- Constructor indicado para inicializar los atributos comunes.

No se requiere el método obtenerEstado() para el alcance actual. El gestor no necesita clasificar el inventario por estados; basta con almacenar y mostrar el valor numérico de stock.

Reglas de validación:
- ID único.
- Nombre obligatorio.
- Precio mayor que cero.
- Stock igual o mayor que cero.

3.3. CLASE PrendaSuperior extends Producto implements Calculable

Responsabilidad:
Representar prendas de la parte superior del cuerpo.

Atributos propios:
- String talla
  Tallas propuestas: XS, S, M, L, XL y XXL.
- String tipoCuello
  Opciones propuestas: Redondo, V, Camisero.
- String tipoManga
  Opciones propuestas: Corta, Larga, Sin mangas.

Método:
- double calcularPrecioVenta()
  Devuelve el precio registrado en Producto (getPrecio()), si se mantiene la interfaz Calculable por exigencia de la pauta.

3.4. CLASE PrendaExterior extends Producto implements Calculable

Responsabilidad:
Representar prendas exteriores o de abrigo.

Atributos propios:
- String talla
  Tallas propuestas: XS, S, M, L, XL y XXL.
- String materialExterior
  Ejemplos/opciones propuestas: Algodón, Poliéster, Denim.
- String nivelAbrigo
  Opciones propuestas: Ligero, Medio, Alto.

Método:
- double calcularPrecioVenta()
  Devuelve el precio registrado en Producto (getPrecio()), si se mantiene la interfaz Calculable por exigencia de la pauta.

3.5. CLASE PrendaInferior extends Producto implements Calculable

Responsabilidad:
Representar prendas de la parte inferior del cuerpo.

Atributos propios:
- int talla
  Tallas numéricas propuestas: 36, 38, 40, 42, 44, etc.
- String tipoPrenda
  Opciones propuestas: Pantalón, Falda, Short.
- String tipoCorte
  Opciones propuestas: Recto, Skinny, Wide leg, Regular.


Método:
- double calcularPrecioVenta()
  Devuelve el precio registrado en Producto (getPrecio()), si se mantiene la interfaz Calculable por exigencia de la pauta.

NOTA SOBRE LOS ATRIBUTOS:
Las opciones anteriores son propuestas iniciales para el ejercicio. Deben revisarse con la pauta de la evaluación y mantenerse consistentes entre interfaz, validaciones y base de datos.

============================================================
4. RELACIONES Y POLIMORFISMO
============================================================

Herencia:
- PrendaSuperior hereda de Producto.
- PrendaExterior hereda de Producto.
- PrendaInferior hereda de Producto.

Interfaz:
- PrendaSuperior implementa Calculable.
- PrendaExterior implementa Calculable.
- PrendaInferior implementa Calculable.

Polimorfismo:
El sistema debe poder tratar las instancias de las tres clases como objetos Producto y utilizar sus atributos y métodos comunes. Si se mantiene la interfaz Calculable por exigencia de la pauta, también podrá invocarse calcularPrecioVenta() a través de ella.

============================================================
5. REGLAS DE NEGOCIO
============================================================

RN-01. Cada producto debe tener un ID único.
RN-02. Todo producto debe tener nombre, precio válido y stock válido.
RN-03. El precio debe ser mayor que cero.
RN-04. El stock no puede ser negativo.
RN-05. Los atributos específicos, incluida la talla, deben validarse según el tipo de producto.
RN-06. La talla debe corresponder al sistema de tallaje utilizado por la categoría de prenda.

============================================================
6. COMPORTAMIENTO DE LA INTERFAZ GRÁFICA
============================================================

6.1. VISTA PRINCIPAL: GESTOR DE PRODUCTOS

IMPORTANTE: En esta etapa solo se especifican los requisitos de la vista. No se ha solicitado todavía crear ni modificar el FXML principal.

El archivo producto-view(3).fxml adjuntado por el usuario será la referencia estructural y funcional. La nueva vista debe conservar una organización equivalente, pero con una presentación más sofisticada y con los datos de Tiendas Urbano.

Estructura visual de referencia:
- BorderPane como contenedor principal.
- Encabezado superior con título y subtítulo del gestor.
- Panel lateral izquierdo con selector de tipo, campos del producto y botones de acción.
- Área central con título de sección y TableView.
- Etiqueta inferior o de estado para informar la carga y el resultado de las operaciones.
- Acciones visibles para guardar, actualizar, limpiar, seleccionar y eliminar.

Adaptación visual solicitada:
- Mantener una apariencia más sofisticada, moderna y ordenada que el FXML de referencia.
- Aplicar la identidad visual de Tiendas Urbano sin perder legibilidad ni facilidad de uso.
- Mejorar jerarquía visual, espaciados, alineación, tamaños de controles, agrupación de campos y presentación de la tabla.
- Evitar que los campos específicos de los tres tipos de prenda se muestren todos simultáneamente; deben aparecer según el tipo seleccionado.
- La tabla debe mostrar ID, nombre, tipo de prenda, talla, precio y stock.
- No agregar columna de estado de inventario ni buscador en esta versión.

Paleta visual de referencia:
- Carbón: #252321
- Marfil: #F5F1EB
- Arena: #D9C9B8
- Terracota: #AD604A
- Oliva: #777765

Tipografías de referencia:
- Playfair Display para títulos.
- Montserrat para textos, etiquetas, navegación y botones.

La vista principal se implementará posteriormente, cuando el usuario lo solicite expresamente. Hasta entonces, este documento solo debe orientar su diseño y comportamiento.

6.2. FORMULARIO DE REGISTRO Y EDICIÓN

Campos comunes:
- ID (generado por el sistema o la base de datos; no editable al modificar).
- Nombre.
- Precio.
- Stock.

Campos específicos que dependen del tipo seleccionado:

Prenda superior:
- Talla (XS, S, M, L, XL, XXL).
- Tipo de cuello.
- Tipo de manga.

Prenda exterior:
- Talla (XS, S, M, L, XL, XXL).
- Material exterior.
- Nivel de abrigo.

Prenda inferior:
- Talla numérica (36, 38, 40, 42, 44, etc.).
- Tipo de prenda.
- Tipo de corte.
- Tipo de cintura.

Comportamiento dinámico:
- Al seleccionar un tipo, se muestran o habilitan solamente sus atributos específicos.
- Los campos específicos de los otros tipos deben ocultarse o deshabilitarse.
- Los campos comunes permanecen visibles.
- El precio corresponde al valor registrado para el producto.
- El ID debe quedar bloqueado durante la edición.
- Al cancelar, no se deben guardar los cambios.

6.3. CONSULTAS Y BÚSQUEDAS (FUERA DEL ALCANCE)

No se solicita implementar un módulo de consultas, filtros ni búsqueda por ID o nombre. La tabla principal sí debe cargar y mostrar los productos registrados, porque permite visualizar los registros y seleccionar uno para modificarlo o eliminarlo. Esta carga general se realiza mediante listarTodos() en el DAO y no constituye una función avanzada de consulta.

6.4. EDICIÓN

Al seleccionar un producto y elegir editar:
- Cargar los datos actuales en el formulario.
- Mantener el ID bloqueado.
- Permitir modificar los demás campos autorizados.
- Validar los cambios.
- Guardar en la base de datos.
- Actualizar el listado después de una modificación exitosa.

6.5. ELIMINACIÓN

Al seleccionar eliminar:
- Solicitar confirmación.
- Si el usuario cancela, no realizar cambios.
- Si confirma, eliminar el producto según las reglas de integridad de la base de datos.
- Actualizar el listado.
- Informar el resultado de la operación.

============================================================
7. ARQUITECTURA Y COMPONENTES DEL PROYECTO
============================================================

La aplicación debe separar responsabilidades. Estructura orientativa:

src/main/java/
  paquete/
    model/
      Producto.java
      PrendaSuperior.java
      PrendaExterior.java
      PrendaInferior.java
      Calculable.java

    dao/
      ProductoDAO.java

    controller/
      ProductoController.java

    database/
      Conexion.java

src/main/resources/
  paquete/
    view/
      producto-view.fxml
    css/
      styles.css

Los nombres de paquetes y archivos deben adaptarse al proyecto real.

7.1. MODEL

Contiene las clases de dominio, sus atributos, constructores, validaciones básicas y comportamientos.

No debe contener código de interfaz gráfica ni consultas SQL.

7.2. DAO (DATA ACCESS OBJECT)

ProductoDao:
Responsabilidad: ejecutar las operaciones de persistencia de productos en la base de datos.

La estructura debe seguir el estilo del archivo ProductoDao.java adjuntado como referencia. Se conservará una sola clase DAO que gestione los tres tipos de prendas mediante la clase base Producto, comprobaciones instanceof y el tipo de producto almacenado en la tabla.

Métodos principales, siguiendo el orden y propósito del DAO de referencia:
- List<Producto> listarTodos() throws PersistenciaException
  Recupera todos los registros ordenados por ID. Lee el discriminador de tipo y reconstruye la instancia correspondiente: PrendaSuperior, PrendaExterior o PrendaInferior. Es necesario para cargar la tabla principal y no implica implementar un buscador.
- void insertar(Producto producto) throws SQLException
  Identifica la subclase con instanceof e inserta los datos comunes y específicos correspondientes.
- void actualizar(Producto producto) throws SQLException
  Identifica la subclase y actualiza los datos comunes y los atributos propios del tipo, utilizando el ID como condición.
- void eliminar(int id)
  Elimina el producto seleccionado utilizando su ID.

No agregar métodos buscarPorNombre(), buscarPorId() ni filtros de stock en esta versión, porque no se ha solicitado una función de búsqueda o consulta independiente.

Mantener el estilo general del DAO adjunto: imports de modelos y conexión, uso de List/ArrayList, consultas SQL, PreparedStatement, ResultSet para listar y bloques try/catch para manejar errores. Se puede mejorar el cierre seguro de recursos con try-with-resources, sin cambiar la estructura general del ejemplo.

La persistencia debe adaptarse al modelo Tiendas Urbano:
- Producto: id, nombre, precio y stock.
- PrendaSuperior: talla, tipoCuello y tipoManga.
- PrendaExterior: talla, materialExterior y nivelAbrigo.
- PrendaInferior: talla, tipoPrenda, tipoCorte y tipoCintura.

El DAO de referencia actualmente utiliza dos subclases de ejemplo (Electrodomestico y Vestuario). Esas clases y sus atributos no deben conservarse: se reemplazan por las tres subclases de prendas definidas para Tiendas Urbano.

7.3. CONTROLLER

ProductoController:
Responsabilidad: conectar los controles definidos en el FXML con el modelo Producto y el ProductoDao.

La estructura debe basarse en el archivo ProductoController.java adjuntado como referencia. Se espera un controlador JavaFX con campos @FXML, una instancia de ProductoDao y una ObservableList<Producto> que alimente la TableView.

Métodos y estructura esperada, adaptados desde el controlador de referencia:
- initialize()
  Configura el ComboBox con los tres tipos de prendas, enlaza las columnas de la tabla con las propiedades del modelo, configura la columna de tipo mediante instanceof, asigna la ObservableList a la TableView y llama a cargarProductos().
- getProductos()
  Devuelve la ObservableList utilizada por la tabla, si se mantiene este método auxiliar del ejemplo.
- cargarProductos()
  Llama a productoDao.listarTodos(), actualiza la ObservableList y muestra en una etiqueta el resultado de la carga o un mensaje de error.
- guardarProducto()
  Lee los campos comunes y específicos, valida los datos, crea la instancia de PrendaSuperior, PrendaExterior o PrendaInferior según el tipo seleccionado, llama a insertar() y vuelve a cargar la tabla.
- eliminarProducto()
  Obtiene la fila seleccionada, informa si no hay selección, solicita confirmación y llama a eliminar() con el ID del producto. Después actualiza la tabla.
- seleccionarProducto()
  Obtiene la fila seleccionada y carga sus datos en el formulario, incluyendo los atributos propios de la subclase. El ID queda bloqueado durante la edición.
- limpiar()
  Limpia los campos del formulario y restablece el tipo seleccionado.
- actualizarProducto()
  Obtiene el ID y los valores del formulario, crea la subclase correspondiente, llama a actualizar(), limpia el formulario y recarga la tabla.
- mostrarError(String mensaje, Exception e)
  Presenta errores mediante un Alert y actualiza la etiqueta de estado de la interfaz.

No agregar buscarProductos(), filtros, ni lógica de consulta por criterios en esta versión. La carga completa de la tabla mediante cargarProductos() sí se mantiene.

Los nombres de los métodos de eventos deben coincidir exactamente con los onAction definidos en el FXML. La estructura se inspira en el controlador adjunto, pero los campos, tipos y mensajes se adaptan a Tiendas Urbano; no se debe copiar la lógica de Electrodomestico/Vestuario.

7.4. CONEXIÓN A BASE DE DATOS

Conexion:
Responsabilidad: centralizar la creación de conexiones a MySQL u Oracle.

Método recomendado:
- Connection obtenerConexion()

Las credenciales no deben quedar publicadas en repositorios compartidos. Deben utilizarse propiedades o configuración local protegida.

============================================================
8. DISEÑO DE BASE DE DATOS
============================================================

Se recomienda una estructura relacional con una tabla general PRODUCTO y tablas de detalle por subtipo.

Tabla PRODUCTO:
- ID_PRODUCTO: clave primaria.
- NOMBRE.
- PRECIO.
- STOCK.
- TIPO_PRODUCTO: SUPERIOR, EXTERIOR o INFERIOR.

Tabla PRENDA_SUPERIOR:
- ID_PRODUCTO: clave primaria y clave foránea a PRODUCTO.
- TALLA.
- TIPO_CUELLO.
- TIPO_MANGA.

Tabla PRENDA_EXTERIOR:
- ID_PRODUCTO: clave primaria y clave foránea a PRODUCTO.
- TALLA.
- MATERIAL_EXTERIOR.
- NIVEL_ABRIGO.

Tabla PRENDA_INFERIOR:
- ID_PRODUCTO: clave primaria y clave foránea a PRODUCTO.
- TALLA.
- TIPO_PRENDA.
- TIPO_CORTE.
- TIPO_CINTURA.

La tabla PRODUCTO contiene los cuatro atributos comunes definidos en la clase: ID, NOMBRE, PRECIO y STOCK, además del discriminador TIPO_PRODUCTO necesario para identificar la subclase. El discriminador es un dato técnico de persistencia, no un atributo adicional de la clase Producto. Los atributos propios, incluida la talla, se almacenan en la tabla de detalle correspondiente.

La generación del ID debe configurarse según el motor elegido (MySQL u Oracle), ya que la sintaxis de autoincremento, secuencias y generación de claves puede variar.

============================================================
9. FLUJO PRINCIPAL DE USO
============================================================

REGISTRAR:
1. El usuario abre el gestor de productos.
2. Selecciona "Nuevo producto".
3. Selecciona el tipo: superior, exterior o inferior.
4. La interfaz muestra los atributos específicos del tipo.
5. Ingresa los datos comunes y específicos.
6. El sistema valida los campos comunes y específicos, incluida la talla.
7. El sistema crea la instancia de la subclase correspondiente utilizando los datos comunes de Producto.
8. Guarda el producto y sus atributos específicos en la base de datos.
9. Actualiza el listado y muestra confirmación.

CARGAR EL LISTADO:
1. Al iniciar la vista, el controlador solicita al DAO la lista general de productos.
2. La tabla muestra los datos comunes, el tipo y los atributos principales.
3. El usuario selecciona una fila para editarla o eliminarla.

EDITAR:
1. El usuario selecciona una fila.
2. Elige editar.
3. El sistema carga el producto y sus atributos específicos.
4. El ID permanece bloqueado.
5. El usuario modifica los datos permitidos.
6. El sistema valida y actualiza la base de datos.
7. El listado se refresca.

ELIMINAR:
1. El usuario selecciona una fila.
2. Elige eliminar.
3. El sistema solicita confirmación.
4. Si confirma, se elimina el registro respetando las restricciones de integridad.
5. Se actualiza la tabla.

============================================================
10. VALIDACIONES Y MANEJO DE ERRORES
============================================================

La aplicación debe validar:
- Campos obligatorios vacíos.
- Precio no numérico o menor/igual a cero.
- Stock no entero, no numérico o negativo.
- El ID debe ser único y preferentemente generado automáticamente por la base de datos.
- Talla no seleccionada o incompatible con el tipo de prenda.
- Atributos específicos no seleccionados.
- Tipo de producto no seleccionado.

Debe manejar:
- Errores de conversión numérica.
- Errores de conexión a la base de datos.
- Restricciones de clave primaria y clave foránea.
- Fallos durante inserción, actualización o eliminación.

Los mensajes deben ser comprensibles para el usuario y no mostrar trazas técnicas ni credenciales.

============================================================
11. REQUISITOS FUNCIONALES DEL GESTOR
============================================================

RF-01. Registrar productos de cualquiera de los tres tipos.
RF-02. Asignar un identificador único a cada producto.
RF-03. Cargar y mostrar los productos registrados en una tabla para su selección.
RF-04. Editar productos seleccionados sin permitir modificar el ID.
RF-05. Eliminar productos previa confirmación.
RF-06. Mostrar los atributos específicos según el tipo de producto.
RF-07. Persistir los datos en MySQL u Oracle.
RF-08. Recuperar la información guardada al volver a abrir la aplicación.
RF-09. Validar los datos y manejar errores de forma controlada.

============================================================
12. REQUISITOS NO FUNCIONALES Y SEGURIDAD
============================================================

- Interfaz consistente con la identidad visual de Tiendas Urbano.
- Separación de responsabilidades entre modelo, DAO y controlador.
- Uso de consultas parametrizadas (PreparedStatement cuando se utilice JDBC).
- Credenciales de base de datos fuera del código fuente compartido.
- Validación de entradas tanto en la interfaz como en la lógica de negocio.
- Restricciones de integridad y claves primarias en la base de datos.
- Mensajes de error sin exponer información sensible.
- Uso de datos ficticios para las pruebas académicas.
- La información debe persistir después de cerrar la aplicación.

============================================================
13. PRUEBAS DE ACEPTACIÓN
============================================================

Prueba 1: Registrar una prenda superior con talla y atributos válidos. Debe guardarse correctamente.

Prueba 2: Registrar una prenda exterior con talla y atributos válidos. Debe guardarse correctamente.

Prueba 3: Registrar una prenda inferior con talla numérica y atributos válidos. Debe guardarse correctamente.

Prueba 4: Registrar un producto con precio cero o negativo. El sistema debe impedirlo.

Prueba 5: Registrar un producto con stock negativo. El sistema debe impedirlo.

Prueba 6: Cargar la vista principal. La tabla debe mostrar los productos guardados en la base de datos.

Prueba 7: Cambiar el tipo de producto en el formulario. Solo deben mostrarse/habilitarse los campos específicos correspondientes, incluida la talla adecuada.

Prueba 8: Seleccionar un producto. Sus datos comunes y específicos deben cargarse correctamente en el formulario.

Prueba 9: Editar un producto. El ID debe permanecer bloqueado y los cambios deben persistir.

Prueba 10: Eliminar un producto. El sistema debe solicitar confirmación y actualizar la tabla después de la eliminación.


============================================================
14. ARCHIVOS DE REFERENCIA ENTREGADOS POR EL USUARIO
============================================================

Los siguientes archivos adjuntos definen la referencia de estructura que debe respetarse al desarrollar la aplicación:

1. producto-view(3).fxml
   Referencia para la organización de la vista: BorderPane, encabezado, panel lateral de formulario, tabla central, etiqueta de estado y botones de operaciones. La futura vista Tiendas Urbano debe ser más sofisticada, pero conservar una distribución y un flujo de uso equivalentes. No crear esta vista hasta que el usuario lo solicite.

2. ProductoDao.java
   Referencia para la organización del DAO: clase ProductoDao, método listarTodos(), reconstrucción de subclases según un discriminador de tipo, inserción y actualización con instanceof, y eliminación por ID. Adaptar las subclases de ejemplo Electrodomestico/Vestuario a PrendaSuperior/PrendaExterior/PrendaInferior. Mantener el patrón de operaciones del ejemplo, sin añadir búsquedas no solicitadas.

3. ProductoController.java
   Referencia para la organización del controlador: atributos @FXML, ProductoDao, ObservableList, initialize(), cargarProductos(), guardarProducto(), eliminarProducto(), seleccionarProducto(), limpiar(), actualizarProducto() y mostrarError(). Adaptar los controles, campos y subclases a Tiendas Urbano. Los nombres definitivos de los manejadores deben coincidir con el FXML que se construya posteriormente.

ALCANCE FUNCIONAL ACORDADO:
- Operaciones de gestión: registrar, listar para mostrar/seleccionar, actualizar y eliminar.
- No implementar búsqueda por criterios ni consultas independientes de inventario.
- No se requiere obtenerEstado() ni clasificación de stock.
- El stock se almacena y se muestra como cantidad numérica.
- No construir ni entregar todavía una nueva vista FXML.
