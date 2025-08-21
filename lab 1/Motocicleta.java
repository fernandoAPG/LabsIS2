public class Motocicleta extends Vehiculo {
    private int cilindrada;
    private boolean tieneSidecar;

    public Motocicleta(String marca, String modelo, int anio, double precio, int cilindrada, boolean tieneSidecar) {
        super(marca, modelo, anio, precio);
        this.cilindrada = cilindrada;
        this.tieneSidecar = tieneSidecar;
    }
    public int getCilindrada() {
        return cilindrada;
    }
    public boolean isTieneSidecar() {
        return tieneSidecar;
    }
    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }
    public void setTieneSidecar(boolean tieneSidecar) {
        this.tieneSidecar = tieneSidecar;
    }
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Cilindrada: " + cilindrada + "cc");
        System.out.println("Tiene sidecar: " + (tieneSidecar ? "Sí" : "No"));
    }
    public void hacerCaballito() {
        System.out.println("¡Haciendo caballito!");
    }
}