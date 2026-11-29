package EjercicioRepasoXML.Utiles;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import EjercicioRepasoXML.Exception.RepositorioException;
import EjercicioRepasoXML.Modelo.Alumno;
import EjercicioRepasoXML.Modelo.Asignatura;
import EjercicioRepasoXML.Modelo.Ciclo;

public class UtilesDomXML {
	
	private static final Logger logger = LogManager.getLogger(UtilesDomXML.class);
	private String RUTA_RESOURCES = "src/main/resources/";
	
	
	//ESCRITURA
	
	//ESTE METODO COPIAR Y PEGAR
	private Document construyoObjetoDocumento(String nombreRaiz) throws RepositorioException {
        Document documento = null;
        try {
            DocumentBuilderFactory factoria = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factoria.newDocumentBuilder();
            DOMImplementation implementacion = builder.getDOMImplementation();
            documento = implementacion.createDocument(null, nombreRaiz, null);
        } catch (Exception e) {
            throw new RepositorioException("Error al crear el documento XML");
        }
        return documento;
    }

	//ESTE METODO COPIAR Y PEGAR
    private Element creaElemento(String nombreElemento, String valorElemento, Element padre, Document documento) {
        Element elemento = documento.createElement(nombreElemento);
        padre.appendChild(elemento);
        if (valorElemento != null) {
            Text texto = documento.createTextNode(valorElemento);
            elemento.appendChild(texto);
        }
        return elemento;
    }
    
    private void agregarAsignaturaDocumento(Document documento, Element padreAsignaturas, Asignatura asignaturaAniadir) {
    	
    	creaElemento("nombre", asignaturaAniadir.getNombre(), padreAsignaturas, documento);
    	creaElemento("horas", Integer.toString(asignaturaAniadir.getHoras()), padreAsignaturas, documento); //Integer.toString() te pasa de un tipo int a String
    	creaElemento("nota", Double.toString(asignaturaAniadir.getNota()), padreAsignaturas, documento); //Double.toString() te pasa de un tipo double a String
    	
    	if(asignaturaAniadir.getIdentificador() != null && !asignaturaAniadir.getIdentificador().isBlank()) { //en este caso al no ser necesario se valida para no liarla
    		padreAsignaturas.setAttribute("id", asignaturaAniadir.getIdentificador());	
    		
    	}
    }
    
    private void agregarAlumnoDocumento(Document documento, Element padreAlumnos, Alumno alumnoAniadir) {
    	
    	creaElemento("nombreApellidos", alumnoAniadir.getNombreApellidos(), padreAlumnos, documento);
    	creaElemento("edad", Integer.toString(alumnoAniadir.getEdad()), padreAlumnos, documento);
    	if(alumnoAniadir.getCiclo()!=null) {
    		
    		creaElemento("ciclo", alumnoAniadir.getCiclo().toString(), padreAlumnos, documento);
    	
    	}
    	
    	
    	creaElemento("nombreApellidos", alumnoAniadir.getNombreApellidos(), padreAlumnos, documento);
    	
    	if(alumnoAniadir.getIdentificador() != null && !alumnoAniadir.getIdentificador().isBlank()) {
    	padreAlumnos.setAttribute("id", alumnoAniadir.getIdentificador());
    	
    	}
    	
    	Element elementoAsignaturas = creaElemento("asignaturas", null, padreAlumnos, documento);
    	
    	for (Asignatura asignatura : alumnoAniadir.getAsignaturas()) {
			
    		Element elementoAsignatura = creaElemento("asignatura", null, elementoAsignaturas, documento);
    		agregarAsignaturaDocumento(documento, elementoAsignatura, asignatura);
    		
		}
    }
    
  //ESTE METODO COPIAR Y PEGAR
    private void escribeDocumentoEnFichero(Document documento, String nombreFichero) throws RepositorioException {
    	
        try {
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = new DOMSource(documento);
            StreamResult resultado = new StreamResult(new File(RUTA_RESOURCES + nombreFichero));
            transformer.transform(source, resultado);
        } catch (Exception e) {
            throw new RepositorioException("Error al escribir el XML " + nombreFichero);
        }
    }
    
    
    //ESTE METODO COPIAR Y PEGAR A EXCEPCION DE LOS OBJETOS QUE HAT QUE CAMBIARLOS, LOS NOMBRES DE LAS FUNCIONES Y LAS ETIQUETAS
    public void escribeAlumnoEnXML(String nombreFichero, List<Alumno> alumnos) throws RepositorioException {
    	
    	 Document documento = construyoObjetoDocumento("alumnos");
         for (Alumno alumno : alumnos) {
             Element elemento = creaElemento("alumno", null, documento.getDocumentElement(), documento);
             agregarAlumnoDocumento(documento, elemento, alumno);
         }
         escribeDocumentoEnFichero(documento, nombreFichero);
    }
    
