/*
 List (ArrayList) Creare una lista di nomi, aggiungere elementi, rimuovere elementi e stamparli.
		Crea un ArrayList di String chiamato nomiStudenti.
		Aggiungi i seguenti nomi alla lista: "Alice", "Bob", "Charlie", "Alice".
		Stampa tutti i nomi presenti nella lista.
		Rimuovi la prima occorrenza di "Alice" dalla lista.
		Stampa nuovamente la lista per vedere il cambiamento.
		Verifica se "Bob" è presente nella lista e stampa un messaggio che lo comunichi all'utente.
		Stampa la dimensione attuale della lista.
 */

package it.akt;

import java.util.ArrayList;
import java.util.List;

public class Program01List {

	public static void main(String[] args) {
		
		//dichiaro e istanzio l'ArrayList
		List<String> nomiStudenti = new ArrayList<String>();
		
		//dichiaro e istanzio i noi degli studenti
		String studente1 = new String ("Alice");
		String studente2 = new String ("Bob");
		String studente3 = new String ("Charlie");
		String studente4 = new String ("Alice");
		
		//aggiungo i seguenti nomi alla lista
		nomiStudenti.add(studente1);
		nomiStudenti.add(studente2);
		nomiStudenti.add(studente3);
		nomiStudenti.add(studente4);
		
		//stampo la lista
		System.out.println(nomiStudenti.toString());
		
		//rimuovo la prima occorrenza di Alice nella lista
		nomiStudenti.removeFirst();
		
		//stampo nuovamente la lista per vedere il risultato aggiornato
		System.out.println(nomiStudenti.toString());
		
		//verifico se Bob è presente nella lista e stampo un messaggio che lo comunichi all'utente
		String nomeDaCercare = "Bob";
		if (nomiStudenti.contains(nomeDaCercare)) {
			System.out.println("Il nome " + nomeDaCercare + " è presente nella lista.");
		} else {
			System.out.println("Il nome " + nomeDaCercare + " non è presente nella lista.");
		}
		
		//stampo la dimensione attuale della lista
		System.out.println(nomiStudenti.size());
		
	}

}
