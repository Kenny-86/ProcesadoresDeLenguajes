package analizadores;

//import java.io.FileWriter;
//import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;

import auxiliar.Variable;

public class AnalizadorSintactico {
	/*private final String[] terminales= {"if","(", ")","for","id", "=",";","{", "}", "let", "int", "float", "boolean", "string", "function", "void", "||",
			"==", "+", "-", ",", "echo", "prompt", "return", "ent", "cad", "real", "veracidad", "++"};
	private final String[] noTerminales = {"P", "B", "F", "E","E1","G","T","D","U","U1","H","A","C","S","S1","L","R","R1","V","V1","Q","X","K" };
	 */
	private final Variable axioma = new Variable("P","");
	private AnalizadorLexico aLexico;
	private GestorErrores gestErr;
	private Stack<Variable> pila;
	private final static String[][] M= {
			// A
			{"err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "26:id:T:K:67", "err", "err", "err", "err", "err", "err", "err", "err", "void:33", "err", "err", "err", "err"},
			// B
			{"err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "24:S:23", "err", "err", "for:(:id:D:;:E:;:G:):{:C:}:22", "err", "24:S:23", "if:(:E:):S:21", "err", "26:let:id:27:T:D:;:25", "24:S:23", "err", "24:S:23", "err", "err", "err", "err", "err", "err", "err"},
			// C
			{"err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "24:B:71:C:72", "err", "err", "24:B:71:C:72", "err", "24:B:71:C:72", "24:B:71:C:72", "err", "24:B:71:C:72", "24:B:71:C:72", "err", "24:B:71:C:72", "err", "err", "err", "err", "err", "34", "err"},
			// D
			{"err", "err", "err", "err", "err", "err", "331", "=:E:231", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err"},
			// E
			{"R:E1:101", "err", "err", "R:E1:101", "err", "err", "err", "err", "err", "err", "R:E1:101", "err", "R:E1:101", "err", "err", "err", "R:E1:101", "err", "err", "err", "err", "R:E1:101", "err", "err", "R:E1:101", "err", "err", "err", "err", "err"},
			// E1
			{"err", "331", "err", "err", "331", "err", "331", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "||:R:E1:102", "err", "err"},
			// F
			{"err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "26:function:id:51:H:(:A:):27:{:52:C:}:53", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err"},
			// G
			{"err", "34", "err", "++:id:32", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "id:=:E:31", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err"},
			// H
			{"err", "err", "err", "err", "err", "err", "err", "err", "err", "T:23", "err", "err", "err", "T:23", "err", "err", "err", "err", "T:23", "err", "err", "err", "err", "T:23", "err", "void:33", "err", "err", "err", "err"},
			// K
			{"err", "331", "err", "err", ",:id:T:K:69", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err"},
			// L
			{"E:Q:111", "331", "err", "E:Q:111", "err", "err", "err", "err", "err", "err", "E:Q:111", "err", "E:Q:111", "err", "err", "err", "E:Q:111", "err", "err", "err", "err", "E:Q:111", "err", "err", "E:Q:111", "err", "err", "err", "err", "err"},
			// P
			{"err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "B:P", "err", "err", "B:P", "F:P", "B:P", "B:P", "err", "B:P", "B:P", "err", "B:P", "err", "err", "err", "err", "err", "err", ""},
			// Q
			{"err", "331", "err", "err", ",:E:Q:1111", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err"},
			// R
			{"U:R1:103", "err", "err", "U:R1:103", "err", "err", "err", "err", "err", "err", "U:R1:103", "err", "U:R1:103", "err", "err", "err", "U:R1:103", "err", "err", "err", "err", "U:R1:103", "err", "err", "U:R1:103", "err", "err", "err", "err", "err"},
			// R1
			{"err", "331", "err", "err", "331", "err", "331", "err", "==:U:R1:104", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "331", "err", "err"},
			// S
			{"err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "echo:E:;:81", "err", "err", "err", "err", "id:84:S1:231", "err", "err", "err", "prompt:id:;:82", "err", "return:X:;:83", "err", "err", "err", "err", "err", "err", "err"},
			// S1
			{"(:L:):;:92", "err", "err", "err", "err", "err", "err", "=:E:;:91", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err"},
			// T
			{"err", "err", "err", "err", "err", "err", "err", "err", "err", "boolean:43", "err", "err", "err", "float:42", "err", "err", "err", "err", "int:41", "err", "err", "err", "err", "string:44", "err", "err", "err", "err", "err", "err"},
			// U
			{"V:U1:105", "err", "err", "V:U1:105", "err", "err", "err", "err", "err", "err", "V:U1:105", "err", "V:U1:105", "err", "err", "err", "V:U1:105", "err", "err", "err", "err", "V:U1:105", "err", "err", "V:U1:105", "err", "err", "err", "err", "err"},
			// U1
			{"err", "331", "+:V:U1:106", "err", "331", "-:V:U1:106", "331", "err", "331", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "331", "err", "err"},
			// V
			{"(:E:):232", "err", "err", "++:id:126", "err", "err", "err", "err", "err", "err", "cad:125", "err", "ent:122", "err", "err", "err", "id:84:V1:231", "err", "err", "err", "err", "real:123", "err", "err", "veracidad:124", "err", "err", "err", "err", "err"},
			// V1
			{"(:L:):131", "132", "132", "err", "132", "132", "132", "err", "132", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "err", "132", "err", "err"},
			// X
			{"E:23", "err", "err", "E:23", "err", "err", "331", "err", "err", "err", "E:23", "err", "E:23", "err", "err", "err", "E:23", "err", "err", "err", "err", "E:23", "err", "err", "E:23", "err", "err", "err", "err", "err"}
	};
	private final int[][]nRegla= {
			{ 0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0, 20,  0,  0,  0,  0,  0,  0,  0,  0, 21,  0,  0,  0,  0},  // A
			{ 0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  6,  0,  0,  5,  0,  6,  4,  0,  7,  6,  0,  6,  0,  0,  0,  0,  0,  0,  0},  // B
			{ 0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0, 24,  0,  0, 24,  0, 24, 24,  0, 24, 24,  0, 24,  0,  0,  0,  0,  0, 25,  0},  // C
			{ 0,  0,  0,  0,  0,  0, 16, 15,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0},  // D
			{32,  0,  0, 32,  0,  0,  0,  0,  0,  0, 32,  0, 32,  0,  0,  0, 32,  0,  0,  0,  0, 32,  0,  0, 32,  0,  0,  0,  0,  0},  // E
			{ 0, 34,  0,  0, 34,  0, 34,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0, 33,  0,  0},  // E1
			{ 0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0, 17,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0},  // F
			{ 0, 10,  0,  9,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  8,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0},  // G
			{ 0,  0,  0,  0,  0,  0,  0,  0,  0, 18,  0,  0,  0, 18,  0,  0,  0,  0, 18,  0,  0,  0,  0, 18,  0, 19,  0,  0,  0,  0},  // H
			{ 0, 23,  0,  0, 22,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0},  // K
			{42, 43,  0, 42,  0,  0,  0,  0,  0,  0, 42,  0, 42,  0,  0,  0, 42,  0,  0,  0,  0, 42,  0,  0, 42,  0,  0,  0,  0,  0},  // L
			{ 0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  1,  0,  0,  1,  2,  1,  1,  0,  1,  1,  0,  1,  0,  0,  0,  0,  0,  0,  3},  // P
			{ 0, 45,  0,  0, 44,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0},  // Q
			{35,  0,  0, 35,  0,  0,  0,  0,  0,  0, 35,  0, 35,  0,  0,  0, 35,  0,  0,  0,  0, 35,  0,  0, 35,  0,  0,  0,  0,  0},  // R
			{ 0, 37,  0,  0, 37,  0, 37,  0, 36,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0, 37,  0,  0},  // R1
			{ 0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0, 27,  0,  0,  0,  0, 26,  0,  0,  0, 28,  0, 29,  0,  0,  0,  0,  0,  0,  0},  // S
			{31,  0,  0,  0,  0,  0,  0, 30,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0},  // S1
			{ 0,  0,  0,  0,  0,  0,  0,  0,  0, 13,  0,  0,  0, 12,  0,  0,  0,  0, 11,  0,  0,  0,  0, 14,  0,  0,  0,  0,  0,  0},  // T
			{38,  0,  0, 38,  0,  0,  0,  0,  0,  0, 38,  0, 38,  0,  0,  0, 38,  0,  0,  0,  0, 38,  0,  0, 38,  0,  0,  0,  0,  0},  // U
			{ 0, 41, 39,  0, 41, 40, 41,  0, 41,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0, 41,  0,  0},  // U1
			{49,  0,  0, 54,  0,  0,  0,  0,  0,  0, 51,  0, 50,  0,  0,  0, 48,  0,  0,  0,  0, 52,  0,  0, 53,  0,  0,  0,  0,  0},  // V
			{55, 56, 56,  0, 56, 56, 56,  0, 56,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0,  0, 56,  0,  0},  // V1
			{46,  0,  0, 46,  0,  0, 47,  0,  0,  0, 46,  0, 46,  0,  0,  0, 46,  0,  0,  0,  0, 46,  0,  0, 46,  0,  0,  0,  0,  0}   // X
	};
	private ArrayList<Integer> parse;
	private AnalizadorSemantico aSem;
	private final HashMap<String, Integer> traductorNoTerminales= new HashMap<>();
	private final HashMap<String, Integer> traductorTerminales= new HashMap<>();

	public AnalizadorSintactico(String dir, AnalizadorSemantico aSemantico) {
		gestErr=aSemantico.getGestorErrores();
		aLexico=new AnalizadorLexico(dir, gestErr,aSemantico);
		pila=new Stack<>();
		aSem=aSemantico;
		//rellenarlo 
		rellenarTraductores();
		parse= new ArrayList<>();
		pila.push(new Variable("$", ""));
		pila.push(axioma);
	}

	public void analisisSi() {
		pila.clear();
		parse.clear();
		pila.push(new Variable("$", ""));
		pila.push(axioma);
		//el token nos lo tiene que dar el analizador léxico pero solo pedimos el siguiente cuando leemos uno i.e. token es null
		Variable token = new Variable(aLexico.analisisL());

		while(!pila.peek().simbolo().equals("$")) {
			String tope = pila.peek().simbolo();
			boolean esTerminal= traductorTerminales.containsKey(tope);
			boolean esNTerminal = traductorNoTerminales.containsKey(tope);
			if(!esTerminal && ! esNTerminal) {//accion semantica
				pila.pop();
				aSem.traductorAcionSem(Integer.parseInt(tope));
			}
			else {

				if (token==null) { //necesitamos token nuevo
					token = new Variable(aLexico.analisisL());
				}
				int columna = traductorTerminales.get(token.simbolo());

				if (esTerminal) { //el tope es terminal
					pila.pop();
					if (tope.equals(token.simbolo())) {
						aSem.pushAux(token);
						token=null; //hemos consumido token, necesitamos uno nuevo
					}
					else {
						gestErr.error9(token.simbolo(), tope);
					}
				}
				else {//el tope no es terminal
					int fila = traductorNoTerminales.get(tope);
					if(M[fila][columna].contains("err")) {
						System.out.println(fila+", "+columna);
						System.out.println(tope+", "+token.getCodToken());
						llamadaError(fila);
						return;
					}
					aSem.pushAux(pila.pop());
					parse.addLast(nRegla[fila][columna]);
					String consecuente=M[fila][columna];
					if(!consecuente.isEmpty()) {
						String[]elementos = consecuente.split(":");
						for(int i=elementos.length; i>0; --i) {
							pila.push(new Variable(elementos[i-1], ""));
						}
					}
				}
			}
		}
		if(!token.simbolo().equals("$")) {
			gestErr.errorN(token.simbolo());
		}
	}

	private void llamadaError(int fila) {
		switch (fila) {
		case 0: gestErr.errorA(); break;
		case 1: gestErr.errorB(); break;
		case 2: gestErr.errorC(); break;
		case 3: gestErr.errorD(); break;
		case 4: gestErr.errorExp(); break;
		case 5: gestErr.errorPC(); break;
		case 6: gestErr.errorF(); break;
		case 7: gestErr.errorG(); break;
		case 8: gestErr.errorH(); break;
		case 9: gestErr.errorK(); break;
		case 10: gestErr.errorL(); break;
		case 11: gestErr.errorP(); break;
		case 12: gestErr.errorQ(); break;
		case 13: gestErr.errorExp(); break;
		case 14: gestErr.errorPC(); break;
		case 15: gestErr.errorS(); break;
		case 16: gestErr.errorS1(); break;
		case 17: gestErr.errorT(); break;
		case 18: gestErr.errorExp(); break;
		case 19: gestErr.errorPC(); break;
		case 20: gestErr.errorExp(); break;
		case 21: gestErr.errorV1(); break;
		case 22: gestErr.errorX(); break;
		}
	}


	/*
	public static void main() {
		AnalizadorSintactico aS = new AnalizadorSintactico("ficherotexto.txt");
		if (aS.getParse() ==null) {
			System.out.println("La ejecución devolvió error, consulta el fichero de errores :)");
		}
		else {
		aS.escribirTexto("D");
		for(Integer ent: aS.getParse()) {
			aS.escribirTexto(""+ent);
		}
		}
	}
	 */
	protected ArrayList<Integer> getParse() {
		return parse;
	}


	/*
	private void escribirTexto(String string) {
		try (FileWriter escritor = new FileWriter("parse.txt", true)) {
			escritor.write(string + " ");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	 */
	protected Stack<Variable> getPila(){
		return pila;
	}

	protected void zonaDecl(boolean zonaD) {
		this.aLexico.setZona(zonaD);
	}

	private void rellenarTraductores() {
		//hacer todos los puts
		traductorNoTerminales.put("A", 0);
		traductorNoTerminales.put("B", 1);
		traductorNoTerminales.put("C", 2);
		traductorNoTerminales.put("D", 3);
		traductorNoTerminales.put("E", 4);
		traductorNoTerminales.put("E1", 5);
		traductorNoTerminales.put("F", 6);
		traductorNoTerminales.put("G", 7);
		traductorNoTerminales.put("H", 8);
		traductorNoTerminales.put("K", 9);
		traductorNoTerminales.put("L", 10);
		traductorNoTerminales.put("P", 11);
		traductorNoTerminales.put("Q", 12);
		traductorNoTerminales.put("R", 13);
		traductorNoTerminales.put("R1", 14);
		traductorNoTerminales.put("S", 15);
		traductorNoTerminales.put("S1", 16);
		traductorNoTerminales.put("T", 17);
		traductorNoTerminales.put("U", 18);
		traductorNoTerminales.put("U1", 19);
		traductorNoTerminales.put("V", 20);
		traductorNoTerminales.put("V1", 21);
		traductorNoTerminales.put("X", 22);

		traductorTerminales.put("(", 0);
		traductorTerminales.put(")", 1);
		traductorTerminales.put("+", 2);
		traductorTerminales.put("++", 3);
		traductorTerminales.put(",", 4);
		traductorTerminales.put("-", 5);
		traductorTerminales.put(";", 6);
		traductorTerminales.put("=", 7);
		traductorTerminales.put("==", 8);
		traductorTerminales.put("boolean", 9);
		traductorTerminales.put("cad", 10);
		traductorTerminales.put("echo", 11);
		traductorTerminales.put("ent", 12);
		traductorTerminales.put("float", 13);
		traductorTerminales.put("for", 14);
		traductorTerminales.put("function", 15);
		traductorTerminales.put("id", 16);
		traductorTerminales.put("if", 17);
		traductorTerminales.put("int", 18);
		traductorTerminales.put("let", 19);
		traductorTerminales.put("prompt", 20);
		traductorTerminales.put("real", 21);
		traductorTerminales.put("return", 22);
		traductorTerminales.put("string", 23);
		traductorTerminales.put("veracidad", 24);
		traductorTerminales.put("void", 25);
		traductorTerminales.put("{", 26);
		traductorTerminales.put("||", 27);
		traductorTerminales.put("}", 28);
		traductorTerminales.put("$", 29);
	}


}
