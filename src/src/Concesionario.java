package src;

import java.util.Scanner;

public class Concesionario {
	private Automovil[] automoviles;

	//INICIALIZAR EL ARRAY DE AUTOMÓVILES
	
	public static int pedirTamaño() {
		int Tamaño = 0;
		Scanner ScTamaño = new Scanner(System.in);
		System.out.println("¿Cuántos automóviles deseas introducir?");
		Tamaño = ScTamaño.nextInt();
		ScTamaño.close();
		return Tamaño;
	}
	
	public Concesionario(int Tamaño) {
		this.automoviles = new Automovil[Tamaño];
	}

	//GETTERS Y SETTERS
	
	public Automovil[] getAutomoviles() {
		return automoviles;
	}

	public void setAutomoviles(Automovil[] automoviles) {
		this.automoviles = automoviles;
	}
	
	//BUCLE PARA PEDIR DATOS Y RELLENAR ARRAY
	
	public void rellenarAutomoviles(Scanner ScannerAutomovil) {
		for (int i=0; i < automoviles.length; i++) {
			automoviles[i] = new Automovil();
			automoviles[i].leerAutomovil(ScannerAutomovil);
		}
	}

	//FUNCIÓN PARA SUMAR LOS COSTES DE TODOS LOS AUTOMÓVILES
	
	public int sumarCostes() {
		int totalCostes = 0;
		for (int i=0; i < automoviles.length; i++) {
			totalCostes = totalCostes+automoviles[i].getPrecio();
		}
		return totalCostes;
	}
	
	public void mayorMenor() {
		Automovil max = automoviles[0];
		Automovil min = automoviles[0];
		for (int i=0; i < automoviles.length; i++) {
			if (max.getPotencia() < automoviles[i].getPotencia()) {
				max = automoviles[i];
			}
			if (min.getPotencia() > automoviles[i].getPotencia()) {
				min = automoviles[i];
			}
		}
		max.mostrar();
		min.mostrar();
	}
	
	public void mostrarListaVehiculos() {
		for (int i=0; i < automoviles.length; i++) {
			System.out.println(automoviles[i].getMarca());
			System.out.println(automoviles[i].getPotencia());
			System.out.println(automoviles[i].getPrecio());
		}
	}
	
}
