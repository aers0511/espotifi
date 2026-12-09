package com.bda.validation;

import java.util.Date;
import java.util.regex.Pattern;

public final class Validaciones {

    private static final Pattern CORREO = Pattern.compile("^[A-Z0-9._%+-]+@[A-Z0-9.-]+\\.[A-Z]{2,}$", Pattern.CASE_INSENSITIVE);

    private Validaciones() {
    }

    public static String requerido(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo " + campo + " es obligatorio.");
        }
        return valor.trim();
    }

    public static String correo(String valor) {
        String correo = requerido(valor, "correo");
        if (!CORREO.matcher(correo).matches()) {
            throw new IllegalArgumentException("El correo no tiene un formato válido.");
        }
        return correo.toLowerCase(java.util.Locale.ROOT);
    }

    public static void longitud(String valor, String campo, int minimo, int maximo) {
        requerido(valor, campo);
        if (valor.trim().length() < minimo || valor.trim().length() > maximo) {
            throw new IllegalArgumentException("El campo " + campo + " debe tener entre " + minimo + " y " + maximo + " caracteres.");
        }
    }

    public static String normalizarGenero(String genero) {
        return requerido(genero, "género");
    }

    public static void idMongo(String id) {
        if (id == null || !org.bson.types.ObjectId.isValid(id)) {
            throw new IllegalArgumentException("El identificador no es válido.");
        }
    }

    public static void rangoFechas(Date desde, Date hasta) {
        if (desde != null && hasta != null && desde.after(hasta)) {
            throw new IllegalArgumentException("La fecha inicial no puede ser posterior a la fecha final.");
        }
    }

    public static void fechaNoFutura(Date fecha, String campo) {
        if (fecha != null && fecha.after(new Date())) {
            throw new IllegalArgumentException("La fecha de " + campo + " no puede ser futura.");
        }
    }
}
