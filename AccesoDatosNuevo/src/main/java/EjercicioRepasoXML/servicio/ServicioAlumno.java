package EjercicioRepasoXML.servicio;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import EjercicioRepasoXML.Exception.RepositorioException;
import EjercicioRepasoXML.Modelo.Alumno;
import EjercicioRepasoXML.Modelo.Calificacion;
import EjercicioRepasoXML.Modelo.ComparatorNotaMedia;
import EjercicioRepasoXML.Utiles.UtilesDomXML;
import EjercicioRepasoXML.repositorio.IRepoAlumno;
import EjercicioRepasoXML.repositorio.RepoAlumno;

public class ServicioAlumno implements IServicioAlumno {
	
	List<Alumno>listaAlumno;
	
	IRepoAlumno repoAlumno;
	
	private static final Logger logger = LogManager.getLogger(ServicioAlumno.class);
	
	
	public ServicioAlumno(String nombreFichero) {
		super();
		this.listaAlumno = new ArrayList<Alumno>();
		this.repoAlumno = new RepoAlumno(nombreFichero);
	}

	@Override
	public List<Alumno> findAll() {
		// TODO Auto-generated method stub
		try {
			this.listaAlumno=repoAlumno.findAll();
		} catch (RepositorioException e) {
			// TODO Auto-generated catch block
			logger.error(e.getMessage());
			;
		}
		
		return listaAlumno;
	}

	@Override
	public Alumno findById(String nombre) {
		// TODO Auto-generated method stub
		Alumno alumno=null;
		
		try {
			alumno=repoAlumno.findById(nombre);
		} catch (RepositorioException e) {
			logger.error(e.getMessage());
		}
		return alumno;
	}

	@Override
	public boolean deleteAlumno(String nombre) {
		boolean encontrado=false;
		try {
			repoAlumno.deleteAlumno(nombre);
			encontrado=true;
		} catch (RepositorioException e) {
			logger.error(e.getMessage());
		}
		return encontrado;
	}

	@Override
	public boolean altaAlumno(Alumno alumno) {
		boolean encontrado=false;
		try {
			repoAlumno.altaAlumno(alumno);
			encontrado=true;
		} catch (RepositorioException e) {
			// TODO Auto-generated catch block
			logger.error(e.getMessage());
		}
		return encontrado;
	}

	@Override
	public void save(List<Alumno> listaAlumno) {
		try {
			repoAlumno.save(listaAlumno);
		} catch (RepositorioException e) {
			// TODO Auto-generated catch block
			logger.error(e.getMessage());
		}

	}

	@Override
	public void updateAlumno(Alumno alumno) {
		
		try {
			repoAlumno.updateAlumno(alumno);
		} catch (RepositorioException e) {
			// TODO Auto-generated catch block
			logger.error(e.getMessage());
		}

	}

	@Override
	public Set<Alumno> ordenaListaAlumno() {
		
		Set<Alumno>listaAlumnosOrdenados=new TreeSet<Alumno>(new ComparatorNotaMedia());
		
		for (Alumno alumno : this.listaAlumno) {
			
			listaAlumnosOrdenados.add(alumno);
			
		}
		
		return listaAlumnosOrdenados;
	}

	public List<Alumno> obtenerPorCalificacion(Calificacion calificacion){
		
		List<Alumno> listaAlumnoPorCalificacion=new ArrayList<Alumno>();
		
		for (Alumno alumno : this.listaAlumno) {
			
			if(alumno.calcularCalificacion(alumno.calcularNotaMedia()).equals(calificacion)) {
				
				listaAlumnoPorCalificacion.add(alumno);
				
			}
			
		}
		
		return listaAlumnoPorCalificacion;
		
	}
	
}
