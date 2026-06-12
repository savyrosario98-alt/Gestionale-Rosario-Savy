package view;

import java.util.ArrayList;

import model.Dipendente;
import model.RuoloAziendale;
import model.TitoloStudio;

public class VistaDipendenti {

	public void menuDipendenti() {

	    System.out.println("#### MENU DIPENDENTI ####");
	    System.out.println("1) Inserisci ");
	    System.out.println("2) Visualizza ");
	    System.out.println("3) Cerca per ID ");
	    System.out.println("4) Cerca per Nome e Cognome ");
	    System.out.println("5) Modifica ");
	    System.out.println("6) Elimina ");
	    System.out.println("7) Ritorna al Menu Principale");
	    System.out.println("#########################");
	    System.out.println();
	}

	public Dipendente mascheraInserimento(VistaUtilita vistaUtilita, ArrayList<TitoloStudio> titoli,
			ArrayList<RuoloAziendale> ruoli, Dipendente dipendente) {

		dipendente.setNome(vistaUtilita.leggiStringa("Nome: "));
		dipendente.setCognome(vistaUtilita.leggiStringa("Cognome: "));
		dipendente.setLuogoNascita(vistaUtilita.leggiStringa("Luogo di nascita: "));
		dipendente.setDataNascita(vistaUtilita.leggiStringa("Data di nascita: "));
		dipendente.setCodiceFiscale(vistaUtilita.leggiStringa("Codice Fiscale: "));
		dipendente.setSesso(vistaUtilita.leggiStringa("Sesso (m/f/a): "));
		dipendente.setStipendio(vistaUtilita.leggiDecimale("Stipendio: "));

		System.out.println("----- SCEGLI TITOLO DI STUDIO -----");

		for (TitoloStudio titolo : titoli) {
			System.out.println(titolo.getId() + " - " + titolo.getTitoloStudio());
		}

		int idTitolo = vistaUtilita.leggiIntero("Inserisci ID titolo scelto: ");
		dipendente.setIdTitolo(idTitolo);

		System.out.println("----- SCEGLI RUOLO AZIENDALE -----");

		for (RuoloAziendale ruolo : ruoli) {
			System.out.println(ruolo.getId() + " - " + ruolo.getRuoloAziendale());
		}

		int idRuolo = vistaUtilita.leggiIntero("Inserisci ID ruolo scelto: ");
		dipendente.setIdRuolo(idRuolo);

		return dipendente;

	}

	public void schedaDipendente(Dipendente dipendente, TitoloStudio titolo, RuoloAziendale ruolo) {
		System.out.println("ID: " + dipendente.getId());
		System.out.println("Nome: " + dipendente.getNome());
		System.out.println("Cognome: " + dipendente.getCognome());
		System.out.println("Luogo di nascita: " + dipendente.getLuogoNascita());
		System.out.println("Data di nascita: " + dipendente.getDataNascita());
		System.out.println("Codice fiscale: " + dipendente.getCodiceFiscale());
		System.out.println("Sesso: " + dipendente.getSesso());
		System.out.println("Stipendio: " + dipendente.getStipendio());
		System.out.println("Titolo di Studio: " + titolo.getTitoloStudio());
		System.out.println("Ruolo Aziendale: " + ruolo.getRuoloAziendale());
	}

	public void visualizzaDipendente(ArrayList<Dipendente> dipendenti) {

		if (dipendenti.isEmpty()) {
			System.out.println("Nessun dipendente presente.");
			return;
		}

		for (Dipendente dipendente : dipendenti) {
			System.out.println("---------------------------");
			System.out.println("ID: " + dipendente.getId());
			System.out.println("Nome: " + dipendente.getNome());
			System.out.println("Cognome: " + dipendente.getCognome());
			System.out.println("Luogo di nascita: " + dipendente.getLuogoNascita());
			System.out.println("Data di nascita: " + dipendente.getDataNascita());
			System.out.println("Codice fiscale: " + dipendente.getCodiceFiscale());
			System.out.println("Sesso: " + dipendente.getSesso());
			System.out.println("Stipendio: " + dipendente.getStipendio());
			System.out.println("ID Titolo: " + dipendente.getIdTitolo());
			System.out.println("ID Ruolo: " + dipendente.getIdRuolo());
		}

	}

	public void menuModifica() {

		System.out.println("===== MODIFICA DIPENDENTE =====");
		System.out.println("1) Nome");
		System.out.println("2) Cognome");
		System.out.println("3) Luogo di nascita");
		System.out.println("4) Data di nascita");
		System.out.println("5) Codice fiscale");
		System.out.println("6) Sesso");
		System.out.println("7) Stipendio");
		System.out.println("8) Titolo di studio");
		System.out.println("9) Ruolo aziendale");
		
	}

	public void riepilogoModifica(
			Dipendente vecchio,
			Dipendente nuovo,
			TitoloStudio titoloVecchio,
			TitoloStudio titoloNuovo,
			RuoloAziendale ruoloVecchio,
			RuoloAziendale ruoloNuovo) {

		System.out.println("===== RIEPILOGO MODIFICHE =====");

		System.out.println("Nome: "
				+ vecchio.getNome()
				+ " -> "
				+ nuovo.getNome());

		System.out.println("Cognome: "
				+ vecchio.getCognome()
				+ " -> "
				+ nuovo.getCognome());

		System.out.println("Luogo nascita: "
				+ vecchio.getLuogoNascita()
				+ " -> "
				+ nuovo.getLuogoNascita());

		System.out.println("Data nascita: "
				+ vecchio.getDataNascita()
				+ " -> "
				+ nuovo.getDataNascita());

		System.out.println("Codice fiscale: "
				+ vecchio.getCodiceFiscale()
				+ " -> "
				+ nuovo.getCodiceFiscale());

		System.out.println("Sesso: "
				+ vecchio.getSesso()
				+ " -> "
				+ nuovo.getSesso());

		System.out.println("Stipendio: "
				+ vecchio.getStipendio()
				+ " -> "
				+ nuovo.getStipendio());

		System.out.println("Titolo: "
				+ titoloVecchio.getTitoloStudio()
				+ " -> "
				+ titoloNuovo.getTitoloStudio());

		System.out.println("Ruolo: "
				+ ruoloVecchio.getRuoloAziendale()
				+ " -> "
				+ ruoloNuovo.getRuoloAziendale());
	}
}
