# 🏪 SIVBO API - Sistema de Inventario y Punto de Venta

> Backend robusto y escalable para la gestión de inventarios y transacciones de punto de venta (POS), desarrollado con principios de Arquitectura Limpia e Integridad Transaccional.

Este proyecto representa el núcleo de **SIVBO**, garantizando que las operaciones comerciales se ejecuten bajo estrictos estándares de seguridad, rendimiento y coherencia de datos.

---

## 🚀 Características Principales

* **Control de Inventario Automatizado:** Sincronización de stock en tiempo real delegada a la base de datos mediante Triggers SQL, evitando condiciones de carrera.
* **Transacciones ACID (POS):** Procesamiento de ventas con validación temprana (*Fail-Fast*) y Rollback automático mediante `@Transactional` de Spring Boot.
* **Seguridad de Nivel Empresarial:** * Arquitectura *Stateless* (sin estado).
  * Encriptación unidireccional de contraseñas con **BCrypt**.
  * Autenticación y autorización basada en **JSON Web Tokens (JWT)**.
* **Arquitectura Multicapa:** Separación clara entre Dominio, Repositorios, Servicios y Controladores para máxima escalabilidad y facilidad de pruebas.

---

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 17
* **Framework Principal:** Spring Boot 3.x
* **Seguridad:** Spring Security + Auth0 JWT
* **Persistencia:** Spring Data JPA + Hibernate
* **Base de Datos:** MySQL 8.0
* **Herramientas Adicionales:** Lombok, Maven, HikariCP

---

## ⚙️ Instalación y Configuración Local

Si deseas ejecutar este proyecto en tu entorno local, sigue estos pasos:

### 1. Clonar el repositorio

 * **Bash:**
```
git clone [https://github.com/obed-vile/SIVBO.git](https://github.com/obed-vile/SIVBO.git)
cd SIVBO/api
```

### 2. Configurar las Variables de Entorno y Conexión
Abre y edita el archivo src/main/resources/application.yaml para establecer las credenciales de tu servidor de base de datos local:

* **YAML:**
```
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/sivbo_db?useSSL=false&serverTimezone=UTC
    username: tu_usuario_mysql
    password: tu_contraseña_mysql
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: true

api:
  security:
    secret: ${JWT_SECRET:clave_secreta_provisional_de_firma_muy_larga_y_segura_12345}
```
### 3. Ejecutar la Aplicación
Compila y levanta el servidor embebido Tomcat mediante Maven:

* **Bash:**
```
mvn spring-boot:run
```
* El servicio se inicializará automáticamente en el puerto 8080 (http://localhost:8080/).

## 📖 Catálogo de Endpoints de Producción
### 🔐 1. Módulo de Seguridad y Accesos
#### A. Registro Público de Usuarios

* URL: 
```
/api/v1/usuarios
```
* Método: 
```
POST
```

* Payload (JSON):
```
{
  "username": "nombre_usuario",
  "password": "clave_en_texto_plano",
  "idRol": 1
}
```

* Acción: Spring Boot procesa el texto plano de la contraseña, genera el hash con BCrypt y guarda los datos de forma encriptada en MySQL.

#### B. Autenticación y Emisión de Llave (Login)
* URL: 
```
/api/v1/auth/login
```
* Método: 
```
POST
```

* Payload (JSON):
```
{
  "username": "nombre_usuario",
  "password": "clave_en_texto_plano"
}
```
* Respuesta Exitosa: Retorna la cadena plana del Token JWT (vigencia de 2 horas).

### 🛒 2. Módulo Comercial y Transaccional (POS)
Registro de Ventas en Caja

* URL: 
```
/api/v1/ventas
```
* Método: 
```
POST
```
* Cabecera Requerida: 
```
Authorization: Bearer <TU_TOKEN_JWT>
```
* Payload (JSON):
```
{
  "idUsuario": 2,
  "comprobante": "B001-00000001",
  "items": [
    {
      "idProducto": 1,
      "cantidad": 3
    }
  ]
}
```

* Comportamiento Seguro: El SecurityFilter valida el token, procesa la autorización del cajero y el servicio realiza el cálculo financiero. De haber stock suficiente, el Trigger SQL en la base de datos deduce automáticamente las unidades vendidas de la tabla de productos.

## 🔒 Reglas de Automatización de Datos (SQL Triggers)
Para resguardar el inventario de inconsistencias lógicas en ambientes concurrentes, se utiliza un disparador nativo en la base de datos:
* **SQL**
```
CREATE TRIGGER TRG_RESTAR_STOCK_VENTA 
AFTER INSERT ON detalle_ventas 
FOR EACH ROW 
BEGIN
    UPDATE productos 
    SET stock = stock - NEW.cantidad 
    WHERE id_producto = NEW.id_producto;
END;
```
