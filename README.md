# SistemaTransaccional2

## Descripción
Este proyecto en Java simula transacciones concurrentes sobre una base de datos MySQL.  
Se demuestra el uso de **commit**, **rollback** y técnicas de aislamiento de transacciones.

## Requisitos
- Java 24 o superior
- NetBeans
- MySQL (ej. XAMPP)
- Driver JDBC: mysql-connector-j-9.5.0.jar

## Base de datos
1. Crear la base de datos `banco2` importando el archivo `banco2.sql` desde phpMyAdmin.
2. Usuario: `javauser`  
   Contraseña: `12345`  
   Asegúrate de que tenga permisos sobre `banco2`:

```sql
GRANT ALL PRIVILEGES ON banco2.* TO 'javauser'@'localhost';
FLUSH PRIVILEGES;
