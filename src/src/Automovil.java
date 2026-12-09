package src;

//IMPORTAR SCANNER

import java.util.Scanner;

//CLASE AUTOMÓVIL

public class Automovil {
	private String marca;
	private int potencia;
	private int precio;
	
//CONSTRUCTOR CON ATRIBUTOS PASADOS POR PARÁMETRO	
	
	public Automovil (String marca, int potencia, int precio) {
		this.marca = marca;
		this.potencia = potencia;
		this.precio = precio;
	}
	
	public Automovil () {
		this.marca = "";
		this.potencia = 0;
		this.precio = 0;
	}

//GETTERS Y SETTERS
	
	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getPotencia() {
		return potencia;
	}

	public void setPotencia(int potencia) {
		this.potencia = potencia;
	}

	public int getPrecio() {
		return precio;
	}

	public void setPrecio(int precio) {
		this.precio = precio;
	}
	
//FUNCIONES SCANNER PARA PEDIR DATOS AL USUARIO
	
	public void leerAutomovil() {
		Scanner ScannerAutomovil = new Scanner(System.in);
		System.out.println("Introduce la marca de tu coche: ");
		String marca = ScannerAutomovil.nextLine();
		ScannerAutomovil.nextLine();
	
		System.out.println("Introduce la potencia de tu coche: ");
		int potencia = ScannerAutomovil.nextInt();
		ScannerAutomovil.nextLine();	
		
		System.out.println("Introduce el precio de tu coche: ");
		int precio = ScannerAutomovil.nextInt();
		ScannerAutomovil.nextLine();
		this.marca = marca;
		this.potencia = potencia;
		this.precio = precio;
		ScannerAutomovil.close();
	}

//ASIGNAR LOS DATOS OBTENIDOS POR TECLADO
	
	//----
	
//VISUALIZAR LOS DATOS DEL AUTOMÓVIL
	
	public void mostrar(String marca, int potencia, int precio) {
		System.out.println("DATOS DEL AUTOMÓVIL: ");
		System.out.println("Marca: " + marca);
		System.out.println("Potencia: " + potencia);
		System.out.println("Precio: " + precio);
	}
	
//MENOR/MAYOR
	
	public boolean esMenor(Automovil automovil) {
		if (getAutomovilpotencia > ) {
			System.out.println("El primer automóvil tiene más caballos que el segundo.");
		}
		else {
			System.out.println("El segundo automóvil tiene más caballos que el primero.");
		}
	}
}
