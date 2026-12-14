package Satelites;

import Enumeradores.Identificador;
import Enumeradores.MetodoPropulsion;
import Enumeradores.TipoPanel;

public class ChacraProfunda extends SateliteComunicacion{

	public ChacraProfunda(Identificador identificador, Posicion p, TipoPanel tipop, MetodoPropulsion metodopro,
			int antenas, float cargaActual, float cargaMaxima, int masa) {
		super(identificador._COMUNICACION, new Posicion(1080,1068,500), tipop._DE_PROTO_VELA_MAGNETICA_TEJIDA, metodopro._CICLO_OTTO_ESPACIAL, antenas, cargaActual, 2147483649f, masa);
	}
	
	

}
