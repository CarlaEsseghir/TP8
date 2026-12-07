package champollion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Salle {
    private String intitule;
    private int capacite ;
    private final List<Intervention> occupations = new ArrayList<>();

    public Salle(String intitule, int capacite) {
        if (intitule == null || intitule.isBlank()) {
            throw new IllegalArgumentException("L'intitulé de la salle est obligatoire");
        }
        if (capacite < 0) {
            throw new IllegalArgumentException("La capacité d'une salle ne peut pas être négative");
        }
        this.intitule = intitule;
        this.capacite = capacite;
    }

    public String getIntitule() {
        return intitule;
    }

    public int getCapacite() {
        return capacite;
    }

    public List<Intervention> getOccupations() {
        return Collections.unmodifiableList(occupations);
    }

    void ajouterOccupation(Intervention intervention) {
        if (intervention != null && !occupations.contains(intervention)) {
            occupations.add(intervention);
        }
    }
}