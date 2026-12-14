package metodos;

import enumeradores.MetodoPropulsion;
import enumeradores.PanelSolar;
import enumeradores.TipoSatelite;

public class SateliteCiencia extends Satelite{
	private float medidorCiencia;

	public SateliteCiencia(TipoSatelite tipoSatelite, MetodoPropulsion metodoPro, PanelSolar panel, int masa, float cargaMax, float cargaActual, int antenas, float medidorCiencia) {
		super(tipoSatelite, metodoPro, panel, masa, cargaMax, cargaActual, antenas);
		this.medidorCiencia=medidorCiencia;
		
	}
	

	@Override
	public void CargarEnergia() {
		float energiaCargada = 0f;
		if(conExperimento()) {
			energiaCargada = (1000000000f  * getPanel().getMultiplicacion()) * 0.4f;
		}
		else {
			energiaCargada = (1000000000f * getPanel().getMultiplicacion()) * 1.0f;
		}
		setCargaActual(getCargaActual()+energiaCargada);
	}
	
	
	public boolean conExperimento() {
		return medidorCiencia > 1000000000f && enHibernacion() == false;
		}
	
	
	public void generarCiencia() {
		medidorCiencia += 10 *(getCargaActual()/3000000000f); 
	}


	
	
	
	public float getMedidorCiencia() {
		return medidorCiencia;
	}


	public void setMedidorCiencia(float medidorCiencia) {
		this.medidorCiencia = medidorCiencia;
	}
	
	
	
	

}
