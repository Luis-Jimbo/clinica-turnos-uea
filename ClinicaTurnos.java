public class ClinicaTurnos {
    private Turno[] turnos;
    private int contador;

    public ClinicaTurnos(int capacidad) {
        this.turnos = new Turno[capacidad];
        this.contador = 0;
    }

    public boolean agregarTurno(String paciente, String especialidad) {
        if (contador >= turnos.length) {
            return false;
        }
        turnos[contador] = new Turno(contador + 1, paciente, especialidad);
        contador++;
        return true;
    }

    public boolean atenderSiguiente() {
        for (int i = 0; i < contador; i++) {
            if ("Pendiente".equalsIgnoreCase(turnos[i].getEstado())) {
                turnos[i].setEstado("Atendido");
                return true;
            }
        }
        return false;
    }

    public void mostrarTurnos() {
        if (contador == 0) {
            System.out.println("No hay turnos registrados.");
            return;
        }
        for (int i = 0; i < contador; i++) {
            System.out.println(turnos[i]);
        }
    }
}