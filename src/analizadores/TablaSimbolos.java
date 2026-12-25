package analizadores;

import tslib.*;

public class TablaSimbolos {
	private TS_Gestor gestor ;
	private int cont;
	private TS_Gestor.Tabla tsActual;

	public TablaSimbolos(String nombreFichero) {
		cont =0;
		gestor = new TS_Gestor(nombreFichero);
		crearTPalRes(); // primero las palabras reservadas
		crearAtributos();
	}
	
	public int getEntrada(String lexema) {
		return gestor.getEntradaTS(lexema);
	}
	public int getEntradaActual(String lexema) {
		if (tsActual.equals(TS_Gestor.Tabla.LOCAL)) {
			return gestor.getEntradaTSLocal(lexema);
		}
		else {
			return gestor.getEntradaTSGlobal(lexema);
		}
	}
	
	public int getPalRes(String lexema) {
		return gestor.getEntradaTPalabrasReservadas(lexema);
	}
	
	public int addEntrada(String lexema) {
		if (tsActual.equals(TS_Gestor.Tabla.LOCAL)) {
			return gestor.addEntradaTSLocal(lexema);
		}
		else {
			return gestor.addEntradaTSGlobal(lexema);
		}
	}
	
	public int addEntradaGlobal(String lexema) {
			return gestor.addEntradaTSGlobal(lexema);
	}
	
	public TS_Gestor.Tabla getTsActual() {
		return tsActual;
	}

	public void setTsActual(TS_Gestor.Tabla tsActual) {
		this.tsActual = tsActual;
	}
	
	public void crearAtributos() {
		int r = gestor.createAtributo("Despl", TS_Gestor.DescripcionAtributo.DIR, TS_Gestor.TipoDatoAtributo.ENTERO);
		if (r != 0) {
			System.out.println("Error al definir el atributo, código " + r);
		}
		r = gestor.createAtributo("NumParámetros", TS_Gestor.DescripcionAtributo.NUM_PARAM, TS_Gestor.TipoDatoAtributo.ENTERO);
		if (r != 0) {
			System.out.println("Error al definir el atributo, código " + r);
		}
		r = gestor.createAtributo("TipoParámetros", TS_Gestor.DescripcionAtributo.TIPO_PARAM, TS_Gestor.TipoDatoAtributo.LISTA);
		if (r != 0) {
			System.out.println("Error al definir el atributo, código " + r);
		}
		r = gestor.createAtributo("TipoRetorno", TS_Gestor.DescripcionAtributo.TIPO_RET, TS_Gestor.TipoDatoAtributo.CADENA);
		if (r != 0) {
			System.out.println("Error al definir el atributo, código " + r);
		}
		r = gestor.createAtributo("Etiqueta", TS_Gestor.DescripcionAtributo.ETIQUETA, TS_Gestor.TipoDatoAtributo.CADENA);
		if (r != 0) {
			System.out.println("Error al definir el atributo, código " + r);
		}
	}
	
	public void crearTPalRes() {
		int comprobar = gestor.createTPalabrasReservadas();
		if (comprobar != 0) {
			System.out.println("Error al crear la tabla de palabras reservadas, ya existe");
		}
		gestor.addEntradaTPalabrasReservadas("boolean");
		gestor.addEntradaTPalabrasReservadas("echo");
		gestor.addEntradaTPalabrasReservadas("float");
		gestor.addEntradaTPalabrasReservadas("for");
		gestor.addEntradaTPalabrasReservadas("function");
		gestor.addEntradaTPalabrasReservadas("if");
		gestor.addEntradaTPalabrasReservadas("int");
		gestor.addEntradaTPalabrasReservadas("let");
		gestor.addEntradaTPalabrasReservadas("prompt");
		gestor.addEntradaTPalabrasReservadas("return");
		gestor.addEntradaTPalabrasReservadas("string");
		gestor.addEntradaTPalabrasReservadas("void");
		gestor.addEntradaTPalabrasReservadas("false");
		gestor.addEntradaTPalabrasReservadas("true");
	}

	public void crearTablaGlobal() {
		int comprobar = gestor.createTSGlobal();
		switch (comprobar) {
		case 1: System.out.println("Se está intentando crear la tabla global de nuevo, ya está creada"); break;
		case 2: System.out.println("Se tiene que crear primero la tabla de palabras reservadas"); break;
		case 3: System.out.println("No se han definido los atributos"); break;
		}
	}

	public void crearTablaLocal() {
		int comprobar = gestor.createTSLocal();
		switch (comprobar) {
		case 2: System.out.println("Se tiene que crear primero la tabla global"); break;
		case 14: System.out.println("No se ha creado la tabla de palabras reservadas"); break;
		}
	}

