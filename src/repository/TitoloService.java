package repository;

import java.util.ArrayList;

import model.TitoloStudio;

public class TitoloService {

	ArrayList<TitoloStudio> titoli = new ArrayList<>();
	private int prossimoId = 1;

	public void Inserisci(TitoloStudio titolo) {

		titolo.setId(prossimoId);
		prossimoId++;

		titoli.add(titolo);
	}

	public ArrayList<TitoloStudio> leggiTitolo() {
		return titoli;
	}

	public TitoloStudio cercaPerId(int id) {
		for (TitoloStudio titolo : titoli) {
			if (titolo.getId() == id) {
				return titolo;
			}
		}
		return null;
	}

}
