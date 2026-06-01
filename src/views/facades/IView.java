package views.facades;

import models.entities.AbstractEntity;
import models.entities.Challenge;
import models.entities.League;
import models.entities.Personnage;
import models.exception.ViewException;
import models.references.LabySpecialite;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public interface IView {


    void afficherMenuEncadreAvecRetour(List<String> menu, String titre);
    void afficherMenuSimpleAvecRetour(List<String> choix, String nomElement);

    int saisirChoixMenuAvecSortie(int tailleMenu);
    <T extends Enum<T>> T choisirEnum(Class<T> monEnum, Function<T, String> affichable) throws ViewException;
    <T extends AbstractEntity> T choisirDansListe(List<T> maListe, Function<T, String> affichable) throws ViewException;

    String entrerNom();

    Challenge choisirChallenge();

    void afficherMessageErreur(String message);

    void afficherMessage(String message);

    void afficherToutesLesLeague(List<League> leagues);

    boolean lectureChoixBoolean();

    Personnage choisirPersonnage();

    League choisirLeague();

    void afficherLesLeaguesAvecLesMeilleursSpecialite(Map<League, Set<LabySpecialite>> leaguesBuilds);

    void afficherLesChallenge(List<Challenge> challenges);

    League saisirNouvelleLeague();

    void afficherMenuPrincipal(List<String> menu, String titre);

    void afficherLesPersonnages(List<Personnage> personnages);

    int lectureChoixInt(int min, int max);
}
