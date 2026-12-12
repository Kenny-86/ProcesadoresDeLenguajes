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
		case 71: accionSemantica71();break;
		case 72: accionSemantica72();break;
		case 73: accionSemantica73();break;
		case 81: accionSemantica81(); break;
		case 83: accionSemantica83(); break;
		case 111: accionSemantica111(); break;
		case 1112: accionSemantica1112(); break;
		case 122: accionSemantica122(); break;
		case 123: accionSemantica123(); break;
		case 124: accionSemantica124(); break;
		case 125: accionSemantica125(); break;
		}
	}

	private void accionSemantica125() {
		pilaAux.get(1).setTipo("cadena");
		pilaAux.pop();
	}

	private void accionSemantica124() {
		pilaAux.get(1).setTipo("logico");
		pilaAux.pop();
	}

	private void accionSemantica123() {
		pilaAux.get(1).setTipo("real");
		pilaAux.pop();
	}

	private void accionSemantica122() {
		pilaAux.get(1).setTipo("entero");
		pilaAux.pop();
	}
	/*
	Q -> , E Q1 [Q.tipo=if(Q1.tipo!=vacio)
		then E.tipo x Q1.tipo
		else E.tipo] 
	 */
	private void accionSemantica1112() {
		pilaAux.remove(2); //quitamos la coma
		accionSemantica111();
	}
	/*
	L -> E Q [L.tipo=if(Q.tipo!=vacio)
		then E.tipo x Q.tipo
		else E.tipo] 
	 */
	private void accionSemantica111() {
		pilaAux.get(2).setTipo(pilaAux.peek().getTipo().equals("vacio") ? pilaAux.get(1).getTipo() : pilaAux.get(1).getTipo()+"X"+pilaAux.get(2).getTipo());
		pilaAux.pop();pilaAux.pop(); //pop(2)
	}
	/*
	 S -> return X; [S.tipo=if (S.ret==X.tipo)
			then tipo_OK
			else tipo_Error]
	 */
	private void accionSemantica83() {
		pilaAux.pop();
		String ret;
		if(pilaAux.get(2).getRet().equals(pilaAux.pop().getTipo())) {
			ret="tipo_OK";
		}
		else {
			ret="tipo_Error";
		}
		pilaAux.get(2).setTipo(ret);
		pilaAux.pop();
	}
	/*
	S -> echo E; [S.tipo=if(E.tipo==(cadena|| entero || real))
		then tipo_OK
		else tipo_Error]
	 */
	private void accionSemantica81() {
		pilaAux.pop();
		String eTipo=pilaAux.pop().getTipo();
		if(eTipo.equals("entero")||eTipo.equals("real")||eTipo.equals("cadena")) {
			pilaAux.get(1).setTipo("tipo_OK");
		}
		else {
			pilaAux.get(1).setTipo("tipo_Error");
		}
		pilaAux.pop();
	}

	private void accionSemantica73() {
		pilaAux.peek().setTipo("tipo_OK");
	}
	/*
	C -> [B.ret=C.ret, C1.ret=C.ret]B C1 [C.tipo= if(C1.tipo==tipo_OK)
		then B.tipo
		else tipo_Error]
	*/
	private void accionSemantica72() {
		if(pilaAux.pop().getTipo().equals("tipo_OK")) {
			pilaAux.get(1).setTipo(pilaAux.pop().getTipo());
		}
		else {
			pilaAux.get(1).setTipo("tipo_Error");
		}
	}

	private void accionSemantica71() {
		aSt.getPila().get(1).setRet(pilaAux.peek().getRet());
		aSt.getPila().get(0).setRet(pilaAux.peek().getRet());
	}
	
	
	private void accionSemantica44() {
		pilaAux.get(1).setTipo("cadena");
		pilaAux.get(1).setAncho(64);
		pilaAux.pop();
	}
	private void accionSemantica43() {
		pilaAux.get(1).setTipo("logico");
		pilaAux.get(1).setAncho(1);
		pilaAux.pop();
	}
	private void accionSemantica42() {
		pilaAux.get(1).setTipo("real");
		pilaAux.get(1).setAncho(1);
		pilaAux.pop();
	}
	private void accionSemantica41() {
		pilaAux.get(1).setTipo("entero");
		pilaAux.get(1).setAncho(1);
		pilaAux.pop();
	}


	private void accionSemantica33() {
		pilaAux.get(1).setTipo("vacio");
		pilaAux.pop();
	}


	private void accionSemantica25() {
		// TODO Auto-generated method stub

	}
	/*
	 B ->[S.ret=B.ret] S [B.tipo=S.tipo]
	 */
	private void accionSemantica24() {
		aSt.getPila().peek().setRet(pilaAux.peek().getRet());
	}
	//Accción semantica de tipo sintetizado sencilla
	private void accionSemantica23() {
		pilaAux.get(1).setTipo(aSt.getPila().peek().getTipo());//sintetización del tipe de la pila auxiliar a la pila principal
		pilaAux.pop();
	}

	private void accionSemantica22() {
		// TODO Auto-generated method stub

	}

	private void accionSemantica21() {
		// TODO Auto-generated method stub

	}
	/*
	P1->[TSG:=CrearTS(), TSActual:=TSG, despG=0, ZonaDecl=false] P [DestruirTS(TSG)]
		*/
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
