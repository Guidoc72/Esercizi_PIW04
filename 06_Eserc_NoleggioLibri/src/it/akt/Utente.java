package it.akt;

public class Utente {

	private String nome;
	private String cognome;
	private String codiceUtente;
	
	public Utente(String nome, String cognome, String codiceUtente) {
		super();
		this.nome = nome;
		this.cognome=cognome;
		this.codiceUtente = codiceUtente;
	}

	public String getNome() {
		return nome;
	}
	
	public String getCognome() {
		return cognome;
	}

	public String getCodiceUtente() {
		return codiceUtente;
	}

	@Override
	public String toString() {
		return "Utente [nome=" + nome + ", cognome=" + cognome + ", codiceUtente=" + codiceUtente + "]";
	}

}