package Satelites;

import Enumeradores.Identificador;
import Enumeradores.MetodoPropulsion;
import Enumeradores.TipoPanel;

public abstract class Satelite {
	private Identificador identificador;
	private Posicion p;
	private TipoPanel tipop;
	private MetodoPropulsion metodopro;
	private int antenas;
	private float cargaActual;
	private float cargaMaxima;
	private int masa;
	
	public Satelite(Identificador identificador, Posicion p, TipoPanel tipop, MetodoPropulsion metodopro, int antenas, float cargaActual, float cargaMaxima, int masa) {
		this.identificador=identificador;
		this.p = p;
		this.tipop = tipop;
		this.metodopro = metodopro;
		this.antenas = antenas;
		this.cargaActual = cargaActual;
		this.cargaMaxima = cargaMaxima;
		this.masa = calcularmasa();
	}
//______________________METODOS_________________________________________
	public int calcularmasa() {
		return 500 + (20*antenas) + 600;
	}
	
	public abstract void cargarcelulasenergia();

	
	
	public boolean enHibernacion() {
		float condicion = cargaMaxima*0.1f;
		if(cargaActual < condicion) {
			return true;
		}
		else return false;
		
	}
	
	
//____________________GETTER Y SETTER________________________________

	public Identificador getIdentificador() {
		return identificador;
	}
	public Posicion getP() {
		return p;
	}
	public TipoPanel getTipop() {
		return tipop;
	}
	public MetodoPropulsion getMetodopro() {
		return metodopro;
	}
	public int getAntenas() {
		return antenas;
	}
	public float getCargaActual() {
		return cargaActual;
	}
	public float getCargaMaxima() {
		return cargaMaxima;
	}
	public int getMasa() {
		return masa;
	}
	public void setIdentificador(Identificador identificador) {
		this.identificador = identificador;
	}
	public void setP(Posicion p) {
		this.p = p;
	}
	public void setTipop(TipoPanel tipop) {
		this.tipop = tipop;
	}
	public void setMetodopro(MetodoPropulsion metodopro) {
		this.metodopro = metodopro;
	}
	public void setAntenas(int antenas) {
		this.antenas = antenas;
	}
	public void setCargaActual(float cargaActual) {
		this.cargaActual = cargaActual;
	}
	public void setCargaMaxima(float cargaMaxima) {
		this.cargaMaxima = cargaMaxima;
	}
	public void setMasa(int masa) {
		this.masa = masa;
	}
	

}
