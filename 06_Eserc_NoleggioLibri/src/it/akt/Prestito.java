package it.akt;

import java.time.LocalDate;

public class Prestito {
	
	private Utente utente;
	private Libro libro;
	private LocalDate dataPrestito;
	private LocalDate dataRestituzione;
	
	public Prestito (Utente utente, Libro libro) {
		this.setUtente(utente);
		this.setLibro(libro);
		this.dataPrestito= LocalDate.now(); //imposta la data del giorno
		this.dataRestituzione= null; //non ancora restituito
	}

	public Utente getUtente() {
		return utente;
	}

	public void setUtente(Utente utente) {
		this.utente = utente;
	}

	public Libro getLibro() {
		return libro;
	}

	public void setLibro(Libro libro) {
		this.libro = libro;
	}

	public LocalDate getDataPrestito() {
		return dataPrestito;
	}

	public void setDataPrestito(LocalDate dataPrestito) {
		this.dataPrestito = dataPrestito;
	}

	public LocalDate getDataRestituzione() {
		return dataRestituzione;
	}

	public void setDataRestituzione(LocalDate dataRestituzione) {
		this.dataRestituzione = dataRestituzione;
	}
	
	public void restituisci () {
		this.dataRestituzione = LocalDate.now(); //imposta la data del giorno
	}
	
	public boolean prestitoAttivo () {
		return dataRestituzione == null;
	}

	@Override
	public String toString() {
		return libro.getTitolo() + " --> " + utente.getNomeCompleto() + ", prestato il giorno " + dataPrestito + (prestitoAttivo() ? "[ATTIVO]" : "[RESTITUITO il giorno" + dataRestituzione + "]");
	}
	
}
