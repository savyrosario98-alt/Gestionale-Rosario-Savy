package controller;

import model.RuoloAziendale;
import repository.RuoloService;
import view.VistaRuoli;
import view.VistaUtilita;

public class RuoloController {

	private RuoloService ruoloService;

	private VistaRuoli vistaRuoli;
	private VistaUtilita vistaUtilita;

	public RuoloController(RuoloService ruoloService) {

		this.ruoloService = ruoloService;

		vistaRuoli = new VistaRuoli();
		vistaUtilita = new VistaUtilita();
	}

	public void avvia() {

		int scelta;

		do {

			vistaRuoli.menuRuoliAziendali();

			scelta = vistaUtilita.leggiIntero("Scelta: ");

			switch (scelta) {

			case 1:

				RuoloAziendale ruolo = new RuoloAziendale();

				vistaRuoli.mascheraInserimento(ruolo);

				ruoloService.InserisciRuolo(ruolo);

				vistaUtilita.visualizzaMessaggio("Ruolo inserito correttamente.");

				break;

			case 2:

				vistaRuoli.visualizzaRuolo(ruoloService.leggiRuoli());

				break;

			case 3:

				int id = vistaUtilita.leggiIntero("ID da cercare: ");

				RuoloAziendale trovato = ruoloService.cercaPerId(id);

				if (trovato != null) {
					vistaRuoli.schedaRuoli(trovato);
				} else {
					vistaUtilita.visualizzaMessaggio("Ruolo non trovato.");
				}

				break;

			case 4:
				break;

			default:
				vistaUtilita.visualizzaMessaggio("Scelta non valida.");
			}

		} while (scelta != 4);
	}
}