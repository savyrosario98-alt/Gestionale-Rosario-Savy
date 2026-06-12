package repository;

import java.util.ArrayList;

import model.RuoloAziendale;

public class RuoloService {

	ArrayList<RuoloAziendale> ruoli = new ArrayList<>();

	private int prossimoId = 1;

	public void InserisciRuolo(RuoloAziendale ruolo) {

		ruolo.setId(prossimoId);
		prossimoId++;

		ruoli.add(ruolo);
	}

	public ArrayList<RuoloAziendale> leggiRuoli() {
		return ruoli;
	}

	public RuoloAziendale cercaPerId(int id) {
		for (RuoloAziendale ruolo : ruoli) {
			if (ruolo.getId() == id) {
				return ruolo;
			}
		}
		return null;
	}

}
