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
		int potencia=0;
		int precio=0;
		
		while (this.potencia < 40) {
		
		System.out.println("Introduce la potencia de tu coche: ");
		potencia = ScannerAutomovil.nextInt();
		this.potencia = potencia;
		ScannerAutomovil.nextLine();
		if (potencia < 40) {
			System.out.println("No has introducido un número válido.");
			}
		}
		
		while (this.precio < 1000) {
			
		System.out.println("Introduce el precio de tu coche: ");
		precio = ScannerAutomovil.nextInt();
		this.precio = precio;
		ScannerAutomovil.nextLine();
		if (precio < 1000) {
			System.out.println("No has introducido un número válido.");
			}
		}
		this.marca = marca;
		this.potencia = potencia;
		this.precio = precio;
		
		ScannerAutomovil.close();
	}

//ASIGNAR LOS DATOS OBTENIDOS POR TECLADO
	
	//----
	
//VISUALIZAR LOS DATOS DEL AUTOMÓVIL
	
	public void mostrar() {
		System.out.println("DATOS DEL AUTOMÓVIL: ");
		System.out.println("Marca: " + marca);
		System.out.println("Potencia: " + potencia);
		System.out.println("Precio: " + precio);
	}
	
//MENOR/MAYOR
	
	public boolean esMenor(Automovil automovil) {
		if (this.potencia < automovil.potencia) {return true;}
		else {return false;}
	}
	public boolean esMayor(Automovil automovil) {
		if (this.potencia > automovil.potencia) {return true;}
		else {return false;}
	}
	//public static void main(String[] args) {
		//Automovil A1 = new Automovil("Seat", 60, 2000);
		//Automovil A2 = new Automovil();
		//A2.leerAutomovil();
		//System.out.println("Automovil Usuario es mayor que Seat:" + A2.esMayor(A1));
		//System.out.println("Automóvil Usuario es menor que Seat:" + A2.esMenor(A1));
	//}
}
