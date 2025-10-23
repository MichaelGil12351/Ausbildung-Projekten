package Exercise_2;

import java.util.Scanner;

public class Main {

    public static int indiceCocheMBarato(Vehiculo auto[]) {
        float precio;
        int indice = 0;

        precio = auto[0].getPrecio();

        for (int i = 1; i < auto.length; i++) {
            if (auto[i].getPrecio() < precio) {
                precio = auto[i].getPrecio();
                indice = i;
            }
        }

        return indice;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String marca;
        String modelo;
        float precio;
        int numeroVehiculos, indiceBarato;

        System.out.println("Digite cuantos autos tienes");
        numeroVehiculos = sc.nextInt();

        Vehiculo auto[] = new Vehiculo[numeroVehiculos];

        for (int i = 0; i < numeroVehiculos; i++) {
            System.out.println("Caracteristicas del auto n. " + (i + 1));
            System.out.print("Introduce la marca: ");
            marca = sc.next();
            System.out.print("Introduce el modelo: ");
            modelo = sc.next();
            System.out.print("Introduce el precio: ");
            precio = sc.nextFloat();

            auto[i] = new Vehiculo(marca, modelo, precio);
        }

        indiceBarato = indiceCocheMBarato(auto);

        System.out.println("El auto mas barato es: ");
        System.out.println(auto[indiceBarato].mostrarDatos());
    }
}
