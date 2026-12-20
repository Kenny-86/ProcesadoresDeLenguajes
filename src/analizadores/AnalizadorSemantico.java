package analizadores;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Stack;

import auxiliar.Variable;
import tslib.TS_Gestor;

public class AnalizadorSemantico {
	private Stack<Variable> pilaAux;
	private TablaSimbolos tS;
	private TS_Gestor.Tabla tsActual;
	private int despG, despL;
	private boolean zonaDecl;
	private AnalizadorSintactico aSt;

	public AnalizadorSemantico(String dirTS, String dirFich) {
		tS=new TablaSimbolos(dirTS);
		pilaAux=new Stack <>();
		aSt= new AnalizadorSintactico(dirFich, this);
	}
	
	public static void main(String[] args){
		AnalizadorSemantico aSem = new AnalizadorSemantico("TablaSimbol.txt", "ficheroTexto.txt");
		aSem.accionSemantica11();
		aSem.aSt.analisisSi();
		aSem.accionSemantica12();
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
		case 83: accionSemantica83(); break;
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
		pilaAux.pop();
		Variable V1=pilaAux.peek();
		int v1Pos=Integer.parseInt(V1.getAtributo());
		if(tS.buscaTipoTS(v1Pos).equals("vacio")){
			aSt.getPila().peek().setTipo("entero");
			tS.setTipo(v1Pos, "entero");
			tS.setDirMemoria(v1Pos, despG);
			despG++;
		}
		else {
			aSt.getPila().peek().setTipo(tS.buscaTipoTS(v1Pos));
		}
	}
	
	private void accionSemantica131() {
		pilaAux.pop();
		int idPos =Integer.parseInt(pilaAux.get(2).getAtributo());
		String idTipo= tS.buscaTipoTS(idPos);
		if (idTipo.equals("función") && tS.getTipoParams(idPos).equals(pilaAux.pop().getTipo())){
			pilaAux.pop();
			pilaAux.peek().setTipo(tS.getTipoFuncion(idPos));
		}
		else {
			pilaAux.pop();
			pilaAux.peek().setTipo("tipo_Error");
			//llamada al gestor de errores.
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
			//llamada al gestor de errores
		}
	}
	
	private void accionSemantica125() {
		pilaAux.get(1).setTipo("cadena");
		pilaAux.pop();
	}

	private void accionSemantica124() {
		pilaAux.get(1).setTipo("lógico");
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
	private void accionSemantica1111() {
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
	then lógico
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
			aSt.getPila().peek().setTipo("lógico");
		}
		else aSt.getPila().peek().setTipo("tipo_Error");
	}
	/*E1 -> || R E11 [E1.tipo=if((R.tipo == lógico) && ((E11.tipo ==lógico)||(E11.tipo==vacio)))
					then lógico
					else Tipo_error]
	 */
	private void accionSemantica102() {
		Variable E1=aSt.getPila().pop();
		String E1Tipo=E1.getTipo();
		Variable R=aSt.getPila().pop();	
		String RTipo=R.getTipo();
		if(RTipo.equals("lógico")&&(E1Tipo.equals("lógico")||E1Tipo.equals("vacio"))){
			aSt.getPila().peek().setTipo(RTipo);
		}
		else {
			aSt.getPila().peek().setTipo("tipo_Error");
		}
	}

