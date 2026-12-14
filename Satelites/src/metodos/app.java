package metodos;

import enumeradores.MetodoPropulsion;
import enumeradores.PanelSolar;
import enumeradores.TipoSatelite;

public class app {

	public static void main(String[] args) {
		
		
		CMPA cmpa = new CMPA();
		
		for(int i = 0; i<15; i++) {
			Pampa32 pampa32 = new Pampa32(TipoSatelite._COMUNICACION, MetodoPropulsion._RETROPROPULSOR_PLASMATICO, PanelSolar._DE_DIODOS_ANTIPARALELOS, 0, 4246861544f, 0, 7);
			pampa32.CalcularMasa();
			pampa32.CargarEnergia();
			cmpa.AgregarSatelite(pampa32);
		}
		
		for(int i = 0; i<6; i++) {
			ChacraProfunda chacraprofunda = new ChacraProfunda(TipoSatelite._COMUNICACION, MetodoPropulsion._CICLO_OTTO_ESPACIAL, PanelSolar._DE_PROTO_VELA, 0, 2147483649f, 0, 9);
			chacraprofunda.CalcularMasa();
			chacraprofunda.CargarEnergia();
			cmpa.AgregarSatelite(chacraprofunda);
		}

		for(int i = 0; i<17; i++) {
			AuroraAustral auroraaustral = new AuroraAustral(TipoSatelite._CIENCIA, MetodoPropulsion._TURBIONAS_IONICAS, PanelSolar._DE_REBOTE_IONICO, 0, 5781464416f, 0, 4, 0);
			System.out.println(auroraaustral.CalcularMasa());
			auroraaustral.CargarEnergia();
			auroraaustral.generarCiencia();
			cmpa.AgregarSatelite(auroraaustral);
		}
		
		System.out.println(cmpa.CargasAcumuladas());
		System.out.println(cmpa.CienciaAcumulada());
		System.out.println(cmpa.SatelitesComHibernacion());
	}

}
