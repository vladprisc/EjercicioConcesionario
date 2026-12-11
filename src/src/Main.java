package src;

import java.util.Scanner;

public class Main {
	static Concesionario concesionario = null;
	
	public static int Menu() {
		System.out.println("¿Qué deseas hacer?");
		System.out.println("1.- Crear automóviles.");
		System.out.println("2.- Sumar costes.");	
		System.out.println("3.-Menor/Mayor potencia.");
		System.out.println("4.-Listar todos los automóviles.");
		System.out.println("4.-Salir.");

		Scanner ScannerMenu = new Scanner(System.in);
		System.out.println("Opción: ");
		int opcion = ScannerMenu.nextInt();
		ScannerMenu.nextLine();
		ScannerMenu.close();
		return opcion;
		}

	
	public static void opcion(int opcion) {
		
		if (opcion == 1) {
			int Tamaño = Concesionario.pedirTamaño();
			concesionario = new Concesionario(Tamaño);
			
			Scanner sc = new Scanner(System.in);
			concesionario.rellenarAutomoviles(sc);

		}
		
		else if (opcion == 2) {
			concesionario.sumarCostes();
		}
		
		else if (opcion == 3) {
			concesionario.mayorMenor();
		}
		
		else if (opcion == 4) {
			concesionario.mostrarListaVehiculos();
		}
		
		else if (opcion == 5) {
			System.out.println("¡Hasta luego!");
		}
		
	}
	
	public static void main(String[] args) {
		Menu();
		opcion(opcion);
		
	}
	
}