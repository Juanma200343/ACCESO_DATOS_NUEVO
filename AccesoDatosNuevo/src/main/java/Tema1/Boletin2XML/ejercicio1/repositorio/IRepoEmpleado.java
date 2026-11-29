package Tema1.Boletin2XML.ejercicio1.repositorio;

import java.util.Set;


import Tema1.Boletin2XML.ejercicio1.modelo.Empleado;
<<<<<<< HEAD
import Tema1.Boletin2XML.ejercicio1.exception.EmpleadoException;
=======
import Tema1.Boletin2XML.ejercicio1.exception.*;
>>>>>>> 9da9ed30bfb865ea4e06f33681ec5de9572c3561

public interface IRepoEmpleado {//

	public Set<Empleado> findAll() throws EmpleadoException;
	public void save(String nombreFichero, Set<Empleado> empleados) throws EmpleadoException;
}
