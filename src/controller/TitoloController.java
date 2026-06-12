package controller;

import model.TitoloStudio;
import repository.TitoloService;
import view.VistaTitoli;
import view.VistaUtilita;

public class TitoloController {

	private TitoloService titoloService;

	private VistaTitoli vistaTitoli;
	private VistaUtilita vistaUtilita;

	public TitoloController(TitoloService titoloService) {

		this.titoloService = titoloService;

		vistaTitoli = new VistaTitoli();
		vistaUtilita = new VistaUtilita();
	}

	public void avvia() {

		int scelta;

		do {

			vistaTitoli.menuTitoli();

			scelta = vistaUtilita.leggiIntero("Scelta: ");

			switch (scelta) {

			case 1:

				TitoloStudio titolo = new TitoloStudio();

				vistaTitoli.mascheraInserimento(titolo);

				titoloService.Inserisci(titolo);

				vistaUtilita.visualizzaMessaggio("Titolo inserito correttamente.");

				break;

			case 2:

				vistaTitoli.visualizzaTitoli(titoloService.leggiTitolo());

				break;

			case 3:

				int id = vistaUtilita.leggiIntero("ID da cercare: ");

				TitoloStudio trovato = titoloService.cercaPerId(id);

				if (trovato != null) {
					vistaTitoli.schedaTitolo(trovato);
				} else {
					vistaUtilita.visualizzaMessaggio("Titolo non trovato.");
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