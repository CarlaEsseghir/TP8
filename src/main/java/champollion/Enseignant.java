package champollion;

import java.util.ArrayList;
import java.util.List;

/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son
 * adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {
    private final List<ServicePrevu> enseignements = new ArrayList<>();
    private final List<Intervention> interventionsPlanifiees = new ArrayList<>();

    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant en "heures
     * équivalent TD" Pour le calcul : 1 heure
     * de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h
     * "équivalent TD" 1 heure de TP vaut 0,75h
     * "équivalent TD"
     *
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant,
     *         arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevues() {
        double total = 0.0;
        for (ServicePrevu sp : enseignements) {
            total += sp.equivalentTD();
        }
        return (int) Math.round(total);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant dans l'UE
     * spécifiée en "heures équivalent TD" Pour
     * le calcul : 1 heure de cours magistral vaut 1,5 h "équivalent TD" 1 heure de
     * TD vaut 1h "équivalent TD" 1 heure
     * de TP vaut 0,75h "équivalent TD"
     *
     * @param ue l'UE concernée
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant,
     *         arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevuesPourUE(UE ue) {
        if (ue == null) {
            return 0;
        }
        double resultat = 0.0;
        for (ServicePrevu sp : enseignements) {
            if (ue.equals(sp.getUe())) {
                resultat += sp.getVolumeCM() * 1.5
                        + sp.getVolumeTD() * 1.0
                        + sp.getVolumeTP() * 0.75;
            }
        }
        return (int) Math.round(resultat);
    }

    /**
     * Ajoute un enseignement au service prévu pour cet enseignant
     *
     * @param ue       l'UE concernée
     * @param volumeCM le volume d'heures de cours magistral
     * @param volumeTD le volume d'heures de TD
     * @param volumeTP le volume d'heures de TP
     */
    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        if (ue == null) {
            throw new IllegalArgumentException("L'UE ne peut pas être nulle");
        }
        if (volumeCM < 0 || volumeTD < 0 || volumeTP < 0) {
            throw new IllegalArgumentException("Les volumes horaires ne peuvent pas être négatifs");
        }

        for (ServicePrevu sp : enseignements) {
            if (sp.getUe().equals(ue)) {
                sp.ajouterVolumes(volumeCM, volumeTD, volumeTP);
                return;
            }
        }

        enseignements.add(new ServicePrevu(ue, this, volumeCM, volumeTD, volumeTP));
    }

    public int resteAPlanifier(UE ue, TypeIntervention type) {
        if (ue == null || type == null) {
            return 0;
        }

        int prevu = 0;
        for (ServicePrevu sp : enseignements) {
            if (ue.equals(sp.getUe())) {
                prevu += switch (type) {
                    case CM -> sp.getVolumeCM();
                    case TD -> sp.getVolumeTD();
                    case TP -> sp.getVolumeTP();
                };
            }
        }

        int planifie = 0;
        for (Intervention inter : interventionsPlanifiees) {
            if (!inter.isAnnulee() && ue.equals(inter.getMatiere()) && type == inter.getType()) {
                planifie += inter.getDuree();
            }
        }

        return prevu - planifie;
    }

    public boolean enSousService (){
        return heuresPrevues() <192 ;
    }

    public void ajouteIntervention(Intervention inter) {
        if (inter == null) {
            throw new IllegalArgumentException("L'intervention ne peut pas être nulle");
        }
        if (inter.getDuree() > resteAPlanifier(inter.getMatiere(), inter.getType())){
            throw new IllegalStateException("volume horaire dépassé");
        }
        interventionsPlanifiees.add(inter);

}


}