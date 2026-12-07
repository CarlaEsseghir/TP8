package champollion;

public class ServicePrevu {
    private int volumeCM;
    private int volumeTD;
    private int volumeTP;
    private final UE ue;
    private final Enseignant enseignant;

    public ServicePrevu(UE ue, Enseignant enseignant, int volumeCM, int volumeTD, int volumeTP) {
        if (ue == null || enseignant == null) {
            throw new IllegalArgumentException("L'UE et l'enseignant sont obligatoires");
        }
        if (volumeCM < 0 || volumeTD < 0 || volumeTP < 0) {
            throw new IllegalArgumentException("Les volumes horaires ne peuvent pas être négatifs");
        }
        this.ue = ue;
        this.enseignant = enseignant;
        this.volumeCM = volumeCM;
        this.volumeTD = volumeTD;
        this.volumeTP = volumeTP;
    }

    public int getVolumeCM() {
        return volumeCM;
    }

    public int getVolumeTD() {
        return volumeTD;
    }

    public int getVolumeTP() {
        return volumeTP;
    }

    public UE getUe() {
        return ue;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void ajouterVolumes(int cm, int td, int tp) {
        if (cm < 0 || td < 0 || tp < 0) {
            throw new IllegalArgumentException("Les volumes horaires ne peuvent pas être négatifs");
        }
        this.volumeCM += cm;
        this.volumeTD += td;
        this.volumeTP += tp;
    }

    public int getVolumePourType(TypeIntervention type) {
		if (type == TypeIntervention.CM){
			return volumeCM;
		}
		if (type == TypeIntervention.TD){
			return volumeTD;
		}
		if (type == TypeIntervention.TP){
			return volumeTP;
		}
		return 0;
        
    }

    public double equivalentTD() {
        return volumeCM * 1.5 + volumeTD * 1.0 + volumeTP * 0.75;
    }
}