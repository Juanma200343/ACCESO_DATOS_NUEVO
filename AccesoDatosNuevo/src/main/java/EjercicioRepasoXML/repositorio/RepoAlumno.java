package EjercicioRepasoXML.repositorio;

import java.util.ArrayList;
import java.util.List;

import org.w3c.dom.Document;

import EjercicioRepasoXML.Exception.RepositorioException;
import EjercicioRepasoXML.Modelo.Alumno;
import EjercicioRepasoXML.Utiles.UtilesDomXML;

public class RepoAlumno implements IRepoAlumno {

	private List<Alumno> listaAlumnos;
	private UtilesDomXML util;
	private String nombreFichero;

	public RepoAlumno(String nombreFichero) {
		super();
		this.listaAlumnos = new ArrayList<Alumno>();
		this.util = new UtilesDomXML();
		this.nombreFichero = nombreFichero;
	}

	@Override
	public List<Alumno> findAll() throws RepositorioException {
		// TODO Auto-generated method stub

		cargarSiHaceFalta();

		return listaAlumnos;
	}

	private void cargarSiHaceFalta() throws RepositorioException {
		if (this.listaAlumnos.isEmpty()) {

			Document documento = util.getDocumentFromXML(nombreFichero);
			listaAlumnos = util.leerAlumnoDesdeXml(documento.getDocumentElement());

		}
	}

	@Override
	public void save(List<Alumno> listaAlumno) throws RepositorioException {
		// TODO Auto-generated method stub
		cargarSiHaceFalta();

		util.escribeAlumnoEnXML(nombreFichero, listaAlumno);

	}

	@Override
	public Alumno findById(String nombre) throws RepositorioException {
		// TODO Auto-generated method stub

		cargarSiHaceFalta();
		Alumno alumno = null;
		int num = 0;
		while (alumno == null && num < this.listaAlumnos.size()) {
			
			if (nombre.equals(this.listaAlumnos.get(num).getNombreApellidos())) {
				
				alumno = this.listaAlumnos.get(num);

			}
			num++;

		}

		return alumno;
	}

	@Override
	public void deleteAlumno(String nombre) throws RepositorioException {

		cargarSiHaceFalta();

		List<Alumno> listaCopia = new ArrayList<Alumno>(this.listaAlumnos);

		Alumno alumno = this.findById(nombre);

		if (alumno == null) {
			throw new RepositorioException("No puedes eliminar un alumno que no existe ");

		} else {

			listaCopia.remove(alumno);
			this.save(listaCopia);
			this.listaAlumnos = listaCopia;

		}

	}

	@Override
	public void altaAlumno(Alumno alumno) throws RepositorioException {
		// TODO Auto-generated method stub
		if (listaAlumnos.contains(alumno)) {
			throw new RepositorioException("No puede haber 2 alumnos iguales ");
		} else {

			// Esto lo hacemos para realizar una copia y en el caso de falle no alterar la
			// lista original y tener los mismos datos que el fichero

			cargarSiHaceFalta();
			List<Alumno> listaCopia = new ArrayList<Alumno>(this.listaAlumnos);
			this.save(listaCopia);

			this.listaAlumnos = listaCopia;

		}

	}

	@Override
	public void updateAlumno(Alumno alumno) throws RepositorioException {
		
		if(listaAlumnos.contains(alumno)) {
			
			Alumno alumnoOG = this.findById(alumno.getNombreApellidos());
			
			alumnoOG.setEdad(alumno.getEdad());
			alumnoOG.setAsignaturas(alumno.getAsignaturas());
			alumnoOG.setCiclo(alumno.getCiclo());
			alumnoOG.setIdentificador(alumno.getIdentificador());
			
			this.save(listaAlumnos);
		
		
		}
		else {
			throw new RepositorioException("No puedes actualizar un alumno que no existe. ");
		}
		
		// TODO Auto-generated method stub
		
	}

}
