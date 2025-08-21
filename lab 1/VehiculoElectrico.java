public abstract  class VehiculoElectrico extends Vehiculo {
    protected double capacidadBateria;
    protected double autonomia;

    public VehiculoElectrico(String marca, String modelo, int anio, double precio, double capacidadBateria, double autonomia) {
        super(marca, modelo, anio, precio);
        this.capacidadBateria = capacidadBateria;
        this.autonomia = autonomia;
    }
    public double getCapacidadBateria() {
        return capacidadBateria;
    }
    public double getAutonomia() {
        return autonomia;
    }
    public void setCapacidadBateria(double capacidadBateria) {
        this.capacidadBateria = capacidadBateria;
    }
    public void setAutonomia(double autonomia) {
        this.autonomia = autonomia;
    }
    public void cargarBateria(double cantidad) {
        if (cantidad > 0 && cantidad <= capacidadBateria) {
            System.out.println("Cargando batería con " + cantidad + " kWh.");
        } else {
            System.out.println("Cantidad de carga inválida.");
        }
    }
    public void modoEcoActivar() {
        System.out.println("Modo Eco activado. Aumentando la eficiencia energética.");
    }
    public void calcularEficiencia() {
        double eficiencia = autonomia / capacidadBateria;
        System.out.println("Eficiencia del vehículo eléctrico: " + eficiencia + " km/kWh.");
    }
}
