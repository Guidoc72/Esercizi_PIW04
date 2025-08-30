package it.akt;

public class Utente {
	
	private int id;
	private String nomeCompleto;
	
	public Utente (int id, String nomeCompleto) {
		this.setId(id);
		this.setNomeCompleto(nomeCompleto);
	}

	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public String getNomeCompleto() {
		return nomeCompleto;
	}

	public void setNomeCompleto(String nomeCompleto) {
		this.nomeCompleto = nomeCompleto;
	}

	@Override
	public String toString() {
		return "Utente [id=" + id + ", nomeCompleto=" + nomeCompleto + "]";
	}

}
