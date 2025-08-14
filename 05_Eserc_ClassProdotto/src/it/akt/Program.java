package it.akt;

import java.util.ArrayList;
import java.util.List;

public class Program {

	public static void main(String[] args) {

		List <Prodotto> listaProdotti= new ArrayList<>();
		
		Prodotto prod1= new Prodotto("Computer", "Informatica", 330.90);
		Prodotto prod2= new Prodotto("Scarpe", "Abbigliamento", 95.50);
		Prodotto prod3= new Prodotto("Tavolo", "Casa", 410.00);
		
		listaProdotti.add(prod1);
		listaProdotti.add(prod2);
		listaProdotti.add(prod3);
		
		for (Prodotto p: listaProdotti) {
			System.out.println(p+" ");
		}
		
		System.out.println("====MEDIA====");
		
		//calcolo prezzo medio
		double media=0;
		for (Prodotto p:listaProdotti) {
			double risultato= prod1.getPrezzo()+prod2.getPrezzo()+prod3.getPrezzo();
			media= risultato/3;
		}
		System.out.println(media);
		
		System.out.println("=========");
		
		//stampa solo prodotti con prezzo>media
		for (Prodotto p:listaProdotti) {
			if (p.getPrezzo()>media)
				System.out.println(p);			
		}
		
		System.out.println("=========");
		
		//stampa solo elementi appartenenti ad una categoria
		for (Prodotto p:listaProdotti) {
			if(p.getCategoria()=="Abbigliamento") {
				System.out.println(p);
			}
				
		}

	}

}
