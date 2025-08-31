package it.akt;

import java.time.LocalDate;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Program {

	    // Parametri di connessione al tuo database Oracle
		//private static final String MySQL_HOST = "jdbc:mysql://localhost:3306/libreiria?serverTimezone=UTC";
	    //private static final String HOST = "jdbc:oracle:thin:@localhost:1521/ORCLPDB";
	    //private static final String USER = "LibreriaUser";
	    //private static final String PASS = "1234"; 
		
		//Connection string per DB AKT

	private static final String HOST = "jdbc:oracle:thin:@2.47.57.110:1521:orcl";
    private static final String USER = "USER13";	    
    private static final String PASS = "AKT13";

	  	public static void main(String[] args) {
	        // La connessione, lo statement e il ResultSet sono risorse che devono essere chiuse.
	        // try-with-resources (introdotto in Java 7) assicura che vengano chiuse automaticamente.
	        try (Connection conn = DriverManager.getConnection(HOST, USER, PASS);
	             Statement stmt = conn.createStatement()) {

	            System.out.println("Connessione al database riuscita!");
	            System.out.println();
	            conn.close();

	        } catch (SQLException e) {
	            // Gestione delle eccezioni SQL (es. connessione fallita, query errata)
	            System.err.println("Errore SQL: " + e.getMessage());
	            e.printStackTrace();
	        } catch (Exception e) {
	            // Gestione di altre eccezioni generiche
	            System.err.println("Si è verificato un errore inatteso: " + e.getMessage());
	            e.printStackTrace();
	        }
		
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
