package it.akt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Program {

	private static final String HOST = "jdbc:oracle:thin:@2.47.57.110:1521:orcl";
    private static final String USER = "USER12";
    private static final String PASS = "AKT12";
	
	public static void main(String[] args) {  
		
		try {
            Class.forName("oracle.jdbc.driver.OracleDriver"); 
            Connection conn = DriverManager.getConnection(HOST, USER, PASS);
            System.out.println("Connessione al DB riuscita!");
         
            conn.close();
                 
        } catch (ClassNotFoundException e) {
            System.out.println("Driver JDBC non trovato!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Errore durante la connessione al DB!");
            e.printStackTrace();
        }
    
		      	
		Utente user1= new Utente("Mario", "Rossi", "1");
		Utente user2= new Utente("Luca", "Bianchi","2");
		
		Libro libro1= new Libro ("Il signore degli anelli", "J.R.R. Tolkien");
		Libro libro2= new Libro ("1984", "George Orwell");
		
		List <Prestito> prestiti= new ArrayList<>();
		
		Prestito.libroInPrestito(user2, libro2, prestiti);
		Prestito.libroInPrestito(user1, libro1, prestiti);		
		
		System.out.println("===PRESTITI ATTIVI===");
		Prestito.prestitiAttvi(prestiti);
		
		System.out.println("===PRESTITO NON DISPONIBILE===");
		Prestito.libroInPrestito(user2, libro1, prestiti);
		
		System.out.println("===RESTITUZIONE===");
		Prestito.RestituzioneLibro(libro2, prestiti);
		
		System.out.println("===PRESTITI ATTIVI===");
		Prestito.prestitiAttvi(prestiti);
		
		
		
	}

}
