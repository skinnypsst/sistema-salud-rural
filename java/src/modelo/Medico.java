package modelo;

import excepciones.DniInvalidoException;
import java.util.List;

public class Medico extends Persona {
    public static final List<String> ESPECIALIDADES = List.of(
            "Medicina General", "Pediatría", "Cardiología", "Ginecología",
            "Dermatología", "Traumatología");

    private String especialidad;

    public Medico(String dni, String nombres, String apellidos, String especialidad) throws DniInvalidoException {
        super(dni, nombres, apellidos);
        setEspecialidad(especialidad);
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        String valor = especialidad == null ? "" : especialidad.strip();
        this.especialidad = ESPECIALIDADES.stream()
                .filter(opcion -> opcion.equalsIgnoreCase(valor))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Especialidad inválida. Opciones: " + String.join(", ", ESPECIALIDADES) + "."));
    }

    @Override
    public String obtenerRol() {
        return "Médico Especialista en " + especialidad;
    }
}