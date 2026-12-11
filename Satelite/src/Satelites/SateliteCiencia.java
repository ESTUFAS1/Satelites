package Satelites;

import Enumeradores.Identificador;
import Enumeradores.MetodoPropulsion;
import Enumeradores.TipoPanel;

public class SateliteCiencia extends Satelite{
	
	private float medidorCiencia;
	
	
	
	
	
public SateliteCiencia(Identificador identificador, Posicion p, TipoPanel tipop, MetodoPropulsion metodopro, int antenas, float cargaActual, float cargaMaxima, int masa) {
		super(identificador, p, tipop, metodopro, antenas, cargaActual, cargaMaxima, masa);
		this.medidorCiencia=medidorCiencia;
	}

	//______________________METODOS_____________________________
	public void generarCiencia() {
		medidorCiencia += (10 * (getCargaActual()/3000000000f));	
	}
	
	@Override
	public void cargarcelulasenergia() {
		float lacarga;
		if(conExperimento() == true) {
			lacarga =(float) ((1000000000f * getTipop().mutiplicador) * 0.4);
		}
		else {
			lacarga = (float) ((1000000000f * getTipop().mutiplicador) * 1.0);
		}
		
		if(getCargaActual() + lacarga < getCargaMaxima()) {
			lacarga += getCargaActual();
			setCargaActual(lacarga);
		}
		else setCargaActual(getCargaMaxima());
	}
	
	
	public boolean conExperimento() {
		if(medidorCiencia > 1000000000f && enHibernacion() == false) {
			return true;
		}
		else return false;
	}

	
	
}
