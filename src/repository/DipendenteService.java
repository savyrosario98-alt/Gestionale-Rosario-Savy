package repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import model.Dipendente;

public class DipendenteService {

	/* public */ ArrayList<Dipendente> dipendenti = new ArrayList<>();

	private int prossimoId = 1;

	public void Inserisci(Dipendente dipendente) {

		dipendente.setId(prossimoId);
		prossimoId++;

		dipendenti.add(dipendente);
	}

	public ArrayList<Dipendente> leggiDipendente() {
		return dipendenti;
	}

	public Dipendente cercaPerId(int id) {
		for (Dipendente dipendente : dipendenti) {
			if (dipendente.getId() == id) {
				return dipendente;
			}
		}

		return null;
	}
	public void elimina(Dipendente dipendente) {
		dipendenti.remove(dipendente);
	}

//	public ArrayList<Dipendente> cercaPerNome(String nome) {
//
//	    ArrayList<Dipendente> omonimi =
//	            new ArrayList<>();
//
//	    for (Dipendente dipendente : dipendenti) {
//
//	        if (dipendente.getNome()
//	                .equalsIgnoreCase(nome)) {
//
//	            omonimi.add(dipendente);
//	        }
//	    }

	public List<Dipendente> cercaPerNomeECognome(
	        String nome,
	        String cognome) {

	    return dipendenti.stream()
	            .filter(d ->
	                    d.getNome().equalsIgnoreCase(nome)
	                    &&
	                    d.getCognome().equalsIgnoreCase(cognome))
	            .toList();
	}
	
	}
