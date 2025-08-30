package it.akt;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Biblioteca {
	
	private Map<Integer, Libro> libri = new HashMap<>();
	private Map<Integer, Utente> utenti = new HashMap<>();
	private List<Prestito> prestiti = new ArrayList<>(); 
	
	//metodo per aggiungere libri
	public void aggiungiLibro (Libro libro) {
		libri.put(libro.getCodice(), libro);
	}
	
	//metodo per registrare utenti
	public void registraUtente (Utente utente) {
		utenti.put(utente.getId(), utente);
	}
	
	//metodo per effettuare i prestiti e verificare se il libro è già in prestito
	public void prestitaLibro (Utente utente, Libro libro) {
		if (!libro.isDisponibile()) { //se il libro non è disponibile stampo che è già in prestito
			System.out.println("Il libro " + libro.getTitolo() + " è già in prestito.");
			//potevamo usare anche return al posto di else perchè serve per bloccare l'esecuzione del metodo in modo tale che il blocco di codice successivo non venga eseguito, simile anche al break dei cicli.
		} else {
		//altrimenti aggiungo il nuovo prestito 
		Prestito prestito = new Prestito (utente, libro);
		prestiti.add(prestito);
		libro.setDisponbile(false); //il libro, essendo prestato, non èpiù disponibile
		System.out.println("Il libro " + libro.getTitolo() + " è stato prestato a " + utente.getNomeCompleto());
		}
	}
	
	//metodo per restituire un libro 
	public void restituisciLibro (Libro libro) {
		boolean restituito = false;
		for (Prestito p : prestiti) {
			//se il libro prestato è uguale al libro cercato e il prestito è attivo
			if (p.getLibro().equals(libro) && p.prestitoAttivo()) {
				p.restituisci(); //termina il prestito
				libro.setDisponbile(true); //il libro torna disponibile
				System.out.println("Il libro " + libro.getTitolo() + " è stato restituito da " + p.getUtente().getNomeCompleto());
				restituito = true; //avrei potuto usare return anche qui al posto del booleano per interrompere l'esecuzione del metodo
			}
		}
	}
	
	//metodo per visualizzare lo storico prestiti
	public void storicoPrestiti () {
	System.out.println("\nStorico prestiti: ");
		for (Prestito p : prestiti) {
			System.out.println(p);
		}
	}

}
