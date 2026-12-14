package Enumeradores;

public enum TipoPanel {
	_DE_DIODOS_EN_ANTIPARALELO(1.0f),
	_DE_CELULAS_BIORESPONSIVAS(1.4f),
	_DE_REBOTE_IONICO_POR_PSEUDO_TRANSFERENCIA(1.8f),
	_DE_PROTO_VELA_MAGNETICA_TEJIDA(0.7f);
	
	
	
	public float mutiplicador;

	private TipoPanel(float mutiplicador) {
		this.mutiplicador = mutiplicador;
	}
	
	
	

}
