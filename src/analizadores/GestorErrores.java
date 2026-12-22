
package analizadores;

import java.io.FileWriter;
import java.io.IOException;

public class GestorErrores {
	private int nLinea;
	private static String fichero= "errores.txt";

	public GestorErrores() {
		nLinea=1;
	}
	public void siguienteLinea() {
		++nLinea;
	}
	public int getLinea() {
		return nLinea;
	}
	public void error1(char c) {
		escribirTexto( "Error en la linea: "+nLinea+" Error léxico: Se leyó el caracter: "+c+" que no es aceptado en este lenguaje en este contexto.");
	}
	public void error2() {
		escribirTexto( "Error en la linea "+nLinea+": Error léxico: El formato de comentario no es válido.");
	}
	public void error3(int num, char c) {
		escribirTexto(  "Error en la linea "+nLinea+": Error léxico: token "+num+"."+c+" no es válido se esperaba otro dígito.");
	}
	public void error4(String cadena) {
		escribirTexto( "Error en la linea "+nLinea+": Error léxico: El formato de cadena "+cadena+" no es válido, debe de cerrarse.");
	}
	public void error5() {
		error1('/');
	}
	public void error6(String cadena) {
		escribirTexto( "Error en la linea "+nLinea+": Error léxico: El formato de cadena "+cadena+" no es válido, ocupa más de 64 caracteres.");
	}
	public void error7(int entero) {
		escribirTexto( "Error en la linea "+nLinea+": Error léxico: El valor del int "+entero+" se sale de rango (mayor que 32767 o menor que -32767).");
	}
	public void error8(int entero, long real) {
		escribirTexto( "Error en la linea "+nLinea+": Error léxico: El valor del float "+entero+"."+real+" se sale del rango máximo (mayor que 117549436.0 o menor que -117549436.0).");
	}

	public void error9(String leido, String esperado) {
		escribirTexto("Error en la linea "+nLinea+": Error sintáctico: Se leyó el token "+ leido+ " pero se esperaba el token " +esperado+".");
	}

	public void error10(String lexema) {
		escribirTexto("Error en la linea "+nLinea+": Error semántico: Se está intentando inicializar la variable "+lexema+" pero esta ya ha sido declarada previamente.");

	}

	public void errorP() {
		escribirTexto("Error en la linea "+nLinea+": Error sintáctico: Se esperaba una sentencia (función, condición, bucle, inicialización o declaración de variable) o una declaración de función.");

	}

	public void errorB() {
		escribirTexto("Error en la linea "+nLinea+": Error sintáctico: Se esperaba una sentencia (función, condición, bucle, inicialización o declaración de variable).");

	}
	public void errorF() {
		escribirTexto("Error en la linea "+nLinea+": Error sintáctico: Se esperaba declaración de función: function.");

	}
	public void errorG() {
		escribirTexto("Error en la linea "+nLinea+": Error sintáctico: Se esperaba la actualización del bucle.");

	}
	public void errorT() {
		escribirTexto("Error en la linea "+nLinea+": Error sintáctico: Se esperaba un tipo de variable: int, string, boolean, o float.");

	}
	public void errorD() {
		escribirTexto("Error en la linea "+nLinea+": Error sintáctico: Se esperaba inicializar la variable o fin de sentencia.");

	}
	public void errorH() {
		escribirTexto("Error en la linea "+nLinea+": Error sintáctico: Se esperaba el tipo de retorno de la función: int, string, boolean, float o void.");

	}
	public void errorA() {
		escribirTexto("Error en la linea "+nLinea+": Error sintáctico: Se esperaban los parámetros de la función o void en caso de no tenerlos.");

	}
	public void errorK() {
		escribirTexto("Error en la linea "+nLinea+" Error sintáctico: Se esperaba ',' seguido de otro parámetro, o ')' para cerrar la lista de parámetros.");
	}

	public void errorC() {
		escribirTexto("Error en la linea "+nLinea+" Error sintáctico: Se esperaba una sentencia (función, condición, bucle, inicialización o declaración de variable) o '}' para cerrar el bloque.");
	}

