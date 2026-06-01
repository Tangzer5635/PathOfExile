package models.entities;

import models.exception.EntityExeption;

import java.time.LocalDate;
import java.util.*;

public class League extends AbstractEntity {
    private Map<Personnage, Integer> classement;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Set<Challenge> lesChallenges;
    private String nom;

    public String getNom() {
        return nom;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        League league = (League) o;
        return Objects.equals(nom, league.nom);
    }

    public Set<Challenge> getLesChallenges() {
        return Collections.unmodifiableSet(lesChallenges);
    }

    public void setNom(String nom) throws EntityExeption {
        if (nom == null || nom.length() < 5) {
            throw new EntityExeption("Le nom doit avoir au minimum 5 caractères");
        }
        this.nom = nom;
    }

    public void ajouterChallenge(Challenge challenge) throws EntityExeption {
        if (challenge == null) {
            throw new EntityExeption("Le challenge ne peut pas être null");
        }
        lesChallenges.add(challenge);
    }

    public boolean estValide() {
        if (lesChallenges.size() < 10) {
            return false;
        }
        int totalPoints = lesChallenges.stream()
                .mapToInt(Challenge::getRewardPoints)
                .sum();
        return totalPoints >= 50;
    }

    public void ajouterPersonnage(Personnage personnage, int rang) throws EntityExeption {
        if (personnage == null) {
            throw new EntityExeption("Le personnage ne peut pas être null");
        }
        classement.put(personnage, rang);
    }

    @Override
    public String toString() {
        return "League{" +
                "classement=" + classement +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                ", lesChallenges=" + lesChallenges +
                ", nom='" + nom + '\'' +
                '}';
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public Map<Personnage, Integer> getClassement() {
        return Collections.unmodifiableMap(classement);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nom);
    }

    public void setDateDebut(LocalDate dateDebut) throws EntityExeption {
        if (dateDebut == null) {
            throw new EntityExeption("La date de début est obligatoire");
        }
        this.dateDebut = dateDebut;
    }

    protected League(String nom, LocalDate dateDebut, LocalDate dateFin) throws EntityExeption {
        this.lesChallenges = new TreeSet<>(Comparator.comparingInt(Challenge::getRewardPoints));
        this.classement = new LinkedHashMap<>();
        setNom(nom);
        setDateDebut(dateDebut);
        setDateFin(dateFin);
    }
}