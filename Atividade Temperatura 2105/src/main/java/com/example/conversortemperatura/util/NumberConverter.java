package com.example.conversortemperatura.util;

public final class NumberConverter {

    private NumberConverter() {
    }

    public static Double convertToDouble(String valor) {
        if (valor == null) {
            return 0D;
        }

        String valorCorrigido = valor.replaceAll(",", ".");

        if (isNumeric(valorCorrigido)) {
            return Double.parseDouble(valorCorrigido);
        }

        return 0D;
    }

    public static boolean isNumeric(String valor) {
        if (valor == null) {
            return false;
        }

        String valorCorrigido = valor.replaceAll(",", ".");
        return valorCorrigido.matches("[-+]?[0-9]*\\.?[0-9]+");
    }
}
