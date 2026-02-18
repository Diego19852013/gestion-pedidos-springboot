# Sistema de Gestión de Pedidos - Spring Boot

Proyecto backend desarrollado con Spring Boot que permite gestionar productos y pedidos.

## 🚀 Tecnologías usadas

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman (pruebas)

## 📌 Funcionalidades

- Crear productos
- Listar productos
- Crear pedidos con múltiples detalles
- Cálculo automático del total del pedido
- Validaciones con Jakarta Validation
- Relación OneToMany entre Pedido y Detalle

## 🧠 Arquitectura

El proyecto está estructurado en capas:

- Controller
- Service
- Repository
- Entity
- DTO

## 📂 Endpoints principales

### Crear producto
POST /api/productos

### Listar productos
GET /api/productos

### Crear pedido
POST /api/pedidos

## 📸 Ejemplo de respuesta

```json
{
    "cliente": "Diego",
    "total": 7000.0
}
