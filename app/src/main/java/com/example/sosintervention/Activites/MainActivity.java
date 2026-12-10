package com.example.sosintervention.Activites;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sosintervention.Adaptateur.ExpertAdapter;
import com.example.sosintervention.Donnees.BanqueExperts;
import com.example.sosintervention.Modele.Expert;
import com.example.sosintervention.R;

import java.util.ArrayList;



public class MainActivity extends AppCompatActivity {

    // ML  mohamed ali labbaoui
    public static final String ML_EXPERT_NOM        = "ML_EXPERT_NOM";
    public static final String ML_EXPERT_SPECIALITE = "ML_EXPERT_SPECIALITE";
    public static final String ML_EXPERT_TARIF      = "ML_EXPERT_TARIF";
    public static final String ML_EXPERT_TELEPHONE  = "ML_EXPERT_TELEPHONE";
    public static final String ML_EXPERT_EMAIL      = "ML_EXPERT_EMAIL";
    public static final String ML_EXPERT_LATITUDE   = "ML_EXPERT_LATITUDE";
    public static final String ML_EXPERT_LONGITUDE  = "ML_EXPERT_LONGITUDE";
    public static final String ML_EXPERT_DISPONIBLE = "ML_EXPERT_DISPONIBLE";
    public static final String ML_EXPERT_ICONE      = "ML_EXPERT_ICONE";
    public static final String ML_EXPERT_POSITION   = "ML_EXPERT_POSITION";
    public static final String ML_EXPERT_TOTAL      = "ML_EXPERT_TOTAL";


    //ya7fdho l references ll elements mt3 interface (checkboc, listview) w l adapteur bch ytkhdm bihom fi plusieurs methodes
    private ExpertAdapter adaptateur;
    private CheckBox chkDisponibles;
    private ListView listeExperts;

    // on create
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // t3ml lier bin element java w layout xml
        chkDisponibles = findViewById(R.id.chk_disponibles);
        listeExperts   = findViewById(R.id.liste_experts);

        // charger les données
        ArrayList<Expert> experts = BanqueExperts.chargerExperts();

        // creation adapter awl marra khw
        adaptateur = new ExpertAdapter(this, experts);
        listeExperts.setAdapter(adaptateur);

        // t appliquer filtre 3la nafs l adapter mnghir mt3awd new adapter
        chkDisponibles.setOnCheckedChangeListener((bouton, estCoche) ->
                adaptateur.appliquerFiltre(estCoche));

        // detecter l clic mt3 utilsateur 3l ligne w t executer l code  thz ll detailactivity
        listeExperts.setOnItemClickListener((parent, vue, position, id) -> {
            //recuper l expert selon ligne li cica 3liha l utilisateur w ttst3ml l position li tekhthha mn listeview
            Expert e = adaptateur.getExpertAffiche(position);

            // cree intent
            Intent intention = new Intent(MainActivity.this, DetailActivity.class);

            // transmettre donnees expert w position, total
            intention.putExtra(ML_EXPERT_NOM,        e.getNom());
            intention.putExtra(ML_EXPERT_SPECIALITE, e.getSpecialite());
            intention.putExtra(ML_EXPERT_TARIF,      e.getTarifHoraire());
            intention.putExtra(ML_EXPERT_TELEPHONE,  e.getTelephone());
            intention.putExtra(ML_EXPERT_EMAIL,      e.getEmail());
            intention.putExtra(ML_EXPERT_LATITUDE,   e.getLatitude());
            intention.putExtra(ML_EXPERT_LONGITUDE,  e.getLongitude());
            intention.putExtra(ML_EXPERT_DISPONIBLE, e.isEstDisponible());
            intention.putExtra(ML_EXPERT_ICONE,      e.getIconeResId());
            intention.putExtra(ML_EXPERT_POSITION,   position + 1); // commence par 1
            intention.putExtra(ML_EXPERT_TOTAL,      adaptateur.getTailleAffichee());

            // ouvrir detail activity w tb3thlha l intent li fiha informations l expert
            startActivity(intention);
        });
    }
}