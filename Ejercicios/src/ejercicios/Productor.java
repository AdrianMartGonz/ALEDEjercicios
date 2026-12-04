package ejercicios;

public class Productor implements Runnable {
	
	private String nombre;
	private int numero;
	
	public Productor (String nombre, int numero) {
		this.nombre = nombre;
		this.numero = numero;
	}
	
	@Override
	public void run() {
		for (int i = 0; i < 10; i++ ) {
			System.out.print("Su número es" + numero);
			numero += 11;
		}
	}
}
