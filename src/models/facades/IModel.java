package models.facades;

import models.entities.Challenge;
import models.entities.League;
import models.entities.Personnage;
import models.references.LabySpecialite;

import java.util.Map;
import java.util.Set;

public interface IModel {
    Challenge findBestChallenge();

    void saveLeague(League l);

    Set<Personnage> findAllPersonnages();

    void saveChallenge(Challenge challenge);

    void init();

    Set<LabySpecialite> findTopThreeBestBuild(League league);

    Set<Challenge> findAllChallenges();

    Map<League, Long> findRewardPointsByLeague();

    void savePersonnage(Personnage p);

    Map<League, Set<LabySpecialite>> findBestBuildByLeague();

    Set<League> findAllLeagues();

}
