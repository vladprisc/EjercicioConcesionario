package src;

import java.util.Scanner;

public class Main {
	public int Menu() {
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
	public void opcion(int opcion) {
		if (opcion == 1) {
			
		}
		else if (opcion == 2) {
			
		}
		else if (opcion == 3) {
			
		}
		else if (opcion == 4) {
			
		}
		else if (opcion == 5) {
			
		}
	}
	
	public static void main(String[] args) {
	}
	
}