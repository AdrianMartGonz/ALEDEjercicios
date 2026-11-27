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
		// TODO Auto-generated method stub
	}
}
