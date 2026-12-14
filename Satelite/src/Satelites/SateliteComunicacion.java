package Satelites;

import Enumeradores.Identificador;
import Enumeradores.MetodoPropulsion;
import Enumeradores.TipoPanel;

public class SateliteComunicacion extends Satelite{

	public SateliteComunicacion(Identificador identificador, Posicion p, TipoPanel tipop, MetodoPropulsion metodopro,
			int antenas, float cargaActual, float cargaMaxima, int masa) {
		super(identificador, p, tipop, metodopro, antenas, cargaActual, cargaMaxima, masa);
	}

	//_____________________METODOS__________________________
	@Override
	public void cargarcelulasenergia() {
		float lacarga = (float) (1000000000f * getTipop().mutiplicador);
		if(getCargaActual() + lacarga < getCargaMaxima()) {
			lacarga += getCargaActual();
			setCargaActual(lacarga);
		}
		else setCargaActual(getCargaMaxima());
	}

	public float enrutarComunicacion() {
		float energiagastada = getCargaActual() / 10000000000f;
		energiagastada = getCargaActual() - energiagastada;
		setCargaActual(energiagastada);
		return getCargaActual();
	}
	
	
}
