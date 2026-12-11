package Satelites;

import Enumeradores.Identificador;
import Enumeradores.MetodoPropulsion;
import Enumeradores.TipoPanel;

public class AuroraAustral extends SateliteCiencia{

	public AuroraAustral(Identificador identificador, Posicion p, TipoPanel tipop, MetodoPropulsion metodopro,
			int antenas, float cargaActual, float cargaMaxima, int masa) {
		super(identificador._CIENCIA, new Posicion(4000,3400,700), tipop._DE_REBOTE_IONICO_POR_PSEUDO_TRANSFERENCIA, metodopro._TURBINAS_IONICAS, 4, cargaActual,5781464416f , masa);
	}

}
