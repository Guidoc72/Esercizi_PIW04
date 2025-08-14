package it.akt;

public class Prodotto {

	private String nome;
	private String categoria;
	private double prezzo;
	
	public Prodotto(String nome, String categoria, double prezzo) {
		super();
		this.nome = nome;
		this.categoria = categoria;
		this.prezzo = prezzo;
	}

	public String getNome() {
		return nome;
	}

	public String getCategoria() {
		return categoria;
	}

	public double getPrezzo() {
		return prezzo;
	}

	@Override
	public String toString() {
		return "Prodotto [nome=" + nome + ", categoria=" + categoria + ", prezzo=" + prezzo + "]";
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
