



## Descripción

GameX es una aplicación de consola desarrollada en Java que permite gestionar un sistema de alquiler de videojuegos.
Incluye CRUD de juegos, clientes y alquileres, con conexión a MySQL mediante JDBC.

---

## Tecnologías

* Java 21
* JDBC
* MySQL 8
* Docker + Docker Compose
* Adminer

---

## Puesta en marcha

### 1. Iniciar servicios Docker

Desde el directorio del proyecto:

```
docker compose up -d
```

MySQL estará disponible en el puerto **3307**
Adminer en el puerto **8081**

---

### 2. Acceder a Adminer

URL:

```
http://localhost:8081
```

Credenciales:

* Sistema: MySQL
* Servidor: db
* Usuario: dam
* Contraseña: dam
* Base de datos: gamex

---

### 3. Ejecutar la aplicación

Abrir el proyecto en IntelliJ IDEA.
Ejecutar el archivo:

```
Main.java
```

Aparecerá un menú con todas las opciones de gestión:

* CRUD de juegos
* CRUD de clientes
* Registro de alquiler
* Registro de devolución

---

## Base de Datos

Tablas principales:

**cliente**

```
id_cliente (PK)
nombre
email
telefono
alquileres_semanales
```

**juego**

```
id_juego (PK)
titulo
plataforma
genero
disponible
```

**alquiler**

```
id_alquiler (PK)
id_cliente (FK)
id_juego (FK)
fecha_alquiler
fecha_limite
fecha_devolucion
costo_retraso
```

---

## Dependencias JDBC

El conector está incluido en:

```
/lib/mysql-connector-j-9.5.0.jar
```

---

## Apagar servicios

Para detener la base de datos:

```
docker compose down
```

---

