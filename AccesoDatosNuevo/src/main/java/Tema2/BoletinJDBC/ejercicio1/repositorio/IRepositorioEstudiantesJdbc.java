package Tema2.BoletinJDBC.ejercicio1.repositorio;

import java.util.List;

import Tema2.BoletinJDBC.ejercicio1.exception.DatosException;
import Tema2.BoletinJDBC.ejercicio1.modelo.Estudiante;

public interface IRepositorioEstudiantesJdbc {
	
	public List<Estudiante> findAll() throws DatosException;
	void save(Estudiante e) throws DatosException;


}
