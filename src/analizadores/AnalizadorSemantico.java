package analizadores;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Stack;

import auxiliar.Variable;
import tslib.TS_Gestor;

public class AnalizadorSemantico {
	private Stack<Variable> pilaAux;
	private TablaSimbolos tS;
	private int despG, despL;
	private boolean zonaDecl;
	private AnalizadorSintactico aSt;
	private GestorErrores gestErr;

	public AnalizadorSemantico(String dirTS, String dirFich) {
		tS=new TablaSimbolos(dirTS);
		pilaAux=new Stack <>();
		gestErr=new GestorErrores();
		aSt= new AnalizadorSintactico(dirFich, this);

	}

	public static void main(String[] args){
		AnalizadorSemantico aSem = new AnalizadorSemantico("TablaSimbolos.txt", "ficheroTexto.txt");
		aSem.accionSemantica11();
		aSem.aSt.analisisSi();
		aSem.accionSemantica12();
		System.out.println("fin ejecución");
		if (aSem.aSt.getParse() ==null) {
			System.out.println("La ejecución devolvió error, consulta el fichero de errores :)");
		}
		else {
			aSem.escribirTexto("D");
			for(Integer ent: aSem.aSt.getParse()) {
				aSem.escribirTexto(""+ent);
			}
		}
	}
	protected void pushAux(Variable v) {
		pilaAux.push(v);
	}
	protected TablaSimbolos getTS(){
		return tS;
	}
	public void traductorAcionSem(int id) {
		switch(id) {
		case 11:accionSemantica11(); break; 
		case 12: accionSemantica12();  break; 
		case 21: accionSemantica21(); break; 
		case 22: accionSemantica22(); break; 
		case 23: accionSemantica23(); break; //Accion semántica de tipo sintetizado
		case 231: accionSemantica231(); break;
		case 232: accionSemantica232(); break;
		case 24: accionSemantica24(); break; 
		case 25: accionSemantica25(); break; 
		case 26: accionSemantica26(); break; //Zonadecl=true
		case 27: accionSemantica27(); break;
		case 31: accionSemantica31(); break;
		case 32: accionSemantica32(); break;
		case 33: accionSemantica33(); break;
		case 331: accionSemantica331(); break;
		case 34: accionSemantica34(); break;
		case 41: accionSemantica41(); break;
		case 42: accionSemantica42(); break;
		case 43: accionSemantica43(); break;
		case 44: accionSemantica44(); break;
		case 51: accionSemantica51(); break;
		case 52: accionSemantica52(); break;
		case 53: accionSemantica53(); break;
		case 67: accionSemantica67();break;
		case 69: accionSemantica69();break;
		case 71: accionSemantica71();break;
		case 72: accionSemantica72();break;
		case 81: accionSemantica81(); break;
		case 82: accionSemantica82(); break;
		case 83: accionSemantica83(); break;
		case 84: accionSemantica84(); break;
		case 91: accionSemantica91(); break;
		case 92: accionSemantica92(); break;
		case 101: accionSemantica101();break;
		case 102: accionSemantica102();break;
		case 103: accionSemantica103();break;
		case 104: accionSemantica104(); break;
		case 105: accionSemantica105(); break;
		case 106: accionSemantica106();break;
		case 111: accionSemantica111(); break;
		case 1111: accionSemantica1111(); break;
		case 122: accionSemantica122(); break;
		case 123: accionSemantica123(); break;
		case 124: accionSemantica124(); break;
		case 125: accionSemantica125(); break;
		case 126: accionSemantica126(); break;
		case 131: accionSemantica131(); break;
		case 132: accionSemantica132();break;
		}
	}

	private void accionSemantica132() {
		Variable V1=pilaAux.peek();
		int v1Pos=Integer.parseInt(V1.getAtributo());
		if(tS.buscaTipoTS(v1Pos).equals("vacio")){
			pilaAux.peek().setTipo("entero");
			tS.setTipo(v1Pos, "entero");
			tS.setDirMemoria(v1Pos, despG);
			despG++;
		}
		else {
			pilaAux.peek().setTipo(tS.buscaTipoTS(v1Pos));
		}
	}

