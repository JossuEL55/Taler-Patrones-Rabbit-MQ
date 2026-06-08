package com.taller.orders;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class OrderRoutes extends RouteBuilder {

    @Override
    public void configure() {

        from("timer:billingTimer?repeatCount=1")
    .routeId("ruta-envio-facturacion")
    .setBody(constant("""
        {
          "messageId": "msg-001",
          "messageType": "GenerarFactura",
          "orderId": "ORD-1001",
          "customerId": "CLI-2001",
          "total": 59.90
        }
        """))
    .log("Enviando Command Message a billing.queue: ${body}")
    .choice()
        .when(simple("${body} contains 'orderId'"))
            .to("spring-rabbitmq:amq.direct?exchangeType=direct&routingKey=billing.queue")
        .otherwise()
            .log("MENSAJE INVALIDO ENVIADO A invalid-message.queue")
            .to("spring-rabbitmq:amq.direct?exchangeType=direct&routingKey=invalid-message.queue")
    .end();

        from("timer:eventTimer?repeatCount=1")
            .routeId("ruta-publicacion-evento")
            .setBody(constant("""
                {
                  "eventId": "evt-001",
                  "eventType": "PedidoCreado",
                  "occurredAt": "2026-06-07T18:30:00Z",
                  "source": "orders-api",
                  "payload": {
                    "orderId": "ORD-1001",
                    "customerId": "CLI-2001",
                    "total": 59.90
                  }
                }
                """))
            .log("Publicando Event Message en orders.exchange: ${body}")
            .to("spring-rabbitmq:orders.exchange?exchangeType=fanout");

            from("spring-rabbitmq:amq.direct?queues=billing.queue")
    .routeId("billing-service")
    .log("BILLING-SERVICE procesó: ${body}");

from("spring-rabbitmq:orders.exchange?queues=notification.queue&exchangeType=fanout")
    .routeId("notification-service")
    .log("NOTIFICATION-SERVICE recibió: ${body}");

from("spring-rabbitmq:orders.exchange?queues=analytics.queue&exchangeType=fanout")
    .routeId("analytics-service")
    .log("ANALYTICS-SERVICE recibió: ${body}");
    }
    
}