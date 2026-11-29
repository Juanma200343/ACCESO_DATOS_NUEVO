package EjercicioRepasoXML.Modelo;

import java.util.List;
import java.util.Objects;

import EjercicioRepasoXML.Exception.RepositorioException;

public class Alumno {
	
	private String identificador;
	private String nombreApellidos;
	private int edad;
	private Ciclo ciclo;
	private List<Asignatura> asignaturas;
	
	
	public Alumno(String nombreApellidos, int edad, List<Asignatura> asignaturas) throws RepositorioException {
		super();
		this.setNombreApellidos(nombreApellidos);
		this.edad = edad;
		this.setAsignaturas(asignaturas);
	}


	public Alumno(String identificador, String nombreApellidos, int edad, Ciclo ciclo, List<Asignatura> asignaturas) throws RepositorioException {
		super();
		this.identificador = identificador;
		this.setNombreApellidos(nombreApellidos);
		this.edad = edad;
		this.ciclo = ciclo;
		this.setAsignaturas(asignaturas);
	}


	public String getIdentificador() {
		return identificador;
	}


	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}


	public String getNombreApellidos() {
		return nombreApellidos;
	}


	public void setNombreApellidos(String nombreApellidos) throws RepositorioException {
		
		if(nombreApellidos != null && !nombreApellidos.isEmpty()) {
			
			this.nombreApellidos = nombreApellidos;
		}
		
		else {
			throw new RepositorioException("El nombre y el apellido no puede ser nulo ni vacio");
			
		}
	}


	public int getEdad() {
		return edad;
	}


	public void setEdad(int edad) throws RepositorioException {
		
		if(edad >= 16 && edad <= 65) {
			
			this.edad = edad;
			
		}
		
		else {
			throw new RepositorioException("La edad tiene que ser entre 16 y 65");

		}
	}


	public Ciclo getCiclo() {
		return ciclo;
	}


	public void setCiclo(Ciclo ciclo) {
		this.ciclo = ciclo;
	}


	public List<Asignatura> getAsignaturas() {
		return asignaturas;
	}


	public void setAsignaturas(List<Asignatura> asignaturas) throws RepositorioException {
		
		if (asignaturas.size() >= 1) {
			
			this.asignaturas = asignaturas;
		}
		
		else {
			throw new RepositorioException("La lista tiene que tener al menors una asignatura");
			
		}
	}


	@Override
	public String toString() {
		return "Alumno [identificador=" + identificador + ", nombreApellidos=" + nombreApellidos + ", edad=" + edad
				+ ", ciclo=" + ciclo + ", asignaturas=" + asignaturas + "]";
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
		Alumno other = (Alumno) obj;
		return Objects.equals(identificador, other.identificador);
	}
	
	
	public double calcularNotaMedia() {
		
		double total = 0;
		
		for (Asignatura asignatura : asignaturas) {
			
			total += asignatura.getNota();
		}
		
		return total / asignaturas.size();
	}
	
	
	public Calificacion calcularCalificacion(double notaMedia) {
		
		Calificacion devolver;
		
		int notaCorregida = (int) (notaMedia);
		
		switch (notaCorregida) {
		
		case 5:
		case 6:
			devolver = Calificacion.APROBADO;
			break;
			
		case 7:
		case 8:
			devolver = Calificacion.NOTABLE;
			break;
			
		case 9:
		case 10:
			devolver = Calificacion.SOBRESALIENTE;
			break;
			
		default:
			devolver = Calificacion.SUSPENSO;
			break;
		}
		
		return devolver;
	}
	
	

}
