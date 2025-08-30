package it.akt;

import java.time.LocalDate;

public class Program {

	public static void main(String[] args) {
		
		Biblioteca biblioteca = new Biblioteca ();
		
		//creo i libri
		Libro libro1 = new Libro(1, "'Orgoglio e pregiudizio'", "Jane Austen", 1813);
		Libro libro2 = new Libro(2, "'Don Chisciotte della Mancia'", "Miguel de Cervantes", 1605);
		Libro libro3 = new Libro(3, "'I promessi sposi'", "Alessandro Manzoni", 1827);
		Libro libro4 = new Libro(4, "'Il signore degli anelli'", "J. R. R. Tolkein", 1954);
		
		//aggiungo i libri
		biblioteca.aggiungiLibro(libro1);
		biblioteca.aggiungiLibro(libro2);
		biblioteca.aggiungiLibro(libro3);
		biblioteca.aggiungiLibro(libro4);
		
		//creo gli utenti
		Utente utente1 = new Utente(101, "Martina Pascucci");
		Utente utente2 = new Utente(102, "Giulia Pascucci");
		Utente utente3 = new Utente(103, "Raffaella Perret");
		
		//registrazione utenti
		biblioteca.registraUtente(utente1);
		biblioteca.registraUtente(utente2);	
		biblioteca.registraUtente(utente3);	
		
		//verifico e creo i prestiti
		biblioteca.prestitaLibro(utente3, libro4); //prestito effettuato
		biblioteca.prestitaLibro(utente2, libro3); //prestito effettuato
		biblioteca.prestitaLibro(utente1, libro4); //libro non disponibile perchè già in prestito
		
		System.out.println();
		
		//restituisco un libro
		biblioteca.restituisciLibro(libro4); //il libro torna disponibile perchè restituito
		
		System.out.println();
		
		//effettuo un nuovo prestito del libro appena restituito
		biblioteca.prestitaLibro(utente1, libro4);
		
		System.out.println();
		
		//stampo lo storico prestiti
		biblioteca.storicoPrestiti();
		
	}

}
