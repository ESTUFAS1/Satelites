package metodos;

import enumeradores.MetodoPropulsion;
import enumeradores.PanelSolar;
import enumeradores.TipoSatelite;

public class SateliteComunicacion extends Satelite{

	public SateliteComunicacion(TipoSatelite tipoSatelite, MetodoPropulsion metodoPro, PanelSolar panel, int masa, float cargaMax, float cargaActual, int antenas) {
		super(tipoSatelite, metodoPro, panel, masa, cargaMax, cargaActual, antenas);
	}
	
	@Override
	public void CargarEnergia() {
		float energiaCargada = 0;
		energiaCargada = 1000000000f * getPanel().getMultiplicacion();
		
		setCargaActual(getCargaActual() + energiaCargada);
		
	}
	
	public void GenerarCiencia() {
		setCargaActual(getCargaActual() / 10000000000f);
		
	}
	
	
	

}
