package views.facades;

import models.entities.*;
import models.exception.ViewException;
import models.references.LabySpecialite;
import views.utils.AffichageConsole;
import views.utils.LectureConsole;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;

public class ViewConsoleImpl implements IView {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public void afficherMessage(String message) {
        AffichageConsole.afficherMessageAvecSautLigne(message);
    }

    @Override
    public void afficherMessageErreur(String message) {
        AffichageConsole.afficherMessageAvecSautLigne("ERREUR : " + message);
    }

    @Override
    public void afficherMenuPrincipal(List<String> menu, String titre) {
        AffichageConsole.afficherMenuEntoureAvecOptionSortie(menu, titre, "Quitter");
    }

    @Override
    public void afficherMenuEncadreAvecRetour(List<String> menu, String titre) {
        AffichageConsole.afficherMenuEntoureAvecOptionSortie(menu, titre, "Retour");
    }

    @Override
    public void afficherMenuSimpleAvecRetour(List<String> choix, String nomElements) {
        AffichageConsole.afficherMessageAvecSautLigne("Liste des " + nomElements + " : ");
        AffichageConsole.afficherMenuSimpleAvecOptionSortie(choix, "Retour");
    }

    @Override
    public int lectureChoixInt(int min, int max) {
        return LectureConsole.lectureChoixInt(min, max);
    }

    @Override
    public int saisirChoixMenuAvecSortie(int tailleMenu) {
        return LectureConsole.lectureChoixInt(0, tailleMenu);
    }

    @Override
    public boolean lectureChoixBoolean() {
        return LectureConsole.lectureBoolean("Choisir (O/N) :");
    }

    @Override
    public String entrerNom() {
        return LectureConsole.lectureChaineCaracteres("Saisir un nom : ");
    }

    @Override
    public void afficherToutesLesLeague(List<League> leagues) {
        if (leagues.isEmpty()) {
            afficherMessageErreur("Aucune league disponible.");
            return;
        }
        for (League league : leagues) {
            String dateFin = league.getDateFin() != null
                    ? league.getDateFin().format(FORMATTER)
                    : "à une fin indéterminée";
            AffichageConsole.afficherMessageAvecSautLigne(String.format(
                    "Nom de la ligue : « %s »%nDu « %s » soit : %s%nEst validée : « %s »%n",
                    league.getNom(),
                    league.getDateDebut().format(FORMATTER),
                    dateFin,
                    league.estValide()
            ));
        }
    }

    @Override
    public void afficherLesChallenge(List<Challenge> challenges) {
        if (challenges.isEmpty()) {
            afficherMessageErreur("Aucun challenge disponible.");
            return;
        }
        int i = 1;
        for (Challenge challenge : challenges) {
            AffichageConsole.afficherMessageAvecSautLigne(String.format(
                    "%d - %s (%d pts)", i++, challenge.getNom(), challenge.getRewardPoints()
            ));
        }
    }

    @Override
    public void afficherLesPersonnages(List<Personnage> personnages) {
        if (personnages.isEmpty()) {
            afficherMessageErreur("Aucun personnage disponible.");
            return;
        }
        int i = 1;
        for (Personnage personnage : personnages) {
            AffichageConsole.afficherMessageAvecSautLigne(String.format(
                    "%d - %s (Level %d - %s)", i++, personnage.getPseudo(), personnage.getLevel(), personnage.getBuild()
            ));
        }
    }

    @Override
    public void afficherLesLeaguesAvecLesMeilleursSpecialite(Map<League, Set<LabySpecialite>> leaguesBuilds) {
        if (leaguesBuilds.isEmpty()) {
            afficherMessageErreur("Aucune donnée disponible.");
            return;
        }
        for (Map.Entry<League, Set<LabySpecialite>> entry : leaguesBuilds.entrySet()) {
            AffichageConsole.afficherMessageAvecSautLigne("League : « " + entry.getKey().getNom() + " »");
            for (LabySpecialite specialite : entry.getValue()) {
                AffichageConsole.afficherMessageAvecSautLigne("\tSpécialité : « " + specialite + " »");
            }
        }
    }

    @Override
    public League saisirNouvelleLeague() {
        try {
            String nom = LectureConsole.lectureChaineCaracteres("Nom de la league : ");
            String dateDebutStr = LectureConsole.lectureChaineCaracteres("Date de début (dd/MM/yyyy) : ");
            LocalDate dateDebut = LocalDate.parse(dateDebutStr.trim(), FORMATTER);
            AffichageConsole.afficherMessageAvecSautLigne("Y a-t-il une date de fin ?");
            boolean aDateFin = LectureConsole.lectureBoolean("(O/N) : ");
            LocalDate dateFin = null;
            if (aDateFin) {
                String dateFinStr = LectureConsole.lectureChaineCaracteres("Date de fin (dd/MM/yyyy) : ");
                dateFin = LocalDate.parse(dateFinStr.trim(), FORMATTER);
            }
            return FactoryEntities.fabriquerLeague(nom, dateDebut, dateFin);
        } catch (Exception e) {
            afficherMessageErreur("Erreur lors de la saisie : " + e.getMessage());
            return null;
        }
    }

    @Override
    public Personnage choisirPersonnage() {
        return null;
    }

    @Override
    public League choisirLeague() {
        return null;
    }

    @Override
    public Challenge choisirChallenge() {
        return null;
    }

    @Override
    public <T extends Enum<T>> T choisirEnum(Class<T> monEnum, Function<T, String> affichable) throws ViewException {
        if (monEnum.getEnumConstants().length == 0) {
            throw new ViewException("Aucun élément dans l'Enum");
        }
        List<String> listeAffichable = new ArrayList<>();
        for (T element : monEnum.getEnumConstants()) {
            listeAffichable.add(affichable.apply(element));
        }
        AffichageConsole.afficherMessageAvecSautLigne("Liste des " + monEnum.getSimpleName() + "s : ");
        AffichageConsole.afficherMenuSimple(listeAffichable);
        int choix = LectureConsole.lectureChoixInt(1, monEnum.getEnumConstants().length);
        return monEnum.getEnumConstants()[choix - 1];
    }

    @Override
    public <T extends AbstractEntity> T choisirDansListe(List<T> maListe, Function<T, String> affichable) throws ViewException {
        if (maListe.isEmpty()) {
            throw new ViewException("La liste est vide");
        }
        List<String> listeAffichable = new ArrayList<>();
        for (T element : maListe) {
            listeAffichable.add(affichable.apply(element));
        }
        AffichageConsole.afficherMessageAvecSautLigne("Liste des " + maListe.getFirst().getClass().getSimpleName() + "s : ");
        AffichageConsole.afficherMenuSimple(listeAffichable);
        int choix = LectureConsole.lectureChoixInt(1, maListe.size());
        return maListe.get(choix - 1);
    }
}