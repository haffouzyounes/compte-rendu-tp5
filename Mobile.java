package TP5;
public class Mobile extends AppareilInformatique {
	private double appareilPhotoArriere;
    private double appareilPhotoFrontal;
    private int nbSim;
    private long capaciteBatterie;
    public Mobile(int id, String nom, double prix,double resolutionEcran, String processeur,long ram, SystemeExploitation systemeExploitation,double appareilPhotoArriere,double appareilPhotoFrontal,int nbSim, long capaciteBatterie) {
        super(id, nom, prix,resolutionEcran, processeur, ram,systemeExploitation);
        this.appareilPhotoArriere = appareilPhotoArriere;
        this.appareilPhotoFrontal = appareilPhotoFrontal;
        this.nbSim = nbSim;
        this.capaciteBatterie = capaciteBatterie;
    }
    @Override
    public int garantirAppareil() {
        if (getPrix() > 1000) {
            return 2;
        } else {
            return 1;
        }
    }
}
