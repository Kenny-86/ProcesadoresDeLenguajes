
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import analizadores.AnalizadorSintactico;
public class Main {

	public static void main() {
		limpiarFicheros();
		AnalizadorSintactico.main();
		}

	private static void limpiarFicheros() {
		try (PrintWriter pw = new PrintWriter("parse.txt")) {
		    pw.close();
		} catch (FileNotFoundException e) {
		    e.printStackTrace();
		}
		try (FileWriter escritor = new FileWriter("tokens.txt")) {
			escritor.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		try (FileWriter escritor = new FileWriter("TablaSimbolos.txt")) {
			escritor.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		try (FileWriter escritor = new FileWriter("errores.txt")) {
			escritor.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}

	}

