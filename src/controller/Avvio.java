
package controller;

import repository.DipendenteService;
import repository.RuoloService;
import repository.TitoloService;
import view.VistaUtilita;

public class Avvio {

	public static void main(String[] args) {

		Avvio avvio = new Avvio();
		avvio.avvia();

	}

	private DipendenteService dipendenteService;
	private TitoloService titoloService;
	private RuoloService ruoloService;

	private DipendenteController dipendenteController;
	private TitoloController titoloController;
	private RuoloController ruoloController;

	private VistaUtilita vistaUtilita;

	public Avvio() {

		dipendenteService = new DipendenteService();
		titoloService = new TitoloService();
		ruoloService = new RuoloService();

		dipendenteController = new DipendenteController(dipendenteService, titoloService, ruoloService);

		titoloController = new TitoloController(titoloService);

		ruoloController = new RuoloController(ruoloService);

		vistaUtilita = new VistaUtilita();
	}

	public void avvia() {

		int scelta;

		do {

			vistaUtilita.menuPrincipale();

			scelta = vistaUtilita.leggiIntero("Scelta: ");

			switch (scelta) {

			case 1:
				dipendenteController.avvia();
				break;

			case 2:
				ruoloController.avvia();
				break;

			case 3:
				titoloController.avvia();
				break;

			case 4:
				vistaUtilita.visualizzaMessaggio("Arrivederci!");
				break;

			default:
				vistaUtilita.visualizzaMessaggio("Scelta non valida!");
			}

		} while (scelta != 5);
	}
}