	private void accionSemantica131() {
		pilaAux.pop();
		int idPos =Integer.parseInt(pilaGet(2).getAtributo());
		String idTipo= tS.buscaTipoTS(idPos);
		Variable l = pilaAux.pop();
		pilaAux.pop();
		System.out.println("Parametros "+l.getTipo());
		if (idTipo.equals("función")){
			if(tS.getTipoParams(idPos).equals(l.getTipo())) {
				pilaAux.peek().setTipo(tS.getTipoRetorno(idPos));
			}
			else {
				pilaAux.peek().setTipo("tipo_Error");
				gestErr.errorParametros(); //Los parámetros de la función no son válidos
			}
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.errorFuncion();
			}
	}

	private void accionSemantica126() {
		int idPos=Integer.parseInt(pilaAux.pop().getAtributo());
		pilaAux.pop();
		if(tS.buscaTipoTS(idPos).equals("entero")) {
			pilaAux.peek().setTipo("entero");
		}
		else if(tS.buscaTipoTS(idPos).equals("vacio")) {
			tS.setTipo(idPos, "entero");
			tS.setDirMemoria(idPos, despG++);
			pilaAux.peek().setTipo("entero");
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.errorPreIncremento();//No puedes hacer preincremento de algo que no sea entero
		}
	}

	private void accionSemantica125() {
		pilaGet(1).setTipo("cadena");
		pilaAux.pop();
	}

	private void accionSemantica124() {
		pilaGet(1).setTipo("lógico");
		pilaAux.pop();
	}

	private void accionSemantica123() {
		pilaGet(1).setTipo("real");
		pilaAux.pop();
	}

	private void accionSemantica122() {
		pilaGet(1).setTipo("entero");
		pilaAux.pop();
	}
	/*
	Q -> , E Q1 [Q.tipo=if(Q1.tipo!=vacio)
		then E.tipo x Q1.tipo
		else E.tipo] 
	 */
	private void accionSemantica1111() {
		pilaRemove(2); //quitamos la coma
		accionSemantica111();
	}
	/*
	L -> E Q [L.tipo=if(Q.tipo!=vacio)
		then E.tipo x Q.tipo
		else E.tipo] 
	 */
	private void accionSemantica111() {
		if(pilaAux.peek().getTipo().equals("vacio")) {
			pilaGet(2).setTipo(pilaGet(1).getTipo());
		}
		else {
			pilaGet(2).setTipo(pilaGet(1).getTipo()+"X"+pilaAux.peek().getTipo());
		}
		pilaAux.pop();pilaAux.pop(); //pop(2)
	}

	/*U1 -> + V U11[U1.tipo=if(U11.tipo==vacio)||((V.tipo==U1.tipo)&&((V.tipo==entero) || (V.tipo==real)))
			then V.tipo
			else Tipo_Error]
	 */
	private void accionSemantica106() {
		Variable U11=pilaAux.pop();
		String U11Tipo=U11.getTipo();
		Variable V=pilaAux.pop();	
		String VTipo=V.getTipo();
		pilaAux.pop();
		if(U11Tipo.equals("vacio")||U11Tipo.equals(VTipo)&&(VTipo.equals("entero")||VTipo.equals("real"))) {
			pilaAux.peek().setTipo(VTipo);
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.errorOp(V.getTipo(), U11.getTipo());//No coinciden los tipos
		}

	}

	/*U -> V U1 [U.tipo=if(U1.tipo==vacio) 
then V.tipo
else if((V.tipo==U1.tipo) &&((V.tipo==entero) || (V.tipo==real)))
then V.tipo
else Tipo_Error]
	 */
	private void accionSemantica105() {
		Variable U1=pilaAux.pop();
		String U1Tipo=U1.getTipo();
		Variable V=pilaAux.pop();	
		String VTipo=V.getTipo();
		if(U1Tipo.equals("vacio")) {
			pilaAux.peek().setTipo(VTipo);
		}
		else if(U1Tipo.equals(VTipo)&&(VTipo.equals("entero")||VTipo.equals("real"))){
			pilaAux.peek().setTipo(VTipo);
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.errorOp(VTipo, U1Tipo);//Operación no valida
		}
	}

	/*R1 -> == U R11 [R1.tipo=if((R11.tipo==vacio) || (R11.tipo==U.tipo) )
			then U.tipo
else Tipo_Error]
	 */
	private void accionSemantica104() {
		Variable R11=pilaAux.pop();
		String R11Tipo=R11.getTipo();
		Variable U=pilaAux.pop();	
		String UTipo=U.getTipo();
		pilaAux.pop();
		if(R11Tipo.equals("vacio")||(R11Tipo.equals(UTipo))){
			pilaAux.peek().setTipo(UTipo);
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.errorOp(U.getTipo(), R11.getTipo());//Error, tipo no coincide
		}
	}

