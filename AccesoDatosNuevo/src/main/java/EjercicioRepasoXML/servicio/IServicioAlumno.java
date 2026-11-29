package EjercicioRepasoXML.servicio;

import java.util.List;
import java.util.Set;

import EjercicioRepasoXML.Modelo.Alumno;
import EjercicioRepasoXML.Modelo.Calificacion;

public interface IServicioAlumno {

public List<Alumno> findAll();
	
	public Alumno findById(String nombre);
	
	public boolean deleteAlumno(String nombre);
	
	public boolean altaAlumno(Alumno alumno);

	public void save(List<Alumno>listaAlumno);
	
	public void updateAlumno(Alumno alumno);
	
	public Set<Alumno>ordenaListaAlumno();
	
	public List<Alumno> obtenerPorCalificacion(Calificacion calificacion);
}