	public void errorS() {
		escribirTexto("Error en la linea "+nLinea+" Error sintáctico: Se esperaba una asignación, una llamada a función, echo, prompt o return.");
	}

	public void errorS1() {
		escribirTexto("Error en la linea "+nLinea+" Error sintáctico: Se esperaba '='  o '('  después del identificador.");
	}

	public void errorExp() {
		escribirTexto("Error en la linea "+nLinea+" Error sintáctico: Se esperaba una expresión (identificador, constante, operando,...).");
	}

	public void errorPC() {
		escribirTexto("Error en la linea "+nLinea+" Error sintáctico: Se esperaba fin de expresión.");
	}

	public void errorV1() {
		escribirTexto("Error en la linea " +nLinea+ " Error sintáctico: Se esperaba un '(' para llamar a la función, o el final del operando.");
	}

	public void errorL() {
		escribirTexto("Error en la linea " +nLinea+ " Error sintáctico: Se esperaban los argumentos de la función o ')' si no hay ninguno.");
	}

	public void errorQ() {
		escribirTexto("Error en la linea " +nLinea+ " Error sintáctico: Se esperaba una ',' después de un argumento, o ')' para cerrar la llamada.");
	}

	public void errorX() {
		escribirTexto("Error en la linea " +nLinea+ " Error sintáctico: Se esperaba la expresión a devolver o ';' si no devuelve nada.");
	}

	public void errorN(String token) {
		escribirTexto("Error en la linea "+nLinea+" : Error sintáctico: Se leyeron tokens sobrantes a partir del token "+token+".");
	}

	private void escribirTexto(String string) {
		try (FileWriter escritor = new FileWriter(fichero, true)) {
			escritor.write(string + "\n");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	public void error21() {
		escribirTexto("Error en la linea "+nLinea+" : Error semántico: La expresión dentro de la condición no es lógica.");

	}
	public void error22() {
		escribirTexto("Error en la linea "+nLinea+" : Error semántico: La actualización del contador no es válida, debe ser un preautoincremento, asignación sencilla o nada.");

	}
	public void errorAsig(String tipo1, String tipo2) {
		escribirTexto("Error en la linea "+nLinea+" : Error semántico: Se está intentando asignar un "+tipo2+" a un "+tipo2+" lo cuál no es válido.");
	}
	public void errorOp(String tipo1, String tipo2) {
		escribirTexto("Error en la linea "+nLinea+" : Error semántico: Se están intentando operar un "+tipo1+" y un "+tipo2+" lo cuál no es válido.");
	}
	public void errorCmp(String tipo1, String tipo2) {
		escribirTexto("Error en la linea "+nLinea+" : Error semántico: Se está intentando comparar un "+tipo1+" con un "+tipo2+" lo cuál no es válido.");
	}
	public void errorPreIncremento() {
		escribirTexto("Error en la linea "+nLinea+" : Error semántico: Se está intentando hacer un preincremento de una variable no entera lo cual no es válido.");
	}

	public void errorParametros() {
		escribirTexto("Error en la linea "+nLinea+" : Error semántico: Se está intentando invocar una función sin dar los parámetros correctos.");
	}

	public void errorFuncion() {
		escribirTexto("Error en la linea "+nLinea+" : Error semántico: Se está intentando invocar a una función que no existe.");
	}

    public void error80() {
        escribirTexto("Error en la linea "+nLinea+" : Error semántico: Se esperaba una variable de tipo string, int o float.");
    }

    public void errorCuerpoFuncion() {
        escribirTexto("Error en la linea "+nLinea+" : Error semántico: El cuerpo de la función contiene errores.");
    }
	public void error83_1(String ret, String tipo) {
		escribirTexto("Error en la linea "+nLinea+" : Error semántico: Se está intentando devolver un "+tipo+" pero se esperaba un "+ret+".");
		
	}
	public void error83_2() {
		escribirTexto("Error en la linea "+nLinea+" : Error semántico: Se está intentando hacer un return fuera de una función.");
		
	}
	
	


}

