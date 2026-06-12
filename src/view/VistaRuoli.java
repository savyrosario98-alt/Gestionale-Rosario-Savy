package view;

import java.util.ArrayList;

import model.RuoloAziendale;

public class VistaRuoli {

	VistaUtilita vistaUtilita = new VistaUtilita();

	public void menuRuoliAziendali() {
		System.out.println("#### MENU Ruoli Aziendali ####");
		System.out.println("1) Inserisci ");
		System.out.println("2) Visualizza ");
		System.out.println("3) Cerca ");
		System.out.println("4) Ritorna al Menu Principale");
		System.out.println("##############################");
		System.out.println();
	}

	public void mascheraInserimento(RuoloAziendale ruolo) {
		ruolo.setRuoloAziendale(vistaUtilita.leggiStringa("Ruolo Aziendale: "));
	}

	public void schedaRuoli(RuoloAziendale ruolo) {
		System.out.println("ID: " + ruolo.getId());
		System.out.println("Ruolo Aziendale: " + ruolo.getRuoloAziendale());
	}

	public void visualizzaRuolo(ArrayList<RuoloAziendale> ruoli) {

		if (ruoli.isEmpty()) {
			System.out.println("Nessun ruolo presente.");
			return;
		}

		for (RuoloAziendale ruolo : ruoli) {
			schedaRuoli(ruolo);
			System.out.println("-------------------------");
		}

	}

}
