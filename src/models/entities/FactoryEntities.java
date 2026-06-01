package models.entities;

import models.exception.EntityExeption;
import models.references.LabySpecialite;

import java.time.LocalDate;

public final class FactoryEntities {

    private FactoryEntities(){}

    public static Challenge fabriquerChallenge(String nom, String desc, int rewardPoints)
            throws EntityExeption {
        return new Challenge(nom, desc, rewardPoints);
    }

    public static League fabriquerLeague(String nom, LocalDate dateDebut, LocalDate dateFin)
            throws EntityExeption {
        return new League(nom, dateDebut, dateFin);
    }

    public static Personnage fabriquerPersonnage(String nom, LabySpecialite build, int niveau)
            throws EntityExeption {
        return new Personnage(niveau, build, nom);
    }
}