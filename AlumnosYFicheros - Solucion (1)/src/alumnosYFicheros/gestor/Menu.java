package alumnosYFicheros.gestor;

import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

	private Scanner sc = null;
	private Gestor gestor = null;

	private static final int MAX_OPTIONS = 6;

	public Menu() {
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
				buscarMonte();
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

	private void buscarMonte() {
		
		System.out.println("");
		ArrayList<String> filas = gestor.leerFicheroPorFilas();
		System.out.println("-- Alumno por nombre --");
		if (null != filas) {
			String nombre = pideString("Nombre: ");
			Alumno alumno = buscarAlumno(filas, nombre);
			if (null != alumno) {
				System.out.println("El alumno encontrado!");
				System.out.println(alumno.toString());
			} else {
				System.out.println("El alumno no existe...");
			}

		} else {
			System.out.println("El fichero está vacío o no existe...");
		}
	}

	private Alumno buscarAlumno(ArrayList<String> filas, String nombre) {
		Alumno ret = null;
		for (int i = 0; i < filas.size(); i++) {
			Alumno alumno = textoToAlumno(filas.get(i));
			if (alumno.getNombre().equalsIgnoreCase(nombre)) {
				ret = alumno;
				break;
			}
		}
		return ret;
	}

	// ------ Modificar Alumno por nombre

	private void montesConAltura() {
		System.out.println("");
		ArrayList<String> filas = gestor.leerFicheroPorFilas();
		System.out.println("-- Alumno por nombre --");
		if (null != filas) {
			String nombre = pideString("Nombre: ");
			Alumno alumno = buscarAlumno(filas, nombre);
			if (null != alumno) {
				System.out.println("El alumno encontrado!");
				Alumno nuevoAlumno = pedirAlumnoNuevo(alumno.getNombre());
				eliminarAlumno(filas, nombre);
				filas.add(nuevoAlumno.toString());

				for (int i = 0; i < filas.size(); i++) {
					if (i == 0)
						gestor.sobreescribirFichero(filas.get(i));
					else
						gestor.actualizarFichero(filas.get(i));
				}

			} else {
				System.out.println("El alumno no existe...");
			}

		} else {
			System.out.println("El fichero está vacío o no existe...");
		}
	}

	private Alumno pedirAlumnoNuevo(String nombre) {
		Alumno ret = new Alumno();
		System.out.println("-- Cambiar Alumno --");
		ret.setNombre(nombre);
		System.out.println("Nombre: " + nombre);
		ret.setApellido1(pideString("Apellido 1: "));
		ret.setApellido2(pideString("Apellido 2: "));
		ret.setFechaDeNacimiento(pideString("Fecha nacimiento: "));
		ret.setClase(pideString("Clase: "));
		ret.setCurso(pideString("Curso: "));
		return ret;
	}

	// ------ Borrar Alumno por nombre

	private void borrarAlumnoPorNombre() {
		System.out.println("");
		ArrayList<String> filas = gestor.leerFicheroPorFilas();
		System.out.println("-- Borrar Alumno por nombre --");
		if (null != filas) {
			String nombre = pideString("Nombre: ");
			int borrado = eliminarAlumno(filas, nombre);

			for (int i = 0; i < filas.size(); i++) {
				if (i == 0)
					gestor.sobreescribirFichero(filas.get(i));
				else
					gestor.actualizarFichero(filas.get(i));
			}

			if (borrado < 0) {
				System.out.println("El alumno no existe!");
			} else {
				System.out.println("Alumno eliminado");
			}

		} else {
			System.out.println("El fichero está vacío o no existe...");
		}
	}

	private int eliminarAlumno(ArrayList<String> filas, String nombre) {
		int pos = -1;
		for (int i = 0; i < filas.size(); i++) {
			Alumno alumno = textoToAlumno(filas.get(i));
			if (alumno.getNombre().equalsIgnoreCase(nombre)) {
				pos = i;
				break;
			}
		}

		if (pos >= 0) {
			filas.remove(pos);
		}

		return pos;
	}

	// ------ Contar Alumnos

	private void contarAlumnos() {
		System.out.println("");
		ArrayList<String> filas = gestor.leerFicheroPorFilas();
		System.out.println("-- Contar alumnos --");
		if (null != filas) {
			System.out.println("Numero de alumnos: " + filas.size());
		} else {
			System.out.println("El fichero está vacío o no existe...");
		}
	}

	// ------ Extras

	private Alumno textoToAlumno(String alumnotexto) {

		Alumno ret = new Alumno();

		// Quitamos "Alumno [" y "]"
		String contenido = alumnotexto.substring(alumnotexto.indexOf("[") + 1, alumnotexto.lastIndexOf("]"));

		// Separamos por comas
		String[] campos = contenido.split(", ");

		// Cada campo es asi -> nombre = Ana
		for (int i = 0; i < campos.length; i++) {
			String[] claveValor = campos[i].split("=");
			String clave = claveValor[0];
			String valor = claveValor[1];

			switch (clave) {
			case "nombre":
				ret.setNombre(valor);
				break;
			case "apellido1":
				ret.setApellido1(valor);
				break;
			case "apellido2":
				ret.setApellido2(valor);
				break;
			case "fechaDeNacimiento":
				ret.setFechaDeNacimiento(valor);
				break;
			case "curso":
				ret.setCurso(valor);
				break;
			case "clase":
				ret.setClase(valor);
				break;
			}
		}
		return ret;
	}

	private String pideString(String text) {
		String ret = null;
		System.out.print(text);
		ret = sc.nextLine().trim();
		return ret;
	}
}
