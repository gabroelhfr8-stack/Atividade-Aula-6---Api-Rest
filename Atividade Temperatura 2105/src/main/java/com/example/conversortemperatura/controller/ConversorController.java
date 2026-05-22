package com.example.conversortemperatura.controller;

import com.example.conversortemperatura.domain.TemperatureOperator;
import com.example.conversortemperatura.exception.UnsupportedTemperatureTargetException;
import com.example.conversortemperatura.util.NumberConverter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/conversor")
public class ConversorController {

    private final TemperatureOperator temperatureOperator = new TemperatureOperator();

    @GetMapping("/celsiusParaKelvin/{valor}")
    public Double celsiusParaKelvin(@PathVariable String valor) {
        Double temperatura = converterValor(valor);
        return temperatureOperator.celsiusParaKelvin(temperatura);
    }

    @GetMapping("/celsiusParaFahrenheit/{valor}")
    public Double celsiusParaFahrenheit(@PathVariable String valor) {
        Double temperatura = converterValor(valor);
        return temperatureOperator.celsiusParaFahrenheit(temperatura);
    }

    @GetMapping("/kelvinParaCelsius/{valor}")
    public Double kelvinParaCelsius(@PathVariable String valor) {
        Double temperatura = converterValor(valor);
        return temperatureOperator.kelvinParaCelsius(temperatura);
    }

    @GetMapping("/kelvinParaFahrenheit/{valor}")
    public Double kelvinParaFahrenheit(@PathVariable String valor) {
        Double temperatura = converterValor(valor);
        return temperatureOperator.kelvinParaFahrenheit(temperatura);
    }

    @GetMapping("/fahrenheitParaCelsius/{valor}")
    public Double fahrenheitParaCelsius(@PathVariable String valor) {
        Double temperatura = converterValor(valor);
        return temperatureOperator.fahrenheitParaCelsius(temperatura);
    }

    @GetMapping("/fahrenheitParaKelvin/{valor}")
    public Double fahrenheitParaKelvin(@PathVariable String valor) {
        Double temperatura = converterValor(valor);
        return temperatureOperator.fahrenheitParaKelvin(temperatura);
    }

    private Double converterValor(String valor) {
        if (!NumberConverter.isNumeric(valor)) {
            throw new UnsupportedTemperatureTargetException("Valor informado nao e numerico: " + valor);
        }

        return NumberConverter.convertToDouble(valor);
    }
}
