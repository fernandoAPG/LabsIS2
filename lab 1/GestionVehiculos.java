import java.util.ArrayList;

public class GestionVehiculos {
    public static void main(String[] args) {
        ArrayList<Vehiculo> vehiculos = new ArrayList<>();

        vehiculos.add(new Auto("Toyota", "Corolla", 2020, 15000, 4, "Automática"));
        vehiculos.add(new Motocicleta("Yamaha", "MT-07", 2022, 9000, 689, false));
        vehiculos.add(new Tesla("Tesla", "Model 3", 2023, 40000, 75, 500, true));

        for (Vehiculo v : vehiculos) {
            v.mostrarInfo();
            v.encender();
            System.out.println("----------------------");
        }
    }
}
