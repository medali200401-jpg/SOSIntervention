package com.example.sosintervention.Modele;

public class Expert  {
    //definir attributs
    private String nom;
    private String specialite;
    private double tarifHoraire;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean estDisponible;
    private int iconeResId;

    // Constructeur
    public Expert(String nom, String specialite, double tarifHoraire,
                  String telephone, String email,
                  double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    //getters traj3 valeurs les attributs prives w nwliw  nkhdmo bihom mn autres classes
    public String getNom()            { return nom; }
    public String getSpecialite()     { return specialite; }
    public double getTarifHoraire()   { return tarifHoraire; }
    public String getTelephone()      { return telephone; }
    public String getEmail()          { return email; }
    public double getLatitude()       { return latitude; }
    public double getLongitude()      { return longitude; }
    public boolean isEstDisponible()  { return estDisponible; }
    public int getIconeResId()        { return iconeResId; }

    //setters
    public void setNom(String nom) { this.nom = nom; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
    public void setTarifHoraire(double tarifHoraire) { this.tarifHoraire = tarifHoraire; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public void setEmail(String email) { this.email = email; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public void setEstDisponible(boolean estDisponible) { this.estDisponible = estDisponible; }
    public void setIconeResId(int iconeResId) { this.iconeResId = iconeResId; }

    //affichage nom-specialte-tarifHoraire mt3 l'expert
    @Override
    public String toString() {
        return nom + " - " + specialite + " - " + tarifHoraire + " DT/h";
    }


}
