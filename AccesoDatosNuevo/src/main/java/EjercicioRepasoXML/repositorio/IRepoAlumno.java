package EjercicioRepasoXML.repositorio;

import java.util.List;

import EjercicioRepasoXML.Exception.RepositorioException;
import EjercicioRepasoXML.Modelo.Alumno;

public interface IRepoAlumno {

	public List<Alumno> findAll() throws RepositorioException;
	
	public Alumno findById(String nombre)throws RepositorioException;
	
	public void deleteAlumno(String nombre)throws RepositorioException;
	
	public void altaAlumno(Alumno alumno)throws RepositorioException;

	public void save(List<Alumno>listaAlumno) throws RepositorioException;
	
	public void updateAlumno(Alumno alumno)throws RepositorioException;
	
}
