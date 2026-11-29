package EjercicioRepasoXML.Modelo;

import java.util.Objects;

import EjercicioRepasoXML.Exception.RepositorioException;

public class Asignatura {
	
	private String identificador;  
	private String nombre;  
	private int horas;
	private double nota;


	public Asignatura(String identificador, String nombre, int horas, double nota) throws RepositorioException {
		super();
		this.identificador = identificador;
		this.setNombre(nombre);
		this.setNota(nota);
		this.setHoras(horas);
	}


	public Asignatura(String nombre, int horas, double nota) throws RepositorioException {
		super();
		this.setNombre(nombre);
		this.setNota(nota);
		this.setHoras(horas);
	}


	public String getIdentificador() {
		return identificador;
	}


	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) throws RepositorioException {
		
		if(nombre != null && !nombre.isEmpty()) {
			this.nombre = nombre;
		}
		
		else {
			
			throw new RepositorioException("El nombre no puede ser ni nulo ni estar vacio");
			
		}
	}


	public int getHoras() {
		return horas;
	}


	public void setHoras(int horas) throws RepositorioException {
		
		if(horas > 0) {
			
			this.horas = horas;
		}
		
		else {
			
			throw new RepositorioException("Las horas tienen que ser mayores que 0");
		}
	}


	public double getNota() {
		return nota;
	}


	public void setNota(double nota) throws RepositorioException {
		
		if(nota >= 0 && nota <= 10) {
			
			this.nota = nota;
		}
		
		else {
			
			throw new RepositorioException("La nota tiene que ser entre 0 y 10");
		}
	}


	@Override
	public String toString() {
		return "Asignatura [identificador=" + identificador + ", nombre=" + nombre + ", horas=" + horas + ", nota="
				+ nota + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(identificador);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Asignatura other = (Asignatura) obj;
		return Objects.equals(identificador, other.identificador);
	}
	
	
	

}
