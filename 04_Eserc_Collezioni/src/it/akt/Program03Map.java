/*
 Map (HashMap) Creare una mappa per associare nomi di città alle loro popolazioni stimate.
		Crea un HashMap con nome della città e relativi valori della popolazione.
		Aggiungi le seguenti coppie chiave-valore:
			"Roma": 	2.800.000
			"Milano": 	1.400.000
			"Napoli": 	  900.000
		Stampa la popolazione di "Roma".
		Aggiungi una nuova città: "Firenze" con popolazione 380.000.
		Aggiorna la popolazione di "Milano" a 1.500.000.
		Stampa tutte le città e le loro popolazioni (sia chiavi che valori).
		Verifica se la mappa contiene la chiave "Napoli".
		Stampa le città con popolazione superiore a 1.000.000
		Rimuovi la città "Napoli" dalla mappa.
		Stampa la mappa completa dopo la rimozione.

 */

package it.akt;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class Program03Map {

	public static void main(String[] args) {
		
		//dichiaro e istanzio la map
		Map<String, String> cittaPopolazione = new HashMap<String, String>();
		
		//dichiaro e istanzio le coppie chiave-valore e le inserisco nella map
		cittaPopolazione.put("Roma", "2.800.000");
		cittaPopolazione.put("Milano", "1.400.000");
		cittaPopolazione.put("Napoli", "900.000");
		
		//stampo la popolazione di Roma
		System.out.println(cittaPopolazione.get("Roma"));
		
		//aggiungo una nuova città: Firenze
		cittaPopolazione.put("Firenze", "380.000");
		
		//aggiorno la popolazione di Milano
		cittaPopolazione.put("Milano", "1.500.000");
		
		//stampo tutte le citta e le loro popolazioni
		System.out.println(cittaPopolazione);
		
		//verifico se la map contiene la chiave Napoli
		String cittaDaCercare = "Napoli";
		boolean trovata = false;
		if (cittaPopolazione.containsKey(cittaDaCercare)) {
			trovata = true;
			System.out.println(trovata);
		}
		
		//stampa la citta con popolazione superiore a 1.000.000
		for (Map.Entry<String, String> entry : cittaPopolazione.entrySet()) {
			//rimuovo i punti della stringa e poi la converto in intero per poter definire la condizione altrimenti non posso usare l'operatore >
			String valorePulito = entry.getValue().replace(".", "");
			int popolazione = Integer.parseInt(valorePulito); 
			//ora posso definire la condizione
			if (popolazione > 1000000) {
				System.out.println(entry.getKey() + " = " + entry.getValue());
			}
		}
			
		//rimuovi la città Napoli dalla map
		cittaPopolazione.remove("Napoli");
		
		//stampo la map aggiornata
		System.out.println(cittaPopolazione);
			

	}

}
