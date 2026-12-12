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
		case 11:accionSemantica11(); break; 
		case 12: accionSemantica12();  break; 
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
		case 101: accionSemantica101();break;
		case 102: accionSemantica102();break;
		case 103: accionSemantica103();break;
		case 104: accionSemantica104(); break;
		case 105: accionSemantica105(); break;
		case 106: accionSemantica106();break;
		}
	}

	/*U1 -> + V U11[U1.tipo=if(U11.tipo==vacio)||((V.tipo==U1.tipo)&&((V.tipo==entero) || (V.tipo==real)))
			then V.tipo
			else Tipo_Error]
*/
	private void accionSemantica106() {
		Variable U11=aSt.getPila().pop();
		String U11Tipo=U11.getTipo();
		Variable V=aSt.getPila().pop();	
		String VTipo=V.getTipo();
		if(U11Tipo.equals("vacio")||U11Tipo.equals(VTipo)&&(VTipo.equals("entero")||VTipo.equals("real"))) {
			aSt.getPila().peek().setTipo(VTipo);
		}
		else aSt.getPila().peek().setTipo("tipo_Error");
	}
	
	/*U -> V U1 [U.tipo=if(U1.tipo==vacio) 
then V.tipo
else if((V.tipo==U1.tipo) &&((V.tipo==entero) || (V.tipo==real)))
then V.tipo
else Tipo_Error]
*/
	private void accionSemantica105() {
		Variable U1=aSt.getPila().pop();
		String U1Tipo=U1.getTipo();
		Variable V=aSt.getPila().pop();	
		String VTipo=V.getTipo();
		if(U1Tipo.equals("vacio")) {
			aSt.getPila().peek().setTipo(VTipo);
		}
		else if(U1Tipo.equals(VTipo)&&(VTipo.equals("entero")||VTipo.equals("real"))){
			aSt.getPila().peek().setTipo(VTipo);
		}
		else aSt.getPila().peek().setTipo("tipo_Error");
	}

	/*R1 -> == U R11 [R1.tipo=if((R11.tipo==vacio) || (R11.tipo==U.tipo) )
			then U.tipo
else Tipo_Error]
*/
	private void accionSemantica104() {
		Variable R11=aSt.getPila().pop();
		String R11Tipo=R11.getTipo();
		Variable U=aSt.getPila().pop();	
		String UTipo=U.getTipo();
		if(R11Tipo.equals("vacio")||(R11Tipo.equals(UTipo))){
			aSt.getPila().peek().setTipo(UTipo);
		}
		else {
			aSt.getPila().peek().setTipo("tipo_Error");
		}
	}

	/*R -> U R1 [R.tipo=if(R1.tipo==vacio)
then U.tipo
else if(U.tipo==R1.tipo)
	then logico
	else Tipo_Error]
*/
	private void accionSemantica103() {
		Variable R1=aSt.getPila().pop();
		String R1Tipo=R1.getTipo();
		Variable U=aSt.getPila().pop();	
		String UTipo=U.getTipo();
		if(R1Tipo.equals("vacio")) {
			aSt.getPila().peek().setTipo(UTipo);
		}
		else if(UTipo.equals(R1Tipo)) {
			aSt.getPila().peek().setTipo("logico");
		}
		else aSt.getPila().peek().setTipo("tipo_Error");
	}
	/*E1 -> || R E11 [E1.tipo=if((R.tipo == logico) && ((E11.tipo ==logico)||(E11.tipo==vacio)))
					then logico
					else Tipo_error]
*/
	private void accionSemantica102() {
		Variable E1=aSt.getPila().pop();
		String E1Tipo=E1.getTipo();
		Variable R=aSt.getPila().pop();	
		String RTipo=R.getTipo();
		if(RTipo.equals("logico")&&(E1Tipo.equals("logico")||E1Tipo.equals("vacio"))){
			aSt.getPila().peek().setTipo(RTipo);
		}
		else {
			aSt.getPila().peek().setTipo("tipo_Error");
		}
	}

	/*E -> R E1 [E.tipo=if(E1.tipo==vacio)
	then R.tipo
	else if((E1.tipo==logico)&&(R.tipo==logico))
	then logico
	else Tipo_Error
*/
	private void accionSemantica101() {
		Variable E1=aSt.getPila().pop();
		String E1Tipo=E1.getTipo();
		Variable R=aSt.getPila().pop();	
		String RTipo=R.getTipo();
		if(E1Tipo.equals("vacio")) {
			aSt.getPila().peek().setTipo(RTipo);
		}
		else if(E1Tipo.equals("logico")&&RTipo.equals("logico")){
			aSt.getPila().peek().setTipo(RTipo);
		}
		else aSt.getPila().peek().setTipo("tipo_Error");
	}


	private void accionSemantica73() {
		pilaAux.peek().setTipo("tipo_OK");
	}


	private void accionSemantica44() {
		pilaAux.peek().setTipo("cadena");
		pilaAux.peek().setAncho(64);
	}


	private void accionSemantica43() {
		pilaAux.peek().setTipo("logico");
		pilaAux.peek().setAncho(1);
	}


	private void accionSemantica42() {
		pilaAux.peek().setTipo("real");
		pilaAux.peek().setAncho(2);
	}


	private void accionSemantica41() {
		pilaAux.peek().setTipo("entero");
		pilaAux.peek().setAncho(1);
	}


	private void accionSemantica33() {
		pilaAux.peek().setTipo("vacio");
		
	}


	private void accionSemantica25() {
		// TODO Auto-generated method stub
		
	}


	private void accionSemantica24() {
		// TODO Auto-generated method stub
		
	}

	//Accción semantica de tipo sintetizado sencilla
	private void accionSemantica23() {
		pilaAux.peek().setTipo(aSt.getPila().peek().getTipo());//sintetización del tipe de la pila auxiliar a la pila principal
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
