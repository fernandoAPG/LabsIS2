public class Tesla extends VehiculoElectrico {
    private boolean autopilot;

    public Tesla (String marca, String modelo, int anio, double precio, double capacidadBateria, double autonomia, boolean autopilot) {
        super(marca, modelo, anio, precio, capacidadBateria, autonomia);
        this.autopilot = autopilot;
    }
    public boolean isAutopilot() {
        return autopilot;
    }
    public void setAutopilot(boolean autopilot) {
        this.autopilot = autopilot;
    }
    public void activarAutopilot() {
        if (autopilot) {
            System.out.println("Autopilot activado.");
        } else {
            System.out.println("Este vehículo no cuenta con Autopilot.");
        }
    }
}
