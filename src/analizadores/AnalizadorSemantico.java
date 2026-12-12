package analizadores;

import java.util.Stack;

import auxiliar.Variable;
import tslib.TS_Gestor;

public class AnalizadorSemantico {
	private TS_Gestor gestor;
	private Stack<Variable> pilaAux;
	private Variable var; //la variable que estamos tratando en el momento
	private TablaSimbolos tS;
	private TS_Gestor.Tabla tsActual;
	private int despG, despL;
	private boolean zonaDecl;
	private AnalizadorSintactico aSt;
	
	public AnalizadorSemantico(String dirTS, String dirFich) {
		tS=new TablaSimbolos(dirTS);
		gestor= tS.getGestor();
		pilaAux=new Stack <>();
		aSt= new AnalizadorSintactico(dirFich);
	}
	
	
	public void traductorAcionSem(int id) {
		switch(id) {
		case 1:accionSemantica11(); break; 
		case 100: accionSemantica12();  break; 
		case 21: accionSemantica21(); break; 
		case 22: accionSemantica22(); break; 
		case 23: accionSemantica23(); break; //Accion semántica de tipo sintetizado
		case 24: accionSemantica24(); break; 
		case 25: accionSemantica25(); break; 
		case 33: accionSemantica33(); break;
		case 41: accionSemantica41(); break;
		case 42: accionSemantica42(); break;
		case 43: accionSemantica43(); break;
		case 44: accionSemantica44(); break;
		case 73: accionSemantica73();break;
		}
	}


	private void accionSemantica73() {
		aSt.getPila().peek().setTipo("tipo_OK");
	}


	private void accionSemantica44() {
		aSt.getPila().peek().setTipo("cadena");
		aSt.getPila().peek().setAncho(64);
	}


	private void accionSemantica43() {
		aSt.getPila().peek().setTipo("logico");
		aSt.getPila().peek().setAncho(1);
	}


	private void accionSemantica42() {
		aSt.getPila().peek().setTipo("real");
		aSt.getPila().peek().setAncho(2);
	}


	private void accionSemantica41() {
		aSt.getPila().peek().setTipo("entero");
		aSt.getPila().peek().setAncho(1);
	}


	private void accionSemantica33() {
		aSt.getPila().peek().setTipo("vacio");
		
	}


	private void accionSemantica25() {
		// TODO Auto-generated method stub
		
	}


	private void accionSemantica24() {
		// TODO Auto-generated method stub
		
	}

	//Accción semantica de tipo sintetizado sencilla
	private void accionSemantica23() {
		aSt.getPila().peek().setTipo(pilaAux.peek().getTipo());//sintetización del tipe de la pila auxiliar a la pila principal
	}


	private void accionSemantica22() {
		// TODO Auto-generated method stub
		
	}


	private void accionSemantica21() {
		// TODO Auto-generated method stub
		
	}


	private void accionSemantica12() {
		tS.escribirTablaGlobal();
		tS.destruirTablaGlobal();
	}


	private void accionSemantica11() {
		tS.crearTablaGlobal(); 
		tsActual=TS_Gestor.Tabla.GLOBAL;
		despG=0;
		zonaDecl=false;
	}

}
