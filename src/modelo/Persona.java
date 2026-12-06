package modelo;

import excepciones.DniInvalidoException;
import java.util.regex.Pattern;

public abstract class Persona {
    private static final Pattern FORMATO_TEXTO = Pattern.compile(
            "\\p{L}[\\p{L}\\p{M}]*(?:[ '’-]\\p{L}[\\p{L}\\p{M}]*)*");
    private String dni;
    private String nombres;
    private String apellidos;

    public Persona(String dni, String nombres, String apellidos) throws DniInvalidoException {
        setDni(dni);
        setNombres(nombres);
        setApellidos(apellidos);
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) throws DniInvalidoException {
        if (dni == null || !dni.matches("\\d{8}")) {
            throw new DniInvalidoException("El DNI debe contener exactamente 8 dígitos numéricos.");
        }
        this.dni = dni;
    }

    public String getDniEnmascarado() {
        return "****" + dni.substring(4);
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = validarNombres(nombres);
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = validarApellidos(apellidos);
    }

    public static String validarNombres(String nombres) {
        String valor = nombres == null ? "" : nombres.strip();
        String sinTratamiento = valor.replaceFirst("(?i)^Dra?\\. +", "");
        validarTexto(sinTratamiento, "Los nombres");
        return valor;
    }

    public static String validarApellidos(String apellidos) {
        return validarTexto(apellidos, "Los apellidos");
    }

    protected static String validarTexto(String texto, String campo) {
        String valor = texto == null ? "" : texto.strip();
        if (!FORMATO_TEXTO.matcher(valor).matches()) {
            throw new IllegalArgumentException(campo + ": ingrese un valor válido y revise la ortografía.");
        }
        return valor;
    }

    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }

    public abstract String obtenerRol();
}