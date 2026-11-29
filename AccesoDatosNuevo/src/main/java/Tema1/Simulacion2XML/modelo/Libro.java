package Tema1.Simulacion2XML.modelo;

public class Libro {
	private String id;
	private String titulo;
	private int paginas;
	private Genero genero;
	private Autor autor;
	
	public Libro(String titulo, int paginas, Autor autor) {
		super();
		this.setTitulo(titulo);
		this.setPaginas(paginas);
		this.setAutor(autor);
	}

	public Libro(String id, String titulo, int paginas, Genero genero, Autor autor) {
		super();
		this.id = id;
		this.setTitulo(titulo);
		this.setPaginas(paginas);
		this.genero = genero;
		this.setAutor(autor);
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		if(titulo != null && !titulo.isEmpty()) {
			this.titulo = titulo;

		}
		else {
			throw new IllegalArgumentException("Titulo no puede ser nulo ni vacio");
		}		
	}

	public int getPaginas() {
		return paginas;
	}

	public void setPaginas(int paginas) {
		if(paginas > 0) {
			this.paginas = paginas;
		}else {
			throw new IllegalArgumentException("Pagina no es mayor que 0");
		}
		
	
	}

	public Genero getGenero() {
		return genero;
	}

	public void setGenero(Genero genero) {
		this.genero = genero;
	}

	public Autor getAutor() {
		return autor;
	}

	public void setAutor(Autor autor) {
		if(autor != null ) {// NO hace poner lo de que el autor es vacio
			this.autor = autor;

		}
		else {
			throw new IllegalArgumentException("Autor no puede ser nulo ni vacio");
		}
	}
	
	public int calcularMinLectura() {
		return paginas * 2;
		
	}

	@Override
	public String toString() {
		return "Libro [id=" + id + ", titulo=" + titulo + ", paginas=" + paginas + ", genero=" + genero + ", autor="
				+ autor + "]";
	}
	
	
}