	/*R -> U R1 [R.tipo=if(R1.tipo==vacio)
then U.tipo
else if(U.tipo==R1.tipo)
	then lógico
	else Tipo_Error]
	 */
	private void accionSemantica103() {
		Variable R1=pilaAux.pop();
		String R1Tipo=R1.getTipo();
		Variable U=pilaAux.pop();	
		String UTipo=U.getTipo();
		if(R1Tipo.equals("vacio")) {
			pilaAux.peek().setTipo(UTipo);
		}
		else if(UTipo.equals(R1Tipo)) {
			pilaAux.peek().setTipo("lógico");
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.errorCmp(U.getTipo(), R1.getTipo()); //no coinciden tipos
		}

	}
	/*E1 -> || R E11 [E1.tipo=if((R.tipo == lógico) && ((E11.tipo ==lógico)||(E11.tipo==vacio)))
					then lógico
					else Tipo_error]
	 */
	private void accionSemantica102() {
		Variable E1=pilaAux.pop();
		String E1Tipo=E1.getTipo();
		Variable R=pilaAux.pop();	
		String RTipo=R.getTipo();
		pilaAux.pop();
		if(RTipo.equals("lógico")&&(E1Tipo.equals("lógico")||E1Tipo.equals("vacio"))){
			pilaAux.peek().setTipo(RTipo);
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.errorOp(R.getTipo(), E1.getTipo());
		}
	}

	/*E -> R E1 [E.tipo=if(E1.tipo==vacio)
	then R.tipo
	else if((E1.tipo==lógico)&&(R.tipo==lógico))
	then lógico
	else Tipo_Error
	 */
	private void accionSemantica101() {
		Variable E1=pilaAux.pop();
		String E1Tipo=E1.getTipo();
		Variable R=pilaAux.pop();	
		String RTipo=R.getTipo();
		if(E1Tipo.equals("vacio")) {
			pilaAux.peek().setTipo(RTipo);
		}
		else if(E1Tipo.equals("lógico")&&RTipo.equals("lógico")){
			pilaAux.peek().setTipo(RTipo);
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.errorCmp(R.getTipo(), E1.getTipo());
		}
	}

	private void accionSemantica92() {
		pilaAux.pop(); pilaAux.pop();
		int idPos =Integer.parseInt(pilaGet(2).getAtributo());
		String idTipo= tS.buscaTipoTS(idPos);
		Variable l = pilaAux.pop();
		pilaAux.pop();
		if (idTipo.equals("función")){
			if(tS.getTipoParams(idPos).equals(l.getTipo())) {
			pilaAux.peek().setTipo("tipo_OK");
			}
			else {
				pilaAux.peek().setTipo("tipo_Error");
				gestErr.errorParametros(); //Los parámetros de la función no son válidos
			}
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.errorFuncion();
			}
	}

	private void accionSemantica91() {
		pilaAux.pop();
		System.out.println(pilaAux.peek());
		int idPos = Integer.parseInt(pilaGet(2).getAtributo());
		String idTipo=tS.buscaTipoTS(idPos);
		if(idTipo.equals(pilaAux.peek().getTipo())) {
			pilaAux.pop();pilaAux.pop();
			pilaAux.peek()	.setTipo("tipo_OK");
			}
		else if(idTipo.equals("vacio") && pilaAux.peek().getTipo().equals("entero")) {
			pilaAux.pop();pilaAux.pop();
			pilaAux.peek()	.setTipo("tipo_OK");
			tS.setTipo(idPos, "entero");
			tS.setDirMemoria(idPos, despG++);
		}
		else {
			pilaGet(2).setTipo("tipo_Error");
			gestErr.errorAsig(idTipo, pilaAux.pop().getTipo());
			pilaAux.pop();
		}
	}
	private void accionSemantica84() {
		Variable id=pilaAux.peek();
		aSt.getPila().peek().setAtributo(id.getAtributo());
	}
	/*
	 S -> return X; [S.tipo=if (S.ret==X.tipo)
			then tipo_OK
			else tipo_Error]
	 */
	private void accionSemantica83() {
		pilaAux.pop();
		String ret;
		if(pilaGet(2).getRet()!=null) {
			if(pilaGet(2).getRet().equals(pilaAux.peek().getTipo())) {
				ret="tipo_OK";
			}
			else {
				ret="tipo_Error";
				gestErr.error83_1(pilaGet(2).getRet(), pilaAux.peek().getTipo());
			}
		}
		else {
			ret="tipo_Error";
			gestErr.error83_2();
		}
		pilaGet(2).setTipo(ret);
		pilaAux.pop();
		pilaAux.pop();
	}

