# Inventario CQRS

Un sistema de gestión de inventario implementado con la arquitectura **CQRS (Command Query Responsibility Segregation)** usando Spring Boot y Java 21.

---

## 📋 Descripción del Proyecto

Este proyecto implementa un sistema de inventario que separa las operaciones de escritura (Commands) de las operaciones de lectura (Queries), siguiendo el patrón CQRS. El sistema permite:

- **Agregar productos** al inventario
- **Actualizar stock** de productos
- **Eliminar productos** del catálogo
- **Consultar productos** por ID
- **Listar todos los productos** disponibles

---

## 🏗️ Arquitectura CQRS

La arquitectura está organizada en dos caminos claramente separados:

```
┌─────────────────────────────────────────────────────────────────────┐
│                        LADO DEL CLIENTE (REST API)                  │
└────────────┬──────────────────────────┬──────────────────────────────┘
             │                          │
      ┌──────▼──────┐            ┌──────▼──────┐
      │  COMMANDS   │            │   QUERIES   │
      │ (Escritura) │            │   (Lectura) │
      └──────┬──────┘            └──────┬──────┘
             │                          │
      ┌──────▼────────────────────┐     │
      │   COMMAND HANDLERS        │     │
      │ ┌─────────────────────┐   │     │
      │ │ AgregarProducto    │   │     │
      │ │ ActualizarStock    │   │     │
      │ │ EliminarProducto   │   │     │
      │ └─────────────────────┘   │     │
      └──────┬────────────────────┘     │
             │                          │
      ┌──────▼──────────────────┐  ┌────▼──────────────────┐
      │   WRITE REPOSITORY      │  │ QUERY HANDLERS       │
      │ (ProductoWriteRepository)  │ (Lectura de datos)   │
      └──────┬──────────────────┘  └────┬──────────────────┘
             │                          │
      ┌──────▼──────────────────┐  ┌────▼──────────────────┐
      │   BASE DE DATOS (H2)    │  │  READ REPOSITORY     │
      │ (Persistencia)          │  │ (ProductoReadRepository)
      └─────────────────────────┘  └────┬──────────────────┘
                                         │
                                    ┌────▼──────────────────┐
                                    │  ProductoView MODEL  │
                                    │  (Datos optimizados  │
                                    │   para lectura)      │
                                    └──────────────────────┘
```

### Flujo CQRS Detallado

#### 📝 Lado de Escritura (Commands)
```
ProductoController (POST/PUT/DELETE)
         ↓
   AgregarProductoCommand / ActualizarStockCommand / EliminarProductoCommand
         ↓
   Command Handler (Procesa la lógica)
         ↓
   Domain Model (Producto - Entidad de Dominio)
         ↓
   Write Repository
         ↓
   Base de Datos (Persistencia)
```

#### 🔍 Lado de Lectura (Queries)
```
ProductoController (GET)
         ↓
   BuscarProductoQuery / ListarProductosQuery
         ↓
   Query Handler (Recupera datos optimizados)
         ↓
   Read Repository
         ↓
   ProductoView (Modelo optimizado para lectura)
         ↓
   Respuesta al Cliente
```

---

## 📁 Estructura del Proyecto

```
src/main/java/com/example/inventariocqrs/
│
├── InventariocqrsApplication.java          # Punto de entrada de la aplicación
│
├── adapter/
│   └── web/
│       ├── ProductoController.java         # Controlador REST
│       └── GlobalExceptionHandler.java     # Manejador de excepciones
│
├── command/                                 # Lado de ESCRITURA
│   ├── AgregarProductoCommand.java
│   ├── ActualizarStockCommand.java
│   ├── EliminarProductoCommand.java
│   ├── handler/
│   │   ├── AgregarProductoHandler.java
│   │   ├── ActualizarStockHandler.java
│   │   └── EliminarProductoHandler.java
│   └── repository/
│       └── ProductoWriteRepository.java    # Repositorio de escritura
│
├── query/                                   # Lado de LECTURA
│   ├── BuscarProductoQuery.java
│   ├── ListarProductosQuery.java
│   ├── handler/
│   │   ├── BuscarProductoQueryHandler.java
│   │   └── ListarProductosQueryHandler.java
│   ├── model/
│   │   └── ProductoView.java               # Modelo optimizado para lectura
│   └── repository/
│       └── ProductoReadRepository.java     # Repositorio de lectura
│
└── domain/                                  # Modelo de Dominio
    ├── Producto.java                       # Entidad de dominio
    ├── ProductoId.java                     # Value Object
    └── StockInsuficienteException.java     # Excepción de negocio
```

---

## 🚀 Instrucciones de Ejecución

### Requisitos Previos

- **Java 21** o superior
- **Maven 3.6+** (incluido en el proyecto con `mvnw`)

### 1️⃣ Construcción del Proyecto

**En Windows (PowerShell/CMD):**
```bash
mvnw.cmd clean install
```

**En Linux/Mac:**
```bash
./mvnw clean install
```

### 2️⃣ Ejecutar la Aplicación

**En Windows:**
```bash
mvnw.cmd spring-boot:run
```

**En Linux/Mac:**
```bash
./mvnw spring-boot:run
```

O compilar y ejecutar directamente:

```bash
mvnw.cmd clean package
java -jar target/inventariocqrs-0.0.1-SNAPSHOT.jar
```

La aplicación iniciará en: **http://localhost:8080**

## Evidencias de ejecución

![alt text](<Captura de pantalla 2026-04-30 183927.png>)
![alt text](<Captura de pantalla 2026-04-30 184032.png>)