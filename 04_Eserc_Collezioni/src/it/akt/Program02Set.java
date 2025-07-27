/*
 Set (HashSet) Creare un set di numeri interi.
		Crea un HashSet di Integer chiamato numeriUnici.
		Aggiungi i seguenti numeri al set: 10, 20, 10, 30, 40, 20.
		Stampa tutti i numeri presenti nel set. Cosa noti riguardo i duplicati?
		Verifica se il numero 30 è presente nel set.
		Rimuovi il numero 40 dal set.
		Stampa il set dopo la rimozione.
		Svuota tutto il set.
		Controlla se il set è vuoto.
 */

package it.akt;

import java.util.HashSet;
import java.util.Set;

public class Program02Set {

	public static void main(String[] args) {
		
		//dichiaro e istanzio l'hashset
		Set<Integer> numeriUnici = new HashSet<Integer>();
		
		//dichiaro e istanzio i numeri del set
		Integer numero1 = new Integer (10);
		Integer numero2 = new Integer (20);
		Integer numero3 = new Integer (10);
		Integer numero4 = new Integer (30);
		Integer numero5 = new Integer (40);
		Integer numero6 = new Integer (20);
		
		//aggiungo i numeri al set
		numeriUnici.add(numero1);
		numeriUnici.add(numero2);
		numeriUnici.add(numero3);
		numeriUnici.add(numero4);
		numeriUnici.add(numero5);
		numeriUnici.add(numero6);
		
		//stampo il set (non ci sono duplicati nonostante nella lista abbiamo 2 duplicati: 10 e 20)
		System.out.println(numeriUnici);
		
		//verifico se il numero 30 è presente nel set
		int numeroDaCercare = 30;
		boolean trovato = false;
		if (numeriUnici.contains(numeroDaCercare)) {
			trovato = true;
			System.out.println(trovato);
		}
		
		//rimuovo il numero 40 dal set
		numeriUnici.remove(numero5);
		
		//stampo il set aggiornato
		System.out.println(numeriUnici);
		
		//svuoto tutto il set
		numeriUnici.clear();
		
		//controllo se il set è vuoto
		System.out.println(numeriUnici.isEmpty());
		
	}

}