	/*S -> prompt id;[if(BuscarTipoTs(id.pos)==(entero||cadena||real)
	then S.tipo=tipo_Ok
	else if(BuscaTipoTS(id.pos)==vacio)
	then SetTipoTSG(id.pos, entero), SetDirMem(despG), despG++, S.tipo=tipo_Ok
	else tipo_error]
	 */
	private void accionSemantica82() {
		pilaAux.pop();
		Variable id=pilaAux.pop();
		int idPos=Integer.parseInt(id.getAtributo());
		pilaAux.pop();
		if(tS.buscaTipoTS(idPos).equals("entero")||tS.buscaTipoTS(idPos).equals("cadena")||tS.buscaTipoTS(idPos).equals("real")) {
			pilaAux.peek().setTipo("tipo_OK");
		}
		else if(tS.buscaTipoTS(idPos).equals("vacio")) {
			tS.setTipo(idPos, "entero");
			tS.setDirMemoria(idPos, despG++);
			pilaAux.peek().setTipo("tipo_OK");
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.error80();
		}
	}
	/*
	S -> echo E; [S.tipo=if(E.tipo==(cadena|| entero || real))
		then tipo_OK
		else tipo_Error]
	 */
	private void accionSemantica81() {
		pilaAux.pop(); // ;
		String eTipo=pilaAux.pop().getTipo();
		pilaAux.pop();
		if(eTipo.equals("entero")||eTipo.equals("real")||eTipo.equals("cadena")) {
			pilaAux.peek().setTipo("tipo_OK");
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.error80();
		}
	}

	/*
	C -> [B.ret=C.ret, C1.ret=C.ret]B C1 [C.tipo= if(C1.tipo==tipo_OK)
		then B.tipo
		else tipo_Error]
	 */
	private void accionSemantica72() {
		if(pilaAux.pop().getTipo().equals("tipo_OK")) {
			pilaGet(1).setTipo(pilaAux.peek().getTipo());
			pilaAux.pop();
		}
		else {
			pilaAux.pop();
			pilaAux.peek().setTipo("tipo_Error");
		}
	}

	private void accionSemantica71() {

		aSt.getPila().peek().setRet(pilaGet(1).getRet());
	}

	/*K-> , id T K1 [repetido]*/
	private void accionSemantica69() {
		Variable K1=pilaAux.pop();
		Variable T=pilaAux.pop();
		Variable id=pilaAux.pop();
		pilaAux.pop();
		int idPos=Integer.parseInt(id.getAtributo());
		tS.setTipo(idPos, T.getTipo());
		tS.setDirMemoria(idPos, despL);
		despL+=T.getAncho();
		if(!K1.getTipo().equals("vacio")) {
			pilaAux.peek().setTipo(T.getTipo()+"X"+K1.getTipo());
		}
		else {
			pilaAux.peek().setTipo(T.getTipo());
		}
	}