	/*E -> R E1 [E.tipo=if(E1.tipo==vacio)
	then R.tipo
	else if((E1.tipo==lógico)&&(R.tipo==lógico))
	then lógico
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
		else if(E1Tipo.equals("lógico")&&RTipo.equals("lógico")){
			aSt.getPila().peek().setTipo(RTipo);
		}
		else aSt.getPila().peek().setTipo("tipo_Error");
	}
	
	private void accionSemantica92() {
		pilaAux.pop(); pilaAux.pop();
		int idPos =Integer.parseInt(pilaAux.get(2).getAtributo());
		String idTipo= tS.buscaTipoTS(idPos);
		if (idTipo.equals("función") && tS.getTipoParams(idPos).equals(pilaAux.pop().getTipo())){
			pilaAux.pop();
			pilaAux.peek().setTipo("tipo_OK");
		}
		else {
			pilaAux.pop();
			pilaAux.peek().setTipo("tipo_Error");
			//llamada al gestor de errores.
		}
	}
	
	private void accionSemantica91() {
		pilaAux.pop();
		int idPos = Integer.parseInt(pilaAux.get(2).getAtributo());
		String idTipo=tS.buscaTipoTS(idPos);
		if(idTipo.equals(pilaAux.pop().getTipo())) {
			pilaAux.pop();
			pilaAux.peek()	.setTipo("tipo_OK");
			}
		else if(idTipo.equals("vacio") && pilaAux.pop().getTipo().equals("entero")) {
			pilaAux.pop();
			pilaAux.peek()	.setTipo("tipo_OK");
			tS.setTipo(idPos, "entero");
			tS.setDirMemoria(idPos, despG++);
			
		}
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
			pilaAux.pop();
			pilaAux.get(1).setTipo("tipo_Error");
		}
	}
	
	private void accionSemantica71() {
		aSt.getPila().get(0).setRet(pilaAux.get(1).getRet());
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
		zonaDecl=false;
		zonaDeclaracion();
		if(!K1.getTipo().equals("vacio")) {
			aSt.getPila().peek().setTipo(T.getTipo()+"x"+K1.getTipo());
		}
		else {
			aSt.getPila().peek().setTipo(T.getTipo());
		}
	}

	private void accionSemantica67() {
		zonaDecl=true;
		zonaDeclaracion();
		Variable K=pilaAux.pop();
		Variable T=pilaAux.pop();
		Variable id=pilaAux.pop();
		int idPos=Integer.parseInt(id.getAtributo());
		tS.setTipo(idPos, T.getTipo());
		tS.setDirMemoria(idPos, despL);
		despL+=T.getAncho();
		zonaDecl=false;
		zonaDeclaracion();
		if(!K.getTipo().equals("vacio")) {
			aSt.getPila().peek().setTipo(T.getTipo()+"x"+K.getTipo());
		}
		else {
			aSt.getPila().peek().setTipo(T.getTipo());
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
			//llamada al gestor de errores
		}
		tS.escribirTablaLocal();
		tS.destruirTablaLocal();
		tsActual=TS_Gestor.Tabla.GLOBAL;
		pilaAux.pop(); pilaAux.pop(); pilaAux.pop(); pilaAux.pop(); pilaAux.pop(); pilaAux.pop(); pilaAux.pop();
	}
	private void accionSemantica52() {
		int idPos=Integer.parseInt(pilaAux.get(4).getAtributo());
		tS.insertaTipoFuncion(idPos, pilaAux.get(1).getTipo().split("x"), pilaAux.get(3).getTipo());
		aSt.getPila().peek().setRet(pilaAux.get(3).getTipo()); 
		
	}
	private void accionSemantica51() {
		tS.crearTablaLocal();
		tsActual = TS_Gestor.Tabla.LOCAL;
		despL=0;
		tS.insertarEtiqueta(Integer.parseInt(pilaAux.peek().getAtributo()));
	}

	private void accionSemantica44() {
		pilaAux.get(1).setTipo("cadena");
		pilaAux.get(1).setAncho(64);
		pilaAux.pop();
	}
	private void accionSemantica43() {
		pilaAux.get(1).setTipo("lógico");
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

	private void accionSemantica34() {
		pilaAux.pop();
		pilaAux.peek().setTipo("tipo_OK");
	}
	
	private void accionSemantica33() {
		pilaAux.get(1).setTipo("vacio");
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
			//llamada al gestor de errores
		}
	}
	
	private void accionSemantica331() {
		pilaAux.get(1).setTipo("vacio");
	}

	private void accionSemantica31() {//Incompleta, falta lo de la memoria
		Variable E=aSt.getPila().pop();
		aSt.getPila().pop();
		Variable id=aSt.getPila().pop();
		id.setTipo(tS.buscaTipoTS(Integer.parseInt(id.getAtributo())));
		if(!id.getTipo().equals("vacio")) {
			if(id.getTipo().equals(E.getTipo())){
				aSt.getPila().peek().setTipo(E.getTipo());
			}
			else if(E.getTipo().equals("entero")) {
				aSt.getPila().peek().setTipo(E.getTipo());
				tS.setTipo(Integer.parseInt(id.getAtributo()), "entero");
				tS.setDirMemoria(Integer.parseInt(id.getAtributo()), despG);
				despG++;
			}
		}
		else{
			aSt.getPila().peek().setTipo("tipo_Error");
		}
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
		int idPos= Integer.parseInt(pilaAux.get(2).getAtributo());
		if((pilaAux.peek().getTipo().equals(pilaAux.get(1).getAtributo())|| pilaAux.peek().getTipo().equals("vacio"))){
			pilaAux.get(4).setTipo("tipo_OK");
			if(tsActual.equals(TS_Gestor.Tabla.GLOBAL)) {
				tS.setDirMemoria(idPos, despG); //igual es necesario comprobar en que TS lo hemos puesto
				despG+=pilaAux.get(1).getAncho();
			}
			else {
				tS.setDirMemoria(idPos, despL);
				despL+=pilaAux.get(1).getAncho();
			}
			zonaDecl=false;
		}
		else {
			pilaAux.get(4).setTipo("tipo_OK");
			//llamada al gestor de errores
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
		pilaAux.get(1).setTipo(aSt.getPila().pop().getTipo());//sintetización del tipe de la pila auxiliar a la pila principal
	}
	
	private void accionSemantica231() {
		pilaAux.remove(1);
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
		int idPos= Integer.parseInt(pilaAux.get(8).getAtributo());
		String idTipo = tS.buscaTipoTS(idPos);
		if(idTipo.equals("vacio")) {
			tS.setTipo(idPos, "entero");
			tS.setDirMemoria(idPos, despG++);
		}
		String d = pilaAux.get(7).getTipo();
		String e = pilaAux.get(5).getTipo();
		String g = pilaAux.get(3).getTipo();
		pilaAux.get(11).setTipo(((d.equals(idTipo)|| d.equals("vacio")) && e.equals("lógico")&&g.equals("tipo_OK"))? pilaAux.peek().getTipo() : "tipo_Error");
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
			aSt.getPila().peek().setTipo(S.getTipo());
		}
		else {
			aSt.getPila().peek().setTipo("tipo_Error");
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
		tsActual=TS_Gestor.Tabla.GLOBAL;
		despG=0;
		zonaDecl=false;
		zonaDeclaracion();
	}

	private void zonaDeclaracion() {
		aSt.setZona(zonaDecl);
	}
	
	private void escribirTexto(String string) {
		try (FileWriter escritor = new FileWriter("parse.txt", true)) {
			escritor.write(string + " ");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}