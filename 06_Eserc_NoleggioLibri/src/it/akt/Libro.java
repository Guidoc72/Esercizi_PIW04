package it.akt;

public class Libro {

	private String nome;
	private String autore;
	private boolean disponibile;
	
	public Libro(String nome, String autore) {
		this.nome = nome;
		this.autore = autore;
		this.disponibile=true;
	}

	public String getNome() {
		return nome;
	}

	public String getAutore() {
		return autore;
	}
	
	 public boolean isDisponibile() {
	        return disponibile;
	    }

	    public void setDisponibile(boolean disponibile) {
	        this.disponibile = disponibile;
	    }

	@Override
	public String toString() {
		return "Libro [nome=" + nome + ", autore=" + autore + "]";
	}



	
}