	private void accionSemantica67() {
		Variable K=pilaAux.pop();
		Variable T=pilaAux.pop();
		Variable id=pilaAux.pop();
		int idPos=Integer.parseInt(id.getAtributo());
		tS.setTipo(idPos, T.getTipo());
		tS.setDirMemoria(idPos, despL);
		despL+=T.getAncho();
		if(!K.getTipo().equals("vacio")) {
			pilaAux.peek().setTipo(T.getTipo()+"X"+K.getTipo());
		}
		else {
			pilaAux.peek().setTipo(T.getTipo());
		}
	}
	/*
	F -> function id [TSL=CrearTS(), TSActual=TSL, despL=0, InsertarETQ(id.pos, newETQ)] 
	H ( A ){ [InsertaTipoTS(id.pos, A.tipo→H.tipo),C.ret=H.tipo] 
	C } [if(C.tipo==tipo_Error) then Error(...)
	      DestruirTS(TSL), TSActual= TSG]
	 */
	private void accionSemantica53() {
		pilaAux.pop();
		if(pilaAux.pop().getTipo().equals("tipo_Error")) {
			gestErr.errorCuerpoFuncion();
		}
		tS.escribirTablaLocal();
		tS.destruirTablaLocal();
		tS.setTsActual(TS_Gestor.Tabla.GLOBAL);
		pilaAux.pop(); pilaAux.pop(); pilaAux.pop(); pilaAux.pop(); pilaAux.pop(); pilaAux.pop(); pilaAux.pop();
	}
	private void accionSemantica52() {
		int idPos=Integer.parseInt(pilaGet(5).getAtributo());
		tS.insertaTipoFuncion(idPos,pilaGet(2).getTipo().split("X"), pilaGet(4).getTipo());
		tS.insertarEtiqueta(Integer.parseInt(pilaGet(5).getAtributo()));
		aSt.getPila().peek().setRet(pilaGet(4).getTipo()); 
	}
	private void accionSemantica51() {
		tS.crearTablaLocal();
		tS.setTsActual(TS_Gestor.Tabla.LOCAL);
		despL=0;

	}

	private void accionSemantica44() {
		pilaGet(1).setTipo("cadena");
		pilaGet(1).setAncho(64);
		pilaAux.pop();
	}
	private void accionSemantica43() {
		pilaGet(1).setTipo("lógico");
		pilaGet(1).setAncho(1);
		pilaAux.pop();
	}
	private void accionSemantica42() {
		pilaGet(1).setTipo("real");
		pilaGet(1).setAncho(1);
		pilaAux.pop();
	}
	private void accionSemantica41() {
		pilaGet(1).setTipo("entero");
		pilaGet(1).setAncho(1);
		pilaAux.pop();
	}

	private void accionSemantica34() {
		pilaAux.peek().setTipo("tipo_OK");
	}

	private void accionSemantica33() {
		pilaGet(1).setTipo("vacio");
		pilaAux.pop();
	}

	private void accionSemantica32() {
		int idPos=Integer.parseInt(pilaAux.pop().getAtributo());
		pilaAux.pop();
		if(tS.buscaTipoTS(idPos).equals("entero")) {
			pilaAux.peek().setTipo("tipo_OK");
		}
		else if(tS.buscaTipoTS(idPos).equals("vacio")) {
			tS.setTipo(idPos, "entero");
			tS.setDirMemoria(idPos, despG++);
			pilaAux.peek().setTipo("tipo_OK");
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.errorPreIncremento();
		}
	}
	
	private void accionSemantica331() {
		pilaAux.peek().setTipo("vacio");
	}

	private void accionSemantica31() {//Incompleta, falta lo de la memoria
		Variable E=pilaAux.pop();
		pilaAux.pop();
		Variable id=pilaAux.pop();
		id.setTipo(tS.buscaTipoTS(Integer.parseInt(id.getAtributo())));
		if(!id.getTipo().equals("vacio")) {
			if(id.getTipo().equals(E.getTipo())){
				pilaAux.peek().setTipo("tipo_OK");
			}
			else if(E.getTipo().equals("entero")) {
				pilaAux.peek().setTipo("tipo_OK");
				tS.setTipo(Integer.parseInt(id.getAtributo()), "entero");
				tS.setDirMemoria(Integer.parseInt(id.getAtributo()), despG);
				despG++;
			}
		}
		else{
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.errorAsig(id.getTipo(), E.getTipo());
		}
	}
	
