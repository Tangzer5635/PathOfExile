package models.entities;

import models.exception.EntityExeption;
import models.references.LabySpecialite;

import java.util.Objects;

public class Personnage extends AbstractEntity {

    private int level;
    private LabySpecialite build;
    private String pseudo;

    public void setPseudo(String pseudo) throws EntityExeption {
        if (pseudo == null || pseudo.isBlank()) {
            throw new EntityExeption("Le pseudo est obligatoire");
        }
        this.pseudo = pseudo;
    }

    public String getPseudo() {
        return pseudo;
    }

    public void setLevel(int level) throws EntityExeption {
        if (level < 1 || level > 100) {
            throw new EntityExeption("le level du personnage doit être entre : 1 et 100");
        }
        this.level = level;
    }

    public int getLevel() {
        return level;
    }

    public void setBuild(LabySpecialite build) {
        this.build = build;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Personnage that = (Personnage) o;
        return Objects.equals(pseudo, that.pseudo);
    }

    public LabySpecialite getBuild() {
        return build;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(pseudo);
    }

    @Override
    public String toString() {
        return "Personnage{" +
                "level=" + level +
                ", build=" + build +
                ", pseudo='" + pseudo + '\'' +
                '}';
    }

    protected Personnage(int level, LabySpecialite build, String pseudo) throws EntityExeption {
        setLevel(level);
        setBuild(build);
        setPseudo(pseudo);
    }
}