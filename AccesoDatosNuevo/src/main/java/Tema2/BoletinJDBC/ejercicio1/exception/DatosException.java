package Tema2.BoletinJDBC.ejercicio1.exception;

import java.sql.SQLException;

public class DatosException extends Exception{

	public DatosException(String message, SQLException e) {
		super(message);
		// TODO Auto-generated constructor stub
	}
	
	

}
