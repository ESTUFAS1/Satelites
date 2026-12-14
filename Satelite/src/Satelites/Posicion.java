package Satelites;

public class Posicion {
	int x, y, z;

	public Posicion(int x, int y, int z) {
		super();
		this.x = x;
		this.y = y;
		this.z = z;
	}
	
//___________METODOS__________________
	
	public int conteguirDistanciaTierra() {
		return z + 6378;
	}
	
//___________GET Y SET_______________________
	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getZ() {
		return z;
	}

	public void setZ(int z) {
		this.z = z;
	}
	
}
