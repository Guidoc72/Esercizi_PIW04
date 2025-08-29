package it.akt;

import java.util.ArrayList;
import java.util.List;

public class Program {

	public static void main(String[] args) {
		
		//creo dei prodotti (3 per ogni categoria)
		Prodotto p1 = new Prodotto("telefono", "informatica", 599.00);
		Prodotto p2 = new Prodotto("computer", "informatica", 850.90);
		Prodotto p3 = new Prodotto("cuffie", "informatica", 150.50);
		Prodotto p4= new Prodotto("scarpe", "abbigliamento", 110.00);
		Prodotto p5 = new Prodotto("maglietta", "abbigliamento", 25.99);
		Prodotto p6 = new Prodotto("jeans", "abbigliamento", 34.99);
		Prodotto p7 = new Prodotto("sedia", "casa", 60.00);
		Prodotto p8 = new Prodotto("tavolo", "casa", 210.90);
		Prodotto p9 = new Prodotto("poltrona", "casa", 349.99);
		
		//creo una lista in cui aggiungo tutti i prodotti
		List<Prodotto> prodotti = new ArrayList <>();
		prodotti.add(p1);
		prodotti.add(p2);
		prodotti.add(p3);
		prodotti.add(p4);
		prodotti.add(p5);
		prodotti.add(p6);
		prodotti.add(p7);
		prodotti.add(p8);
		prodotti.add(p9);
		
		//stampa il contenuto della collezione
		System.out.println("Prodotti: ");
		for (Prodotto prod : prodotti) {
			System.out.println(prod);
		}
		
		//calcolo il prezzo medio dei prodotti della lista
		double somma = 0;
		for (Prodotto prod : prodotti) {
			somma += prod.getPrezzo();
		}
		double media = somma / prodotti.size();
		System.out.println("\nPrezzo medio dei prodotti: " + media);
		
		//stampo solo i prodotti con prezzo superiore alla media
		System.out.println("\nProdotti con prezzo superiore alla media: ");
		for (Prodotto prod : prodotti) {
			if (prod.getPrezzo() > media) 
				System.out.println(prod);
		}
		
		//stampo solo i prodotti appartenenti a una determinata categoria
		String categoriaScelta = "abbigliamento";
		System.out.println("\nProdotti apparteneti alla categoria " + categoriaScelta + ": ");
		for (Prodotto prod : prodotti) {
			if (prod.getCategoria().equals(categoriaScelta)) {
			System.out.println(prod);
			}
		}


	}

}