	private void accionSemantica27() {
	    zonaDecl = false;
	    zonaDeclaracion();
	}
	
public void accionSemantica26() {
	zonaDecl=true;
	zonaDeclaracion();

}
	/*
	 B ->[ZonaDeclaracion=true] let id TD;[B.tipo=if((D.tipo==T.tipo)|| (D.tipo==vacio))
	then tipo_Ok 
	else Tipo_Error
	SetTipoTs(id.pos, T.tipo), 
	if(TSActual==TSG)
	then SetDirMem(despG), despG+=T.ancho
	else SetDirMem(despL), despL+=T.ancho, ZonaDeclaracion=false]
	 */
	private void accionSemantica25() {
		pilaAux.pop(); //quitamos el ; 
		Variable d = pilaAux.pop();
	    Variable t = pilaAux.pop();
	    Variable id = pilaAux.pop();
	    pilaAux.pop(); //quitamos el let
		int idPos= Integer.parseInt(id.getAtributo());
		if((d.getTipo().equals(t.getTipo())|| d.getTipo().equals("vacio"))){
			pilaAux.peek().setTipo("tipo_OK");
			tS.setTipo(idPos, t.getTipo());
			if(tS.getTsActual().equals(TS_Gestor.Tabla.GLOBAL)) {
				tS.setDirMemoria(idPos, despG); //igual es necesario comprobar en que TS lo hemos puesto
				despG+=t.getAncho();
			}
			else {
				tS.setDirMemoria(idPos, despL);
				despL+=t.getAncho();
			}
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.errorAsig(t.getTipo(), d.getTipo());
		}
	}
	/*
	 B ->[S.ret=B.ret] S [B.tipo=S.tipo]
	 */
	private void accionSemantica24() {
		aSt.getPila().peek().setRet(pilaAux.peek().getRet());
	}
	//Accción semantica de tipo sintetizado sencilla
	private void accionSemantica23() {
		pilaGet(1).setTipo(pilaAux.peek().getTipo());//sintetización del tipe de la pila auxiliar a la pila principal
		pilaAux.pop();

	}
	
	private void accionSemantica231() {
		pilaRemove(1);
		accionSemantica23();
	}
	
	private void accionSemantica232() {
		pilaAux.pop();
		accionSemantica231();
	}
/*
 B-> for ( id D ; E ; G ) { C }[id.tipo = BuscaTipoTS(id.pos), if (id.tipo==vacio) then SetTipo(id.pos, entero), SetdirMemoria(id.pos, despG), despG++
if ((D.tipo==id.tipo || D.tipo==vacio) && (E.tipo==lógico) &&  (G.tipo==tipo_OK))
then C.tipo
else tipo_Error]
*/
	private void accionSemantica22() {
		pilaAux.pop();
		int idPos= Integer.parseInt(pilaGet(8).getAtributo());
		String idTipo = tS.buscaTipoTS(idPos);
		if(idTipo.equals("vacio")) {
			tS.setTipo(idPos, "entero");
			tS.setDirMemoria(idPos, despG++);
		}
		String d = pilaGet(7).getTipo();
		String e = pilaGet(5).getTipo();
		String g = pilaGet(3).getTipo();
		if((d.equals(idTipo)|| d.equals("vacio"))) {
			if(e.equals("lógico")) {
				if(g.equals("tipo_OK")) {
					pilaGet(11).setTipo(pilaAux.peek().getTipo());
				}
				else {
				pilaGet(11).setTipo("tipo_Error");
				gestErr.error22();
				}
			}
			else {
				pilaGet(11).setTipo("tipo_Error");
				gestErr.error21();
			}
		}
		else {
			pilaGet(11).setTipo("tipo_Error");
			gestErr.errorAsig(idTipo, d);
		}
		pilaAux.pop();pilaAux.pop();pilaAux.pop();pilaAux.pop();pilaAux.pop();pilaAux.pop();pilaAux.pop();pilaAux.pop();pilaAux.pop();pilaAux.pop();pilaAux.pop();
	}
	/* [B.tipo=if (E.tipo==lógico)
           then S.tipo
           else tipo_Error]
	 */
	private void accionSemantica21() {
		Variable S=pilaAux.pop();
		pilaAux.pop();
		Variable E=pilaAux.pop();
		pilaAux.pop();
		pilaAux.pop();
		if(E.getTipo().equals("lógico")){
			pilaAux.peek().setTipo(S.getTipo());
		}
		else {
			pilaAux.peek().setTipo("tipo_Error");
			gestErr.error21();
		}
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
		tS.setTsActual(TS_Gestor.Tabla.GLOBAL);
		despG=0;
		zonaDecl=false;
		zonaDeclaracion();

	}

	protected void zonaDeclaracion() {
		aSt.zonaDecl(zonaDecl); 
	}
	
	private Variable pilaGet(int i) {
		return pilaAux.get(pilaAux.size()-1-i);
	}
	
	private void pilaRemove(int i) {
		pilaAux.remove(pilaAux.size()-1-i);
	}
	
	protected GestorErrores getGestorErrores() {
		return gestErr;
	}
	
	private void escribirTexto(String string) {
		try (FileWriter escritor = new FileWriter("parse.txt", true)) {
			escritor.write(string + " ");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}