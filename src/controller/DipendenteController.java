package controller;

import java.util.ArrayList;
import java.util.List;

import model.Dipendente;
import model.RuoloAziendale;
import model.TitoloStudio;
import repository.DipendenteService;
import repository.RuoloService;
import repository.TitoloService;
import view.VistaDipendenti;
import view.VistaUtilita;

public class DipendenteController {

    private DipendenteService dipendenteService;
    private TitoloService titoloService;
    private RuoloService ruoloService;

    private VistaDipendenti vistaDipendenti;
    private VistaUtilita vistaUtilita;

    public DipendenteController(
            DipendenteService dipendenteService,
            TitoloService titoloService,
            RuoloService ruoloService) {

        this.dipendenteService = dipendenteService;
        this.titoloService = titoloService;
        this.ruoloService = ruoloService;

        this.vistaDipendenti = new VistaDipendenti();
        this.vistaUtilita = new VistaUtilita();
    }

    public void avvia() {

        int scelta;
        Dipendente dipendente;

        do {

            vistaDipendenti.menuDipendenti();
            scelta = vistaUtilita.leggiIntero("Scelta: ");

            switch (scelta) {

                case 1:

                    if (titoloService.leggiTitolo().isEmpty()) {
                        vistaUtilita.visualizzaMessaggio(
                                "Inserire almeno un titolo di studio.");
                        break;
                    }

                    if (ruoloService.leggiRuoli().isEmpty()) {
                        vistaUtilita.visualizzaMessaggio(
                                "Inserire almeno un ruolo aziendale.");
                        break;
                    }

                    dipendente = new Dipendente();

                    vistaDipendenti.mascheraInserimento(
                            vistaUtilita,
                            titoloService.leggiTitolo(),
                            ruoloService.leggiRuoli(),
                            dipendente);

                    dipendenteService.Inserisci(dipendente);

                    vistaUtilita.visualizzaMessaggio(
                            "Dipendente inserito correttamente.");
                    break;

                case 2:

                    if (dipendenteService.leggiDipendente().isEmpty()) {
                        vistaUtilita.visualizzaMessaggio("Nessun dipendente presente.");
                        break;
                    }

                    for (Dipendente dip : dipendenteService.leggiDipendente()) {

                        TitoloStudio titolo =
                                titoloService.cercaPerId(dip.getIdTitolo());

                        RuoloAziendale ruolo =
                                ruoloService.cercaPerId(dip.getIdRuolo());

                        vistaDipendenti.schedaDipendente(dip, titolo, ruolo);

                        System.out.println("----------------------");
                    }
                    break;

                case 3:

                    int id = vistaUtilita.leggiIntero("ID da cercare: ");

                    Dipendente trovato = dipendenteService.cercaPerId(id);

                    if (trovato != null) {

                        TitoloStudio titolo =
                                titoloService.cercaPerId(trovato.getIdTitolo());

                        RuoloAziendale ruolo =
                                ruoloService.cercaPerId(trovato.getIdRuolo());

                        vistaDipendenti.schedaDipendente(trovato, titolo, ruolo);

                    } else {
                        vistaUtilita.visualizzaMessaggio("Dipendente non trovato.");
                    }
                    break;
                    
//                case 4:
//
//                    String nome =
//                            vistaUtilita.leggiStringa(
//                                    "Nome da cercare: ");
//
//                    ArrayList<Dipendente> risultati =
//                            dipendenteService.cercaPerNome(nome);
//
//                    if (risultati.isEmpty()) {
//
//                        vistaUtilita.visualizzaMessaggio(
//                                "Nessun dipendente trovato.");
//
//                        break;
//                    }
//
//                    for (Dipendente dip : risultati) {
//
//                        TitoloStudio titolo =
//                                titoloService.cercaPerId(
//                                        dip.getIdTitolo());
//
//                        RuoloAziendale ruolo =
//                                ruoloService.cercaPerId(
//                                        dip.getIdRuolo());
//
//                        vistaDipendenti.schedaDipendente(
//                                dip,
//                                titolo,
//                                ruolo);
//
//                        System.out.println("----------------------");
//                    }
//
//                    break;
                    
                case 4:

                    String nome =
                            vistaUtilita.leggiStringa(
                                    "Nome: ");

                    String cognome =
                            vistaUtilita.leggiStringa(
                                    "Cognome: ");

                    List<Dipendente> risultati =
                            dipendenteService.cercaPerNomeECognome(
                                    nome,
                                    cognome);

                    if (risultati.isEmpty()) {

                        vistaUtilita.visualizzaMessaggio(
                                "Nessun dipendente trovato.");

                    } else {

                        for (Dipendente dip : risultati) {

                            TitoloStudio titolo =
                                    titoloService.cercaPerId(
                                            dip.getIdTitolo());

                            RuoloAziendale ruolo =
                                    ruoloService.cercaPerId(
                                            dip.getIdRuolo());

                            vistaDipendenti.schedaDipendente(
                                    dip,
                                    titolo,
                                    ruolo);

                            System.out.println("----------------------");
                        }
                    }

                    break;

                case 5:

                    int idModifica =
                            vistaUtilita.leggiIntero("ID dipendente da modificare: ");

                    Dipendente originale =
                            dipendenteService.cercaPerId(idModifica);

                    if (originale == null) {
                        vistaUtilita.visualizzaMessaggio("Dipendente non trovato.");
                        break;
                    }

                    Dipendente copia = new Dipendente(originale);

                    do {

                        vistaDipendenti.menuModifica();

                        int sceltaModifica =
                                vistaUtilita.leggiIntero("Scelta: ");

                        switch (sceltaModifica) {

                            case 1:
                                copia.setNome(vistaUtilita.leggiStringa("Nuovo nome: "));
                                break;

                            case 2:
                                copia.setCognome(vistaUtilita.leggiStringa("Nuovo cognome: "));
                                break;

                            case 3:
                                copia.setLuogoNascita(
                                        vistaUtilita.leggiStringa("Nuovo luogo di nascita: "));
                                break;

                            case 4:
                                copia.setDataNascita(
                                        vistaUtilita.leggiStringa("Nuova data di nascita: "));
                                break;

                            case 5:
                                copia.setCodiceFiscale(
                                        vistaUtilita.leggiStringa("Nuovo codice fiscale: "));
                                break;

                            case 6:
                                copia.setSesso(vistaUtilita.leggiStringa("Nuovo sesso: "));
                                break;

                            case 7:
                                copia.setStipendio(
                                        vistaUtilita.leggiDecimale("Nuovo stipendio: "));
                                break;

                            case 8:

                                for (TitoloStudio titolo : titoloService.leggiTitolo()) {
                                    System.out.println(
                                            titolo.getId() + " - " + titolo.getTitoloStudio());
                                }

                                copia.setIdTitolo(
                                        vistaUtilita.leggiIntero("ID titolo: "));
                                break;

                            case 9:

                                for (RuoloAziendale ruolo : ruoloService.leggiRuoli()) {
                                    System.out.println(
                                            ruolo.getId() + " - " + ruolo.getRuoloAziendale());
                                }

                                copia.setIdRuolo(
                                        vistaUtilita.leggiIntero("ID ruolo: "));
                                break;


                            default:
                                vistaUtilita.visualizzaMessaggio("Scelta non valida.");
                        }

                    } while (vistaUtilita.sceltaModifica().equalsIgnoreCase("s"));

                    TitoloStudio titoloVecchio =
                            titoloService.cercaPerId(originale.getIdTitolo());

                    TitoloStudio titoloNuovo =
                            titoloService.cercaPerId(copia.getIdTitolo());

                    RuoloAziendale ruoloVecchio =
                            ruoloService.cercaPerId(originale.getIdRuolo());

                    RuoloAziendale ruoloNuovo =
                            ruoloService.cercaPerId(copia.getIdRuolo());

                    vistaDipendenti.riepilogoModifica(
                            originale,
                            copia,
                            titoloVecchio,
                            titoloNuovo,
                            ruoloVecchio,
                            ruoloNuovo);

                    String risposta =
                            vistaUtilita.leggiStringa("Confermi la modifica? (s/n)");

                    if (risposta.equalsIgnoreCase("s")) {

                        originale.setNome(copia.getNome());
                        originale.setCognome(copia.getCognome());
                        originale.setLuogoNascita(copia.getLuogoNascita());
                        originale.setDataNascita(copia.getDataNascita());
                        originale.setCodiceFiscale(copia.getCodiceFiscale());
                        originale.setSesso(copia.getSesso());
                        originale.setStipendio(copia.getStipendio());
                        originale.setIdTitolo(copia.getIdTitolo());
                        originale.setIdRuolo(copia.getIdRuolo());

                        vistaUtilita.visualizzaMessaggio("Modifica effettuata.");

                    } else {
                        vistaUtilita.visualizzaMessaggio("Modifica annullata.");
                    }

                    break;

                case 6:

                    int idElimina =
                            vistaUtilita.leggiIntero("ID dipendente da eliminare: ");

                    Dipendente daEliminare =
                            dipendenteService.cercaPerId(idElimina);

                    if (daEliminare == null) {
                        vistaUtilita.visualizzaMessaggio("Dipendente non trovato.");
                        break;
                    }

                    boolean confermato =
                            vistaUtilita.conferma(
                                    "Eliminare " +
                                            daEliminare.getNome() + " " +
                                            daEliminare.getCognome() + "?");

                    if (confermato) {

                        dipendenteService.elimina(daEliminare);
                        vistaUtilita.visualizzaMessaggio("Dipendente eliminato.");

                    } else {
                        vistaUtilita.visualizzaMessaggio("Eliminazione annullata.");
                    }

                    break;

                case 7:
                    vistaUtilita.visualizzaMessaggio("Uscita dal programma.");
                    break;

                default:
                    vistaUtilita.visualizzaMessaggio("Scelta non valida.");
            }

        } while (scelta != 7);
    }
}