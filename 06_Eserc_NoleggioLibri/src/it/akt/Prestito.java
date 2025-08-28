package it.akt;

import java.time.LocalDate;
import java.util.List;

public class Prestito {

	Libro libro;
	Utente utente;
	LocalDate inizioPrestito;
	LocalDate finePrestito;
	
	public Prestito(Libro libro, Utente utente) {
		this.libro = libro;
		this.utente = utente;
		this.inizioPrestito = LocalDate.now();
		this.finePrestito = null;
	}
	
	//metodo per dare il libro in prestito
	public static void libroInPrestito(Utente utente, Libro libro, List<Prestito> prestiti) {
			if (libro.isDisponibile())	{	
				Prestito prestito= new Prestito(libro, utente);
				prestiti.add(prestito);
				libro.setDisponibile(false);;
			}else {
				System.out.println("Mi dispiace " + utente.getNome() + " " + utente.getCognome() + " il libro: " + libro.getNome() + " non è attualmente disponibile!");
			}
	}
	
	//metodo restituzione libro
	public static void RestituzioneLibro(Libro libro, List<Prestito> prestiti) {
		for (Prestito p:prestiti) {
			if (p.finePrestito == null) {
				libro.setDisponibile(true);
				p.finePrestito=LocalDate.now();
				System.out.println("L'utente " + p.utente.getNome() + " " + p.utente.getCognome() + " ha restituito il libro: " + libro.getNome());
				break;
			}
		}
	}

	//metodo stampa prestitiAttivi
	public static void prestitiAttvi(List <Prestito> prestiti) {
		for (Prestito p: prestiti) {
			if (p.finePrestito==null)
				System.out.println("L' " + p.utente + "ha preso in prestito: " + p.libro + " il " + p.inizioPrestito);	
		}
	}
	
	@Override
	public String toString() {
		return "Prestito [libro=" + libro + ", utente=" + utente + ", inizioPrestito=" + inizioPrestito
				+ ", finePrestito=" + finePrestito + "]";
	}


	
}
