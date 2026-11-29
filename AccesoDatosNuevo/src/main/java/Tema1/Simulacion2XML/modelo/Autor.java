package Tema1.Simulacion2XML.modelo;

public class Autor {
	
	private String id;
	private String nombre;
	private String pais;
	
	
	public Autor(String nombre) {
		
		this.setNombre(nombre);
	}


	public Autor(String id, String nombre, String pais) {
		
		this.id = id;
		this.setNombre(nombre);
		this.pais = pais;
	}


	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		if(nombre != null && !nombre.isEmpty()) {
			this.nombre = nombre;

		}else {
			throw new IllegalArgumentException("Nombre no puede ser nulo ni vacio");
		}	
	}


	public String getPais() {
		return pais;
	}


	public void setPais(String pais) {
		this.pais = pais;
	}
	
	

}
