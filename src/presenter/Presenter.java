package presenter;

import models.entities.Challenge;
import models.entities.League;
import models.entities.Personnage;
import models.exception.EntityExeption;
import models.exception.ViewException;
import models.facades.IModel;
import models.references.LabySpecialite;
import views.facades.IView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Presenter {
    private final IModel model;
    private final IView view;

    private static final int CHOIX_SORTIE = 0;

    private static final String TITRE_MENU_PRINCIPAL = "Path of Exile - League Manager";
    private static final List<String> MENU_PRINCIPAL = Arrays.asList(
            "Ajouter une League",
            "Afficher toutes les Leagues",
            "Afficher les Challenges d'une League",
            "Afficher les Personnages d'une League",
            "Afficher les Leagues avec leurs 3 meilleurs builds"
    );
    private static final int TAILLE_MENU_PRINCIPAL = MENU_PRINCIPAL.size();

    public Presenter(IModel model, IView view) {
        this.model = model;
        this.view = view;
    }

    public void start() {
        int choix;
        do {
            view.afficherMenuPrincipal(MENU_PRINCIPAL, TITRE_MENU_PRINCIPAL);
            choix = view.saisirChoixMenuAvecSortie(TAILLE_MENU_PRINCIPAL);
            gestionMenu(choix);
        } while (choix != CHOIX_SORTIE);
    }

    private void gestionMenu(int choix) {
        try {
            switch (choix) {
                case 1 -> ajouterLeague();
                case 2 -> afficherToutesLesLeagues();
                case 3 -> afficherChallengesDuneLeague();
                case 4 -> afficherPersonnagesDuneLeague();
                case 5 -> afficherLeaguesAvecMeilleursBuilds();
                case CHOIX_SORTIE -> view.afficherMessage("Au revoir !");
            }
        } catch (ViewException | EntityExeption e) {
            view.afficherMessageErreur("Erreur : " + e.getMessage());
        }
    }

    // CAS 1 — Ajouter une League

    private void ajouterLeague() throws ViewException, EntityExeption {
        League league = view.saisirNouvelleLeague();
        if (league == null) return;
        Set<Challenge> tousChallenges = model.findAllChallenges();
        if (tousChallenges.isEmpty()) {
            view.afficherMessageErreur("Aucun challenge disponible.");
        } else {
            view.afficherMessage("Ajouter des challenges à la league ? ");
            boolean continuer = view.lectureChoixBoolean();
            while (continuer) {
                Challenge challenge = view.choisirDansListe(
                        new ArrayList<>(tousChallenges),
                        Challenge::getNom
                );
                league.ajouterChallenge(challenge);
                view.afficherMessage("Challenge ajouté.");
                view.afficherMessage("Ajouter un autre challenge ?");
                continuer = view.lectureChoixBoolean();
            }
        }
        Set<Personnage> tousPersonnages = model.findAllPersonnages();
        if (tousPersonnages.isEmpty()) {
            view.afficherMessageErreur("Aucun personnage disponible.");
        } else {
            view.afficherMessage("Ajouter des personnages à la league ?");
            boolean continuer = view.lectureChoixBoolean();
            int rang = 1;
            while (continuer) {
                Personnage personnage = view.choisirDansListe(
                        new ArrayList<>(tousPersonnages),
                        Personnage::getPseudo
                );
                league.ajouterPersonnage(personnage, rang++);
                view.afficherMessage("Personnage ajouté.");
                view.afficherMessage("Ajouter un autre personnage ?");
                continuer = view.lectureChoixBoolean();
            }
        }

        model.saveLeague(league);
        view.afficherMessage("League ajoutée avec succès !");
    }

    // CAS 2 — Afficher toutes les Leagues

    private void afficherToutesLesLeagues() {
        Set<League> leagues = model.findAllLeagues();
        view.afficherToutesLesLeague(new ArrayList<>(leagues));
    }

    // CAS 3 — Afficher les Challenges d'une League

    private void afficherChallengesDuneLeague() throws ViewException {
        Set<League> leagues = model.findAllLeagues();
        if (leagues.isEmpty()) {
            view.afficherMessageErreur("Aucune league disponible.");
            return;
        }
        League league = view.choisirDansListe(
                new ArrayList<>(leagues),
                League::getNom
        );
        List<Challenge> challenges = new ArrayList<>(league.getLesChallenges());
        view.afficherLesChallenge(challenges);
    }

    // CAS 4 — Afficher les Personnages d'une League
    private void afficherPersonnagesDuneLeague() throws ViewException {
        Set<League> leagues = model.findAllLeagues();
        if (leagues.isEmpty()) {
            view.afficherMessageErreur("Aucune league disponible.");
            return;
        }
        League league = view.choisirDansListe(
                new ArrayList<>(leagues),
                League::getNom
        );
        List<Personnage> personnages = new ArrayList<>(league.getClassement().keySet());
        personnages.sort(
                java.util.Comparator.comparingInt(Personnage::getLevel)
                        .reversed()
                        .thenComparing(Personnage::getPseudo)
        );
        view.afficherLesPersonnages(personnages);
    }

    // CAS 5 — Afficher les Leagues avec leurs 3 meilleurs builds
    private void afficherLeaguesAvecMeilleursBuilds() {
        Map<League, Set<LabySpecialite>> leaguesBuilds = model.findBestBuildByLeague();
        view.afficherLesLeaguesAvecLesMeilleursSpecialite(leaguesBuilds);
    }
}