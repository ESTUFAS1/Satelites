package enumeradores;

public enum PanelSolar {
	_DE_DIODOS_ANTIPARALELOS(1.0f),
	_DE_CELULAS_BIO(1.4f),
	_DE_REBOTE_IONICO(1.8f),
	_DE_PROTO_VELA(0.7f);

	
	private float multiplicacion;

	
	private PanelSolar(float multiplicacion) {
		this.multiplicacion = multiplicacion;
	}


	public float getMultiplicacion() {
		return multiplicacion;
	}

	
	
	
	
}
