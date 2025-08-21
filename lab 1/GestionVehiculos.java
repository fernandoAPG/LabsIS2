public class GestionVehiculos {
    public static void main(String[] args) {
        Vehiculo v1 = new Vehiculo("Toyota", "Corolla", 2020, 20000);
        v1.mostrarInfo();
        v1.encender();

        Auto a1 = new Auto("Honda", "Civic", 2021, 22000, 4, "Automático");
        a1.mostrarInfo();
        a1.activarAireAcondicionado();
        a1.encender();

        Motocicleta m1 = new Motocicleta("Yamaha", "MT-07", 2019, 7500, 689, false);
        m1.mostrarInfo();
        m1.hacerCaballito();

        Tesla t1 = new Tesla("Tesla", "Model 3", 2022, 35000, 75, 500, true);
        t1.mostrarInfo();
        t1.cargarBateria(50);
        t1.modoEcoActivar();
        t1.calcularEficiencia();
        t1.activarAutopilot();
    }
}
