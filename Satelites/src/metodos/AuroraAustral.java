package metodos;

import enumeradores.MetodoPropulsion;
import enumeradores.PanelSolar;
import enumeradores.TipoSatelite;

public class AuroraAustral extends SateliteCiencia{

	public AuroraAustral(TipoSatelite tipoSatelite, MetodoPropulsion metodoPro, PanelSolar panel, int masa,float cargaMax, float cargaActual, int antenas, float medidorCiencia) {
		super(tipoSatelite._CIENCIA, metodoPro._TURBIONAS_IONICAS, panel._DE_REBOTE_IONICO, masa, 5781464416f, cargaActual, 4, medidorCiencia);
	}
	
	

}
