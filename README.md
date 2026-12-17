# FrutaPack - Sistema de Gestión de Recepción y Packing

Proyecto desarrollado para la Evaluación Final Transversal (EFT) de Programación Orientada a Objetos con integración a Base de Datos Relacional (MySQL 8) e interfaz gráfica en JavaFX.

## Integrantes
* Angel Nieto (Commits 1 - 5)
* Cristobal Hueiquil (Commits 6 - 10)

## Funcionalidades Principales
1. **Gestión de Lotes de Fruta:**
    * Registro polimórfico de lotes de **Manzana**, **Pera** y **Cereza** con atributos específicos por especie.
    * Flujo de estados (`RECEPCIONADO` $\rightarrow$ `EN_PACKING` $\rightarrow$ `FRIGORIFICO` $\rightarrow$ `DESPACHADO`).
    * Validación de requisitos fitosanitarios (Certificado SAG, peso mínimo, firmeza, grados Brix y calibre) antes de autorizar despacho.
    * Cálculo automático de costos de packing, generación de etiqueta de despacho y filtrado por estado.
2. **Empresas Productoras (Agricultores):**
    * Registro y consulta de empresas agrícolas proveedoras (datos inmutables tras el registro).
3. **Gestión de Personal y Jefatura:**
    * Registro de empleados (`Operario` / `Jefe de Packing`).
    * Edición exclusiva de cargo con regla de negocio de jefe único: al ascender a un empleado a **Jefe de Packing**, el jefe anterior es degradado automáticamente a **Operario**.

## Estructura del Proyecto
* `cl.empresa.frutapackett.model`: Clases de dominio (`LoteFruta`, `Manzana`, `Pera`, `Cereza`, `Agricultor`, `Empleado`) e interfaces (`Exportable`, `EstadoLote`).
* `cl.empresa.frutapackett.conexiones`: Clase `ConexionBD` para conexión JDBC con MySQL.
* `cl.empresa.frutapackett.dao`: Clases de acceso a datos con `PreparedStatement` (`LoteFrutaDAO`, `AgricultorDAO`, `EmpleadoDAO`).
* `cl.empresa.frutapackett.controller`: Controlador JavaFX (`Controller`).
* `frutapack_mysql.sql`: Script SQL normalizado en 3FN con datos de prueba.

## Requisitos y Ejecución
1. Tener instalado **Java 17+**, **Maven** y **MySQL 8**.
2. Ejecutar el script `frutapack_mysql.sql` en MySQL para crear la base de datos `frutapack` y cargar los datos iniciales.
3. Verificar usuario y contraseña en `ConexionBD.java` (por defecto usuario `root` y contraseña vacía `""`).
4. Ejecutar la clase `HelloApplication.java` desde IntelliJ IDEA.