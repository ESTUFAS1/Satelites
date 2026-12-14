package Satelites;

import Enumeradores.Identificador;
import Enumeradores.MetodoPropulsion;
import Enumeradores.TipoPanel;

public class Pampa32 extends SateliteComunicacion{

	public Pampa32(Identificador identificador, Posicion p, TipoPanel tipop, MetodoPropulsion metodopro, int antenas,
			float cargaActual, float cargaMaxima, int masa) {
		super(identificador._COMUNICACION, new Posicion(35,56,200), tipop._DE_DIODOS_EN_ANTIPARALELO, metodopro._RETROPROPULSOR_PLASMATICO, 7, cargaActual, 4246861544f, masa);
	}
	

}
