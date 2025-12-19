package p121925;

import java.util.*;

class Ramal implements Comparable<Ramal> {
	
	String nombre;
	char direccion;
	int distancia;
	
	Ramal(String nombre, char direccion, int distancia) {
		this.nombre = nombre;
		this.direccion = direccion;
		this.distancia = distancia;
	}
	
	@Override
	public int compareTo(Ramal other) {
		int cmp = distancia - other.distancia;
		if (cmp == 0) {
            int dir = direccion == 'I' ? -1 : 0;
            int otherDir = other.direccion == 'I' ? -1 : 0;
            cmp = dir - otherDir;
		}
		return cmp;
	}
	
	@Override
	public String toString() {
		return String.format("Ramal[nombre=%s, direccion=%c, distancia=%d]", nombre, direccion, distancia);
	}
}

public class B {
	
	public static Scanner in = new Scanner(System.in);

	List<String> result = new ArrayList<>();
	
	public boolean attempt() {
		List<Ramal> ramales = new ArrayList<>();
		String nombresOrdenados = "";

		int times = in.nextInt();
		
		if (times < 1) {
			return false;
		}
		
		while (times-- > 0) {
			String nombre = in.next();
			char direccion = in.next().charAt(0);
			int distancia = in.nextInt();
			
			ramales.add(new Ramal(nombre, direccion, distancia));
		}
		
		Collections.sort(ramales);
		
		for (Ramal each : ramales) {
			nombresOrdenados += each.nombre + "\n";
		}
		nombresOrdenados = nombresOrdenados.trim();

        result.add(nombresOrdenados);
		
		return true;
	}
	
	public static void main(String[] args) {
		B ej = new B();
		
		while (ej.attempt())
			;
		
		for (String each : ej.result) {
			System.out.println(each);
			System.out.println("---");
		}
	}

}
