package metodos;

import enumeradores.MetodoPropulsion;
import enumeradores.PanelSolar;
import enumeradores.TipoSatelite;

public class ChacraProfunda extends SateliteComunicacion{

	public ChacraProfunda(TipoSatelite tipoSatelite, MetodoPropulsion metodoPro, PanelSolar panel, int masa, float cargaMax, float cargaActual, int antenas) {
		super(tipoSatelite._COMUNICACION, metodoPro._CICLO_OTTO_ESPACIAL, panel._DE_PROTO_VELA, masa, 2147483649f, cargaActual, 9);
	}
	
	

}
