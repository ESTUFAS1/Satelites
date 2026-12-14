package metodos;
import enumeradores.TipoSatelite;
import enumeradores.MetodoPropulsion;
import enumeradores.PanelSolar;
import util.Posicion;

public abstract class Satelite {
	private TipoSatelite tipoSatelite;
	private MetodoPropulsion metodoPro;
	private PanelSolar panel;
	private Posicion posicion;
	private int masa;
	private float cargaMax;
	private float cargaActual;
	private int antenas;
	
	public Satelite(TipoSatelite tipoSatelite, MetodoPropulsion metodoPro, PanelSolar panel, int masa, float cargaMax, float cargaActual, int antenas) {
		this.tipoSatelite = tipoSatelite;
		this.metodoPro = metodoPro;
		this.panel = panel;
		this.posicion=posicion;
		this.masa = CalcularMasa();
		this.cargaMax = cargaMax;
		this.cargaActual = cargaActual;
		this.antenas = antenas;
	}
	
	
	public int CalcularMasa() {
		return 500 +(20*antenas) + 600;
	}
	
	
	
	public abstract void CargarEnergia();
	
	
	public boolean enHibernacion() {
		if(cargaActual < (cargaMax * 0.10)) {
			return true;
		}
		else return false;
	}

	
	

	public TipoSatelite getTipoSatelite() {
		return tipoSatelite;
	}


	public MetodoPropulsion getMetodoPro() {
		return metodoPro;
	}


	public PanelSolar getPanel() {
		return panel;
	}


	public Posicion getPosicion() {
		return posicion;
	}


	public int getMasa() {
		return masa;
	}


	public float getCargaMax() {
		return cargaMax;
	}


	public float getCargaActual() {
		return cargaActual;
	}


	public int getAntenas() {
		return antenas;
	}


	public void setTipoSatelite(TipoSatelite tipoSatelite) {
		this.tipoSatelite = tipoSatelite;
	}


	public void setMetodoPro(MetodoPropulsion metodoPro) {
		this.metodoPro = metodoPro;
	}


	public void setPanel(PanelSolar panel) {
		this.panel = panel;
	}


	public void setPosicion(Posicion posicion) {
		this.posicion = posicion;
	}


	public void setMasa(int masa) {
		this.masa = masa;
	}


	public void setCargaMax(float cargaMax) {
		this.cargaMax = cargaMax;
	}


	public void setCargaActual(float cargaActual) {
		this.cargaActual = cargaActual;
	}


	public void setAntenas(int antenas) {
		this.antenas = antenas;
	}
	
}
