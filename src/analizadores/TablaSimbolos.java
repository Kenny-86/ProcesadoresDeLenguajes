package analizadores;

import tslib.*;

public class TablaSimbolos {
	private TS_Gestor gestor ;
	
	public TablaSimbolos(String nombreFichero) {
		gestor = new TS_Gestor(nombreFichero);
		crearTPalRes(); // primero las palabras reservadas
		crearAtributos();
		crearTablaGlobal(); // despues la tabla global
	}
	
	
	public TS_Gestor getGestor() {
		return gestor;
	}
	public void crearAtributos() {
		int r = gestor.createAtributo("despl",
				TS_Gestor.DescripcionAtributo.DIR,
				TS_Gestor.TipoDatoAtributo.ENTERO);
		if (r != 0) {
			System.out.println("Error al definir el atributo, código " + r);
		}
		int r1 = gestor.createAtributo("numero de parametro", 
				TS_Gestor.DescripcionAtributo.NUM_PARAM, 
				TS_Gestor.TipoDatoAtributo.ENTERO);
		if (r1 != 0) {
			System.out.println("Error al definir el atributo, código " + r1);
		}
		int r2 = gestor.createAtributo("tipo de parámetros", 
				DescripcionAtributo.TIPO_PARAM, 
				TS_Gestor.TipoDatoAtributo.LISTA);
		if (r2 != 0) {
			System.out.println("Error al definir el atributo, código " + r2);
		}
		int r3 = gestor.createAtributo("tipo de retorno", 
				DescripcionAtributo.TIPO_RET, 
				TS_Gestor.TipoDatoAtributo.CADENA);
		if (r3 != 0) {
			System.out.println("Error al definir el atributo, código " + r3);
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
		return gestor.getTipo(posicion);
	}

	public void setTipo(int posicion, String tipo) {
		gestor.setTipo(posicion, tipo);
	}

	public void setDirMemoria(int posicion, int desplazamiento) {
		int res = gestor.setValorAtributoEnt(posicion,"despl",desplazamiento);
		switch (res) {
		case 5:  System.out.println("setDirMemoria: posición incorrecta (" + posicion + ")"); break;
		case 7:  System.out.println("setDirMemoria: 'despl' ya tenía valor"); break;
		case 8:  System.out.println("setDirMemoria: 'despl' no está definido como ENTERO"); break;
		case 9:  System.out.println("setDirMemoria: el atributo no existe"); break;
		case 10: System.out.println("setDirMemoria: la tabla de esa posición no existe"); break;
		}
	}
	public String[] getTipoParams(int pos) {
	    return gestor.getValorAtributoLista(pos, "tipo de parámetros");
	}
	public String getTipoRetorno(int pos) {
	    return gestor.getValorAtributoCad(pos, "tipo de retorno");
	}
}
