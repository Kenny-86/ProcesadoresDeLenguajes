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
	
	public AnalizadorSemantico(String dirTS) {
		tS=new TablaSimbolos(dirTS);
		gestor= tS.getGestor();
		pilaAux=new Stack <>();
	}
	
	
	public void traductorAcionSem(int id) {
		switch(id) {
		case 1:accionSemantica1(); break; 
		case 100: accionSemantica100();  break; 
		case 21: accionSemantica21(); break; 
		case 22: accionSemantica22(); break; 
		case 23: accionSemantica23(); break; 
		case 24: accionSemantica24(); break; 
		case 25: accionSemantica25(); break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		case 1: ; break; 
		}
	}


	private void accionSemantica25() {
		// TODO Auto-generated method stub
		
	}


	private void accionSemantica24() {
		// TODO Auto-generated method stub
		
	}


	private void accionSemantica23() {
		// TODO Auto-generated method stub
		
	}


	private void accionSemantica22() {
		// TODO Auto-generated method stub
		
	}


	private void accionSemantica21() {
		// TODO Auto-generated method stub
		
	}


	private void accionSemantica100() {
		tS.escribirTablaGlobal();
		tS.destruirTablaGlobal();
	}


	private void accionSemantica1() {
		tS.crearTablaGlobal(); 
		tsActual=TS_Gestor.Tabla.GLOBAL;
		despG=0;
		zonaDecl=false;
	}

}
