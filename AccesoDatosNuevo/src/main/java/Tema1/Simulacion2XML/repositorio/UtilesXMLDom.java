package Tema1.Simulacion2XML.repositorio;

import java.io.File;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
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
import org.xml.sax.SAXException;

import Tema1.Simulacion2XML.modelo.Autor;
import Tema1.Simulacion2XML.modelo.Genero;
import Tema1.Simulacion2XML.modelo.Libro;


public class UtilesXMLDom {

	private static final String RUTA_RESOURCES = "src/main/resources/";
	private static final Logger logger = LogManager.getLogger(UtilesXMLDom.class);
	
	private Document construyoObjetoDocumento(String nombreRaiz) throws ParserConfigurationException {
		Document documento = null;
		DocumentBuilderFactory factoria = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factoria.newDocumentBuilder();
		DOMImplementation implementacion = builder.getDOMImplementation();
		documento = implementacion.createDocument(null, nombreRaiz, null);
		// Primer parámetro uri: si null no está validado por ninguna ruta
		// segundo parámetro: nombre fichero
		// tercer parámetro: document type Por defecto null Permite asociar DTD
		return documento;
	}
	
	private Element creaElemento(String nombreElemento, String valorElemento, Element padre, Document documento) {
		Element elemento = documento.createElement(nombreElemento);
		if (valorElemento != null) {
			Text texto = documento.createTextNode(valorElemento);
			elemento.appendChild(texto);// Cargo el elemento con el valor
		}
		padre.appendChild(elemento);// Se lo asigno a su padre como Hijo
		return elemento;
	}
	
	private void  agregarAutorDocumento(Document documento , Element padreAutor,Autor a) {
		
		creaElemento("nombre", a.getNombre(), padreAutor, documento);
		
		if(a.getPais() != null) {
			creaElemento("pais", a.getPais(), padreAutor, documento);
		}
		
		if(a.getId() != null && !a.getId().isEmpty()) {
			padreAutor.setAttribute("id", a.getId());
		}
		
	}
	
	private void agregarLibroDocumento(Document documento , Element padreLibro,Libro l) {
		creaElemento("titulo", l.getTitulo(), padreLibro, documento);
		creaElemento("paginas", Integer.toString(l.getPaginas()), padreLibro, documento);

		if(l.getGenero() != null){
			creaElemento("genero", l.getGenero().toString(), padreLibro, documento);
		}
		if(l.getId() != null && !l.getId().isEmpty()) {
			padreLibro.setAttribute("id", l.getId());
		}
		
		Element elementoAutor = creaElemento("autor", null, padreLibro, documento);
		agregarAutorDocumento(documento, elementoAutor, l.getAutor());
		
	}
	private void escribeDocumentoEnFichero(Document documento, String nombreFichero) throws TransformerException {
		// clases necesarias finalizar la creación del archivo XML
		TransformerFactory transformerFactory = TransformerFactory.newInstance();
		Transformer transformer;
		transformer = transformerFactory.newTransformer();
		DOMSource source = new DOMSource(documento);
		StreamResult resultado = new StreamResult(new File(this.RUTA_RESOURCES + nombreFichero));
		transformer.transform(source, resultado);
	}
	
	public void escribeLibroEnXml(String nombreFichero, List<Libro> libros) throws ParserConfigurationException, TransformerException {
		Document documento = construyoObjetoDocumento("libros");
		for (Libro libro : libros) {
			Element elemento = creaElemento("libro", null, documento.getDocumentElement(), documento);
			agregarLibroDocumento(documento, elemento, libro);
		}
		
		escribeDocumentoEnFichero(documento, nombreFichero);
		
	}
	
	
	//De aqui para abajo lectura
	public Document getDocumentFromXML(String nombreFichero)  {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder;
        Document doc = null;
        try {
            builder = factory.newDocumentBuilder();
            doc = builder.parse(new File(RUTA_RESOURCES,nombreFichero));
        } catch (ParserConfigurationException e) {
        	logger.error(e.getMessage());
        } catch (SAXException e) {
        	logger.error(e.getMessage());

        } catch (IOException e) {
        	logger.error(e.getMessage());
        }

        return doc;
    }
	
	private Autor fromElement2Autor(Element elemento) {
		String nombre = elemento.getElementsByTagName("nombre").item(0).getTextContent();
		Autor autor = new Autor(nombre);
		
		if(!elemento.getAttribute("id").isEmpty()) {
			autor.setId(elemento.getAttribute("id"));
		}
		
		NodeList paises = elemento.getElementsByTagName("pais");
		
		if(paises.getLength() > 0) {
			autor.setPais(paises.item(0).getTextContent());
		}
		return autor;
		
	}
	
	private Libro fromElement2Libro(Element elemento) {
		String titulo = elemento.getElementsByTagName("titulo").item(0).getTextContent();
		int paginas = Integer.parseInt(elemento.getElementsByTagName("paginas").item(0).getTextContent());
		Element elementoAutor = (Element) elemento.getElementsByTagName("autor").item(0);
		Autor autor = fromElement2Autor(elementoAutor);
		
		Libro libro = new Libro(titulo, paginas, autor);
		
		if(!elemento.getAttribute("id").isEmpty()) {
			libro.setId(elemento.getAttribute("id"));
		}
		
		NodeList generos = elemento.getElementsByTagName("genero");

		if(generos.getLength() > 0) {
			libro.setGenero(Genero.valueOf(generos.item(0).getTextContent()));
		}
		return libro;
			
	}
	public List<Libro> leerLibroXML(Element raiz){
		NodeList listaNodos = raiz.getElementsByTagName("libro");
		List<Libro> listaLibros = new ArrayList<Libro>();
		for (int i = 0; i < listaNodos.getLength(); i++) {
			Element elementoLibro = (Element) listaNodos.item(i);
			Libro libro = fromElement2Libro(elementoLibro);
			listaLibros.add(libro);
		}
		
		return listaLibros;
		
		
	}
	
	
	
}
