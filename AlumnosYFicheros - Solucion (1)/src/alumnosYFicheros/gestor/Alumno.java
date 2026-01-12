package alumnosYFicheros.gestor;

import java.util.Objects;

public class Alumno {

	private String nombre = null;
	private String apellido1 = null;
	private String apellido2 = null;
	private String fechaDeNacimiento = null;
	private String curso = null;
	private String clase = null;

	public Alumno() {

	}

	public Alumno(String nombre, String apellido1, String apellido2, String fechaDeNacimiento, String curso,
			String clase) {
		super();
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.fechaDeNacimiento = fechaDeNacimiento;
		this.curso = curso;
		this.clase = clase;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido1() {
		return apellido1;
	}

	public void setApellido1(String apellido1) {
		this.apellido1 = apellido1;
	}

	public String getApellido2() {
		return apellido2;
	}

	public void setApellido2(String apellido2) {
		this.apellido2 = apellido2;
	}

	public String getFechaDeNacimiento() {
		return fechaDeNacimiento;
	}

	public void setFechaDeNacimiento(String fechaDeNacimiento) {
		this.fechaDeNacimiento = fechaDeNacimiento;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}

	public String getClase() {
		return clase;
	}

	public void setClase(String clase) {
		this.clase = clase;
	}

	@Override
	public int hashCode() {
		return Objects.hash(apellido1, apellido2, clase, curso, fechaDeNacimiento, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Alumno other = (Alumno) obj;
		return Objects.equals(apellido1, other.apellido1) && Objects.equals(apellido2, other.apellido2)
				&& Objects.equals(clase, other.clase) && Objects.equals(curso, other.curso)
				&& Objects.equals(fechaDeNacimiento, other.fechaDeNacimiento) && Objects.equals(nombre, other.nombre);
	}

	@Override
	public String toString() {
		return "Alumno [nombre=" + nombre + ", apellido1=" + apellido1 + ", apellido2=" + apellido2
				+ ", fechaDeNacimiento=" + fechaDeNacimiento + ", curso=" + curso + ", clase=" + clase + "]";
	}

}
