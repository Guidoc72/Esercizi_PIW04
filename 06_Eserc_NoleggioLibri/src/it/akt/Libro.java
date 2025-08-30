package it.akt;

public class Libro {
	
	private int codice;
	private String titolo;
	private String autore;
	private int anno;
	private boolean disponibile;
	
	public Libro (int codice, String titolo, String autore, int anno) {
		this.setCodice(codice);
		this.setTitolo(titolo);
		this.setAutore(autore);
		this.setAnno(anno);
		this.disponibile = true;
	}

	public int getCodice() {
		return codice;
	}
	
	public void setCodice(int codice) {
		this.codice = codice;
	}
	
	public String getTitolo() {
		return titolo;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	public String getAutore() {
		return autore;
	}

	public void setAutore(String autore) {
		this.autore = autore;
	}

	public int getAnno() {
		return anno;
	}

	public void setAnno(int anno) {
		this.anno = anno;
	}
	
	public boolean isDisponibile () {
		return disponibile;
	}
	
	public void setDisponbile(boolean disponibile) {
		this.disponibile = disponibile;
	}
	
	@Override
	public String toString() {
		return "Libro [codice=" + codice + ", titolo=" + titolo + ", autore=" + autore + ", anno=" + anno + "]";
	}

}
