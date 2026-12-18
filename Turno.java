public class Turno {
    private int numero;
    private String paciente;
    private String especialidad;
    private String estado;

    public Turno(int numero, String paciente, String especialidad) {
        this.numero = numero;
        this.paciente = paciente;
        this.especialidad = especialidad;
        this.estado = "Pendiente";
    }

    public int getNumero() {
        return numero;
    }

    public String getPaciente() {
        return paciente;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Turno #" + numero + " | " + paciente + " | " + especialidad + " | " + estado;
    }
}