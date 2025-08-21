public class Auto extends Vehiculo {
    private int numeroPuertas;
    private String tipoTransmision;

    public Auto(String marca, String modelo, int anio, double precio, int numeroPuertas, String tipoTransmision) {
        super(marca, modelo, anio, precio);
        this.numeroPuertas = numeroPuertas;
        this.tipoTransmision = tipoTransmision;
    }
    public int getNumeroPuertas() {
        return numeroPuertas;
    }
    public String getTipoTransmision() {
        return tipoTransmision;
    }
    public void setNumeroPuertas(int numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }
    public void setTipoTransmision(String tipoTransmision) {
        this.tipoTransmision = tipoTransmision;
    }
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Número de puertas: " + numeroPuertas);
        System.out.println("Tipo de transmisión: " + tipoTransmision);
    }
    public void activarAireAcondicionado() {
        System.out.println("Aire acondicionado activado.");
    }
}
