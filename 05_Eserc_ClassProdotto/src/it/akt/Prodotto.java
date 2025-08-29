package it.akt;

public class Prodotto {
	
	private String nome;
	private String categoria;
	private double prezzo;
	
	public Prodotto(String nome, String categoria, double prezzo) {
		this.setNome(nome);
		this.setCategoria(categoria);
		this.setPrezzo(prezzo);
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public double getPrezzo() {
		return prezzo;
	}

	public void setPrezzo(double prezzo) {
		this.prezzo = prezzo;
	}

	@Override
	public String toString() {
		return "Prodotto [nome=" + nome + ", categoria=" + categoria + ", prezzo=" + prezzo + "]";
	}

}
