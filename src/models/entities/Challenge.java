package models.entities;

import models.exception.EntityExeption;
import java.util.Objects;

public class Challenge extends AbstractEntity {
    private String nom;
    private int rewardPoints;
    private String desc;

    public int getRewardPoints() {
        return rewardPoints;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Challenge challenge = (Challenge) o;
        return Objects.equals(nom, challenge.nom);
    }

    @Override
    public String toString() {
        return "Challenge{" +
                "nom='" + nom + '\'' +
                ", rewardPoints=" + rewardPoints +
                ", desc='" + desc + '\'' +
                '}';
    }

    public int compareTo(Challenge o) {
        return this.nom.compareTo(o.nom);
    }

    public void setNom(String nom) throws EntityExeption {
        if (nom == null || nom.isBlank()) {
            throw new EntityExeption("Le nom du challenge est obligatoire");
        }
        this.nom = nom;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nom);
    }

    public void setRewardPoints(int rewardPoints) throws EntityExeption {
        if (rewardPoints <= 0) {
            throw new EntityExeption("Les points de récompense doivent être positifs");
        }
        this.rewardPoints = rewardPoints;
    }

    public String getNom() {
        return nom;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    protected Challenge(String nom, String desc, int rewardPoints) throws EntityExeption {
        setNom(nom);
        setDesc(desc);
        setRewardPoints(rewardPoints);
    }
}