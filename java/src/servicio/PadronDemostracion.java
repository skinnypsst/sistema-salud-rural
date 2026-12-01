package servicio;

import java.util.Map;

public record PadronDemostracion(String nombres, String apellidos) {
    private static final Map<String, PadronDemostracion> PERSONAS = Map.of(
            "99999991", new PadronDemostracion("María-José", "De la Cruz"),
            "99999992", new PadronDemostracion("Carlos", "Muñoz"),
            "10293847", new PadronDemostracion("Dr. Jorge", "Salazar Castillo"),
            "20458912", new PadronDemostracion("Dra. Carmen", "Quispe Vargas"));

    public static PadronDemostracion buscar(String dni) {
        PadronDemostracion persona = PERSONAS.get(dni);
        if (persona == null) {
            throw new IllegalArgumentException("El DNI no figura en el padrón de demostración.");
        }
        return persona;
    }

    public String validarNombres(String valor) {
        return validarCoincidencia(valor, nombres, "Los nombres");
    }

    public String validarApellidos(String valor) {
        return validarCoincidencia(valor, apellidos, "Los apellidos");
    }

    private static String validarCoincidencia(String valor, String esperado, String campo) {
        if (valor == null || !esperado.equalsIgnoreCase(valor.strip())) {
            throw new IllegalArgumentException(campo + " no coinciden con el DNI del padrón de demostración.");
        }
        return esperado;
    }
}
