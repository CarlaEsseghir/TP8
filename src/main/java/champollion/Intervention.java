package champollion;

import java.util.Date;
public class Intervention {
    private final Date debut;
    private final int duree;
    private boolean annulee = false;
    private final int heureDebut;
    private final Salle lieu;
    private final UE matiere;
    private final TypeIntervention type;
    private final Enseignant intervenant;

    public Intervention(Date debut, int duree, int heureDebut, Salle lieu, UE matiere, TypeIntervention type, Enseignant intervenant) {
        if (duree <= 0) {
            throw new IllegalArgumentException("La durée d'une intervention doit être strictement positive");}
        if (matiere == null || type == null || intervenant == null) {
            throw new IllegalArgumentException("La matière, le type et l'intervenant sont obligatoires");}
        this.debut = debut ;
        this.duree = duree;
        this.heureDebut = heureDebut;
        this.lieu = lieu;
        this.matiere = matiere;
        this.type = type;
        this.intervenant = intervenant;
    }

    public Date getDebut() {
        return this.debut;
    }

    public int getDuree() {
        return duree;
    }

    public boolean isAnnulee() {
        return annulee;
    }

    public void setAnnulee(boolean annulee) {
        this.annulee = annulee;
    }

    public int getHeureDebut() {
        return heureDebut;
    }

    public Salle getLieu() {
        return lieu;
    }

    public UE getMatiere() {
        return matiere;
    }

    public TypeIntervention getType() {
        return type;
    }

    public Enseignant getIntervenant() {
        return intervenant;
    }
}