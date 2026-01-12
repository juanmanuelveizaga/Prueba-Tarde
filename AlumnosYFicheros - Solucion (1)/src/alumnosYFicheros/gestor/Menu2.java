package alumnosYFicheros.gestor;

import java.util.ArrayList;
import java.util.Scanner;

public class Menu2 {

	private Scanner sc = null;
	private Gestor gestor = null;

	private static final int MAX_OPTIONS = 6;

	public Menu2() {
		sc = new Scanner(System.in);
		gestor = new Gestor();
	}

	private int escribirMenu() {
		int ret = 0;
		do {
			try {
				pintarMenu();
				System.out.print("Escoge una opcion: ");
				ret = sc.nextInt();
				sc.nextLine();
			} catch (Exception e) {
				System.out.println("Error!!! Opcion incorrecta");
				sc.nextLine();
				ret = -1;
			}
		} while ((ret < 0) || (ret > MAX_OPTIONS));
		return ret;
	}

	private void pintarMenu() {
		System.out.println(" ");
		System.out.println("- Menu Inicial -");
		System.out.println("----------------");
		System.out.println("2. Visualizar todos los montes");
		System.out.println("3. Buscar un Monte en el fichero");
		System.out.println("4. Modificar un Alumno por nombre");

		System.out.println("0. Salir");
		System.out.println(" ");
	}

	public void mostrarMenu() {
		int opcionMenu = 0;

		do {
			opcionMenu = escribirMenu();

			switch (opcionMenu) {
			case 0:
				System.out.println("Adios !!!");
				break;
			case 2:
				verTodosMontes();
				break;
			case 3:
				buscarMontePorNombre();
				break;
			case 4:
				montesConAltura();
				break;
			default:
				System.out.println("Esta opcion no deberia salir");
			}

		} while (opcionMenu != 0);
		sc.close();
	}

	// ------ 2 - Ver todos

	private void verTodosMontes() {
		System.out.println("");
		String texto = gestor.leerFichero();
		if (null != texto) {
			System.out.println("-- Todos los alumnos --");
			System.out.println(texto);
		} else {
			System.out.println("-- Todos los alumnos --");
			System.out.println("El fichero está vacío...");
		}
	}

	// ------ 3 - Ver monte por nombre

	private void buscarMontePorNombre() {
		menuBuscarMonte();  
	}

	// ------ Modificar Alumno por nombre

	private void menuBuscarMonte() {
		System.out.println("--Buscar Monte--");
		System.out.println("----------------");
		System.out.println("1) ");
		
	}

	private void montesConAltura() {
	}
}