	public void mostrarTablaLocal( ) {
		TS_Gestor.Tabla tablaLocal = TS_Gestor.Tabla.LOCAL;
		int comprobar = gestor.show(tablaLocal);
		if (comprobar == 10) {
			System.out.println("La tabla pedida no existe");
		}
	}
	
	public void mostrarTablaGlobal( ) {
		TS_Gestor.Tabla tablaGlobal = TS_Gestor.Tabla.GLOBAL;
		int comprobar = gestor.show(tablaGlobal);
		if (comprobar == 10) {
			System.out.println("La tabla pedida no existe");
		}
	}

	public void escribirTablaLocal() {
		TS_Gestor.Tabla tablaLocal = TS_Gestor.Tabla.LOCAL;
		int comprobar = gestor.write(tablaLocal);
		if (comprobar == 10) {
			System.out.println("La tabla pedida no existe");
		}
	}
	
	public void escribirTablaGlobal() {
		TS_Gestor.Tabla tablaGlobal = TS_Gestor.Tabla.GLOBAL;
		int comprobar = gestor.write(tablaGlobal);
		if (comprobar == 10) {
			System.out.println("La tabla pedida no existe");
		}
	}
	
	public void destruirTablaGlobal() {
		TS_Gestor.Tabla tablaGlobal = TS_Gestor.Tabla.GLOBAL;
		int comprobar = gestor.destroy(tablaGlobal);
		if (comprobar == 10) {
			System.out.println("La tabla pedida no existe");
		}
	}
	
	public void destruirTablaLocal() {
		TS_Gestor.Tabla tablaLocal = TS_Gestor.Tabla.LOCAL;
		int comprobar = gestor.destroy(tablaLocal);
		if (comprobar == 10) {
			System.out.println("La tabla pedida no existe");
		}
	}

	public String buscaTipoTS(int posicion) {
        String res=gestor.getTipo(posicion);
        if(res==null) {
            return "vacio";
        }
        return res;
    }

	public void setTipo(int posicion, String tipo) {
		 int r = gestor.setTipo(posicion, tipo);
		    if (r != 0) System.out.println("setTipo(" + posicion + ", " + tipo + "): error " + r);
	}

	public void setDirMemoria(int posicion, int desplazamiento) {
		int res = gestor.setValorAtributoEnt(posicion,"Despl",desplazamiento);
		switch (res) {
		case 5:  System.out.println("setDirMemoria: posición incorrecta (" + posicion + ")"); break;
		case 7:  System.out.println("setDirMemoria: 'despl' ya tenía valor"); break;
		case 8:  System.out.println("setDirMemoria: 'despl' no está definido como ENTERO"); break;
		case 9:  System.out.println("setDirMemoria: el atributo no existe"); break;
		case 10: System.out.println("setDirMemoria: la tabla de esa posición no existe"); break;
		}
	}
	public String getTipoParams(int pos) {
		String res="";
		String [] lista = gestor.getValorAtributoLista(pos, "TipoParámetros");
		int i=0;
		if (lista==null)
			return"vacio";
		while (i<lista.length-1){
			res +=lista[i++]+"X";
		}
		res+=lista[i];
	    return res;
	}
	public String getTipoRetorno(int pos) {
	    return gestor.getValorAtributoCad(pos, "TipoRetorno");
	}
	
	public void insertaTipoFuncion(int pos, String[] tipoParams, String tipoRet) {
	    int r = gestor.setTipo(pos, "funcion");
	    if (r != 0) System.out.println("setTipo función: error " + r);

		if(tipoParams[0].equals("vacio")) {
			r=gestor.setValorAtributoEnt(pos, "NumParámetros", 0);
		    if (r != 0) System.out.println("setNumParametros función: error " + r);
		}
		else {
	    r=gestor.setValorAtributoEnt(pos, "NumParámetros", tipoParams.length);
	    if (r != 0) System.out.println("setNumParametros función: error " + r);
	    r = gestor.setValorAtributoLista(pos, "TipoParámetros", tipoParams);
	    if (r != 0) System.out.println("setTipoParametros: error " + r);
		}
	    r = gestor.setValorAtributoCad(pos, "TipoRetorno", tipoRet);
	    if (r != 0) System.out.println("setTipoRetorno: error " + r);
	   
	}
	public void insertarEtiqueta(int pos) {
		int r= gestor.setValorAtributoCad(pos, "Etiqueta", "function"+ ++cont);
		 if (r != 0) System.out.println("setEtiqueta: error " + r);
	}

	    		
}