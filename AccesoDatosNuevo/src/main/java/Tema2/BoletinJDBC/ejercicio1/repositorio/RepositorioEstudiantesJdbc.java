package Tema2.BoletinJDBC.ejercicio1.repositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Tema2.BoletinJDBC.ejercicio1.config.ConexionBD;
import Tema2.BoletinJDBC.ejercicio1.exception.DatosException;
import Tema2.BoletinJDBC.ejercicio1.modelo.Estudiante;

public class RepositorioEstudiantesJdbc implements IRepositorioEstudiantesJdbc{

	@Override
	public List<Estudiante> findAll() throws DatosException {
		  String sql = "SELECT * FROM estudiantes";
		    List<Estudiante> lista = new ArrayList<Estudiante>();
		    Connection con = null;
		    PreparedStatement ps = null;
		    ResultSet rs = null;
		    try {
		      con = ConexionBD.getConnection();
		      ps = con.prepareStatement(sql);
		      rs = ps.executeQuery();
		      while (rs.next()) {
		        lista.add(new Estudiante(rs.getInt("id"),
		                               rs.getString("nombre"),
		                               rs.getInt("edad"),
		                               rs.getString("email"),
		                               rs.getDouble("nota_media")));
		      }
		    } catch (SQLException e) {
		      throw new DatosException("Error al listar", e);
		    } finally {
		      //cerrar(rs, ps, con);
		    }
		    return lista;  
		    
	}

	
	

	@Override
	public void save(Estudiante estuadiante) throws DatosException {
		// TODO Auto-generated method stub
		   String sql = "select * from estudiantes";
		   Connection con = null;
		   PreparedStatement ps = null;
		   try {
			      con = ConexionBD.getConnection();
			      ps = con.prepareStatement(sql);
			      ps.setInt(1, estuadiante.getId());
			      ps.setString(2,estuadiante.getNombre());
			      ps.setInt(3,estuadiante.getEdad());
			      ps.setString(4,estuadiante.getEmail());
			      ps.setDouble(5, estuadiante.getNota_media());
			      ps.executeUpdate();
			    } catch (SQLException e) {
			      throw new DatosException("Error al guardar", e);
			    } finally {
			      //cerrar(ps, con);

			    }

	}


}
