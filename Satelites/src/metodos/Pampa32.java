package metodos;

import enumeradores.MetodoPropulsion;
import enumeradores.PanelSolar;
import enumeradores.TipoSatelite;

public class Pampa32 extends SateliteComunicacion{

	public Pampa32(TipoSatelite tipoSatelite, MetodoPropulsion metodoPro, PanelSolar panel, int masa, float cargaMax, float cargaActual, int antenas) {
		super(tipoSatelite._COMUNICACION, metodoPro._RETROPROPULSOR_PLASMATICO, panel._DE_DIODOS_ANTIPARALELOS, masa, 4246861544f, cargaActual, 7);
	}
	

}
