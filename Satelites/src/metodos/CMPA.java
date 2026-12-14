package metodos;

import java.util.ArrayList;

import enumeradores.TipoSatelite;

public class CMPA {
	
	ArrayList<Satelite> Satelites = new ArrayList<>();
	
	
	public void AgregarSatelite(Satelite x) {
		if(Satelites.size()< 1000) {
			Satelites.add(x);
		}
		else System.out.println("NO HAY ESPACIO!");
	}
	
//______________________FOR________________________
	public float CienciaAcumulada() {
		float CienciaAcumulada = 0;
		for(int i = 0; i< Satelites.size(); i++) {
			Satelite actual = Satelites.get(i);
			if(actual instanceof SateliteCiencia) {
				SateliteCiencia SC = (SateliteCiencia) actual;
				CienciaAcumulada += SC.getMedidorCiencia();
			}
		}
		return CienciaAcumulada;	
	}
//_____________________FOREACH__________
/*	
	public float CienciaAcumulad() {
	float CienciaAcumulada = 0;
	for(Satelite s: Satelites) {
		if(s instanceof SateliteCiencia) {
			SateliteCiencia SC = (SateliteCiencia) s;
			float valor = SC.getMedidorCiencia();
			CienciaAcumulada += valor;
			}
		}
	return CienciaAcumulada;
	}
	
	*/
	
	public float CargasAcumuladas() {
		float CargaAcumulada = 0;
		for(int i = 0; i<Satelites.size(); i++) {
			Satelite actual = Satelites.get(i);
			CargaAcumulada += actual.getCargaActual();
		}
		return CargaAcumulada;
	}
	
	public ArrayList<SateliteComunicacion> SatelitesComHibernacion(){
		ArrayList<SateliteComunicacion> Hibernando = new ArrayList<>();
		
		for(int i = 0; i<Satelites.size(); i++) {
			Satelite actual = Satelites.get(i);
			if(actual instanceof SateliteComunicacion) {
				SateliteComunicacion SC = (SateliteComunicacion) actual;
				if(SC.enHibernacion()) {
					Hibernando.add(SC);
				}
			}
		}
		return Hibernando;
	}
	
}
	
