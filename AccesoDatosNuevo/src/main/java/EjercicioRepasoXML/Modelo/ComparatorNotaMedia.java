package EjercicioRepasoXML.Modelo;

import java.util.Comparator;

public class ComparatorNotaMedia implements Comparator<Alumno>{

	@Override
	public int compare(Alumno o1, Alumno o2) {
		
		return Double.compare(o2.calcularNotaMedia(), o1.calcularNotaMedia());
	}

}
