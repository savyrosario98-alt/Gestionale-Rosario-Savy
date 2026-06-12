package view;

import java.util.ArrayList;

import model.TitoloStudio;

public class VistaTitoli {

	VistaUtilita vistaUtilita = new VistaUtilita();

	public void menuTitoli() {
		System.out.println("#### MENU TITOLI DI STUDIO ####");
		System.out.println("1) Inserisci ");
		System.out.println("2) Visualizza ");
		System.out.println("3) Cerca ");
		System.out.println("4) Ritorna al Menu Principale");
		System.out.println("###############################");
		System.out.println();
	}

	public void mascheraInserimento(TitoloStudio titolo) {
		titolo.setTitoloStudio(vistaUtilita.leggiStringa("Titolo di studio: "));
	}

	public void schedaTitolo(TitoloStudio titolo) {
		System.out.println("ID: " + titolo.getId());
		System.out.println("Titolo di studio: " + titolo.getTitoloStudio());
	}

	public void visualizzaTitoli(ArrayList<TitoloStudio> titoli) {

		if (titoli.isEmpty()) {
			System.out.println("Nessun titolo presente.");
			return;
		}

		for (TitoloStudio titolo : titoli) {
			schedaTitolo(titolo);
			System.out.println("-------------------------");
		}
	}

}
