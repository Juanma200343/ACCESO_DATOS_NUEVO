package EjercicioRepasoXML.Controlador;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import EjercicioRepasoXML.Modelo.Alumno;
import EjercicioRepasoXML.Modelo.Calificacion;
import EjercicioRepasoXML.servicio.IServicioAlumno;
import EjercicioRepasoXML.servicio.ServicioAlumno;

public class GestionaInstituto {

	private static final Logger logger = LogManager.getLogger(GestionaInstituto.class);
	
	public static void main(String[] args) {
		
		
		
		IServicioAlumno servicio = new ServicioAlumno("alumnos_60.xml"); 

		List<Alumno>listaAlumno = servicio.findAll();
		
		logger.debug(listaAlumno);
		logger.debug(servicio.findById("Elena Ruiz Navarro"));
		
		//logger.debug(servicio.ordenaListaAlumno());
		logger.debug(servicio.obtenerPorCalificacion(Calificacion.SOBRESALIENTE).size());
		
		Set<Alumno>listaOrdenada = servicio.ordenaListaAlumno();
		
		for (Alumno alumno : listaOrdenada) {
			
			logger.debug(alumno.calcularNotaMedia());
			
		}
		List<Alumno>listaAlumnoEscrita=new ArrayList<Alumno>();
		
		listaAlumnoEscrita.addAll(listaOrdenada);
		
		servicio.save(listaAlumnoEscrita);
		
		
		
	}

}
