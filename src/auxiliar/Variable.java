package auxiliar;

public class Variable extends Token {

	private String tipo;
	private int ancho;
	private String tipoRet;
	
	
	public Variable(String codToken, String atributo) {
		super(codToken, atributo);
		// TODO Auto-generated constructor stub
	}
	
	public Variable(Token tk) {
		super(tk.getCodToken(), tk.getAtributo());
	}
	public void setAtributo(String atrib) {
		 atributo=atrib;
	 }
	public void setTipo (String tipo) {
		this.tipo=tipo;
	}
	
public void setAncho (int ancho) {
		this.ancho=ancho;
	}

public String getTipo() {
	return tipo;
}

public int getAncho() {
	return ancho;
}

public String getRet() {
return tipoRet;
}

public void setRet(String ret) {
	this.tipoRet=ret;
}
	

}
