package src;

public class Concesionario {
	private Automovil[] automoviles;

	//INICIALIZAR EL ARRAY DE AUTOMÓVILES
	
	public Concesionario() {
		this.automoviles = new Automovil[100];
	}

	//GETTERS Y SETTERS
	
	public Automovil[] getAutomoviles() {
		return automoviles;
	}

	public void setAutomoviles(Automovil[] automoviles) {
		this.automoviles = automoviles;
	}
	
	//BUCLE PARA PEDIR DATOS Y RELLENAR ARRAY

	for (int i=0; i < Automovil.length; i++) {
		automoviles[i] = new Automovil();
		automoviles[i].leerAutomovil();
	}
	
	
	




}
