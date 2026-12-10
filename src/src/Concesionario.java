package src;

public class Concesionario {
	private Automovil[] automoviles;

	//INICIALIZAR EL ARRAY DE AUTOMÓVILES
	
	public Concesionario() {
		this.automoviles = new Automovil[4];
	}

	//GETTERS Y SETTERS
	
	public Automovil[] getAutomoviles() {
		return automoviles;
	}

	public void setAutomoviles(Automovil[] automoviles) {
		this.automoviles = automoviles;
	}
	
	//BUCLE PARA PEDIR DATOS Y RELLENAR ARRAY
	
	public void rellenarAutomoviles() {
		for (int i=0; i < automoviles.length; i++) {
			automoviles[i] = new Automovil();
			automoviles[i].leerAutomovil();
	}
	}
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
}