    //LECTURA
    
    public Document getDocumentFromXML(String nombreFichero) throws RepositorioException {
        Document doc = null;
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            doc = builder.parse(new File(RUTA_RESOURCES + nombreFichero));
        } catch (Exception e) {
            throw new RepositorioException("Error al leer el XML " + nombreFichero);
        }
        
        return doc;
    }
    
    
    private Asignatura fromElement2Asignatura(Element e) throws RepositorioException {
		
    	//Estas validaciones se hacen ya que son atributos obligatorios y el XML puede llegar a no contenerlos.
    	
    	
    	if ( e.getElementsByTagName("nombre").item(0) == null ) {
    		throw new RepositorioException("El nombre no puede ser nulo ");
    		
    	}
    	if ( e.getElementsByTagName("horas").item(0) == null ) {
    		throw new RepositorioException("La hora no puede ser nula ");
    		
    	}
    	if ( e.getElementsByTagName("nota").item(0) == null ) {
    		throw new RepositorioException("las notas no pueden ser nulas ");
    		
    	}
    	
    	
    	String nombreAsignatura = e.getElementsByTagName("nombre").item(0).getTextContent();
    	
    	int horasAsignatura = Integer.parseInt(e.getElementsByTagName("horas").item(0).getTextContent());
    	
    	double notasAsignatura = Double.parseDouble(e.getElementsByTagName("nota").item(0).getTextContent());
    	
    	Asignatura asignatura = new Asignatura(nombreAsignatura,horasAsignatura,notasAsignatura);
    	
    	if (e.getAttribute("id")!=null && !e.getAttribute("id").isBlank()) {
    		asignatura.setIdentificador(e.getAttribute("id"));
    	}
    	
    	return asignatura;
    	
    }
    
    public Alumno fromElement2Alumno(Element e) throws RepositorioException{
    	
    	
    	if(e.getElementsByTagName("nombreApellidos").item(0)==null) {
    		throw new RepositorioException("El nombre del alumno no debe ser nulo");
    	}
    	
    	if(e.getElementsByTagName("edad").item(0)==null) {
    		throw new RepositorioException("La edad del alumno no debe ser nula");
    	}
    	
    	String nombreAlumno = e.getElementsByTagName("nombreApellidos").item(0).getTextContent();
    	int edad = Integer.parseInt(e.getElementsByTagName("edad").item(0).getTextContent());
    	
    	NodeList nodoAsignaturas = e.getElementsByTagName("asignatura");
    	
    	List <Asignatura> listaAsignaturas= new ArrayList<Asignatura>(); 
    	
    	for (int i = 0; i < nodoAsignaturas.getLength(); i++) {
			
			Element elementoAsignatura = (Element)nodoAsignaturas.item(i); 
			
			listaAsignaturas.add(fromElement2Asignatura(elementoAsignatura));
		}
    	Alumno alumno = new Alumno(nombreAlumno,edad,listaAsignaturas);
    	
    	
		
		if(e.getAttribute("id")!=null) {
			alumno.setIdentificador(e.getAttribute("id"));
		}
		
		if(e.getElementsByTagName("ciclo").item(0)!=null) {
			Ciclo nombreCiclo = Ciclo.valueOf(e.getElementsByTagName("ciclo").item(0).getTextContent());
			alumno.setCiclo(nombreCiclo);
			
		}
		
		
    	return alumno;
    }
    
    public List<Alumno> leerAlumnoDesdeXml(Element raiz){
    	
    	List<Alumno>lista=new ArrayList<Alumno>();
    	
    	NodeList listaNodosAlumnos= raiz.getElementsByTagName("alumno");
    	
    	for (int i = 0; i < listaNodosAlumnos.getLength(); i++) {
    		
			//Se gestiona la excepcion aquí para que el bucle no se pare y se añadan.
    		
    		try {
				Alumno alumno = fromElement2Alumno((Element) listaNodosAlumnos.item(i));
				lista.add(alumno);
			} catch (RepositorioException e) {
			
				logger.error(e.getMessage());
			}
    		
    		catch (NumberFormatException e) {
    			logger.error("Problema parseando numero: "+e.getMessage());
    		}
    		
    		catch (IllegalArgumentException e) {
    			logger.error("Argumento ilegalisimo: "+e.getMessage());
    		}

    		
    		
    		
    		
		}
    	
    	
    	return lista;
    } 
    	
}


