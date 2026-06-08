# Taller RabbitMQ + Apache Camel

## Integrantes

* Jossue Ayala
* Daniela Mora
* Juliana Sosa
* Diego Vega
* Priscila Zúniga

## Descripción

Implementación de una solución de integración utilizando Apache Camel y RabbitMQ aplicando los patrones:

* Point-to-Point
* Publish/Subscribe
* Invalid Message

La solución simula el procesamiento de órdenes mediante mensajes de facturación y eventos de negocio.

---

## Tecnologías utilizadas

* Java 17
* Spring Boot
* Apache Camel
* RabbitMQ
* Docker
* Maven

---

## Estructura de la solución

### Point-to-Point

* billing.queue
* billing-service

Permite que cada mensaje de facturación sea consumido por una sola instancia.

### Publish/Subscribe

* orders.exchange
* notification.queue
* analytics.queue

Permite distribuir un mismo evento a múltiples consumidores.

### Invalid Message

* invalid-message.queue

Permite almacenar mensajes inválidos para su posterior análisis.

---

## Ejecución de RabbitMQ

Desde la raíz del proyecto ejecutar:

```bash
docker compose up -d
```

Verificar que el contenedor se encuentre activo:

```bash
docker ps
```

Acceder al panel de RabbitMQ:

```text
http://localhost:15672
```

Credenciales:

Usuario: guest

Contraseña: guest

---

## Ejecución de la aplicación

Ingresar al proyecto:

```bash
cd orders-integration
```

Compilar:

```bash
mvn clean compile
```

Ejecutar:

```bash
mvn spring-boot:run
```

---

## Evidencias

Las evidencias solicitadas se encuentran en la carpeta:

```text
evidencias/
```

Incluyen:

* Exchanges y queues creadas.
* Publicación de mensajes.
* Consumo por billing-service.
* Consumo por notification-service.
* Consumo por analytics-service.
* Manejo de mensajes inválidos.
* Diagrama de arquitectura.
