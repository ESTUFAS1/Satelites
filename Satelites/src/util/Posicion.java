package util;

public class Posicion {
	private int x,y,z;

	
	public Posicion(int x, int y, int z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}
	
	
	public int DistanciaTierra() {
		return z + 6378;
	}
	
	

}
