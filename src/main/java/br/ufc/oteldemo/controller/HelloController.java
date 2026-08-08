package br.ufc.oteldemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import io.opentelemetry.api.GlobalOpenTelemetry;
import io.opentelemetry.api.trace.Span;
import io.opentelemetry.api.trace.Tracer;
import io.opentelemetry.context.Scope;

@RestController
public class HelloController {

    private final Tracer tracer =
            GlobalOpenTelemetry.getTracer("otel-demo");

    @GetMapping("/hello")
    public String hello() throws InterruptedException {

        Span span = tracer.spanBuilder("processamento.manual").startSpan();

        try (Scope scope = span.makeCurrent()) {

            Thread.sleep(1000);

            return "Olá OpenTelemetry!";
        } finally {
            span.end();
        }

    }
}
