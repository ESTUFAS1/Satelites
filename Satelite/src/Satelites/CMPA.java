package Satelites;
import Enumeradores.TipoPanel;
import Enumeradores.MetodoPropulsion;
import Satelites.Satelite;
import Satelites.SateliteCiencia;
import Satelites.SateliteComunicacion;
import java.util.ArrayList;

import Satelites.Posicion;
public class CMPA {

	private ArrayList<Satelite> satelites = new ArrayList<>();
	//para que el arraylist no este vacio
	public void agregarSatelite(Satelite s) {
		if(satelites.size() < 10000) {
			satelites.add(s);
		}
		else System.out.println("nohaylugarsorry");
	}
	//comprobar si el arraylist esta lleno (para los metodos), para el maximo 
	public boolean estaLleno() {
		if(satelites.size() >= 1000) {
			return true;
		}
		else return false;
	}

	public long cantidadCienciaAcumuladaPorSateliteCiencia() {
		long total = 0;
		if(estaLleno()) {
			for(Satelite s :satelites) {
				if (s instanceof SateliteCiencia) {
					SateliteCiencia sc = new SateliteCiencia(Propulsion.TURBINA_IONICAS, PanelSolar.REBOTE_IONICO, new Posicion(12,56,67 ), 4,  5781464416l);
					total += sc.getMedidorCiencia();
				}
			}
		}
		return total;
	}

	public double acumulacionCargaEnergetica() {
		int total = 0;
		if (estaLleno()) {
			for(Satelite s: satelites ) {
				total += s.cargarcelulasenergia();
			}
			
		}
		return total;
	}

	public ArrayList<Satelite> satelitesHinbernacion(){
		ArrayList<Satelite> satelitesEnHinbernacion = new ArrayList<>();
		if(estaLleno()) {
			for(Satelite s: satelites) {
				if (s instanceof SateliteComunicacion) {
					if(s.enHibernacion()) {
						satelitesEnHinbernacion.add(s);
					}
				}
				
			}
				}
				
		return satelitesEnHinbernacion;
		
	}



	

}
