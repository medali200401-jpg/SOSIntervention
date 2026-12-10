package com.example.sosintervention.Activites;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sosintervention.R;


public class DetailActivity extends AppCompatActivity {

    // signature
    private static final String SIGNATURE = "\n\n Mohamed Ali Labbaoui";

    //stocker ll attributs li mn MainActivity
    private String nomExpert, specialite, telephone, email;
    private double latitude, longitude;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);//afficher activity_detail.xml


        //tekhth l valeurs li b3thhom MainActivity fi putextra bch yt3ml affaichage w bch yt3ml utilisation mt3hom fi actions (appeler,localiser,devis)
        Intent donnees = getIntent();
        nomExpert   = donnees.getStringExtra(MainActivity.ML_EXPERT_NOM);
        specialite  = donnees.getStringExtra(MainActivity.ML_EXPERT_SPECIALITE);
        telephone   = donnees.getStringExtra(MainActivity.ML_EXPERT_TELEPHONE);
        email       = donnees.getStringExtra(MainActivity.ML_EXPERT_EMAIL);
        latitude    = donnees.getDoubleExtra(MainActivity.ML_EXPERT_LATITUDE, 0);
        longitude   = donnees.getDoubleExtra(MainActivity.ML_EXPERT_LONGITUDE, 0);
        double tarif = donnees.getDoubleExtra(MainActivity.ML_EXPERT_TARIF, 0);
        boolean dispo = donnees.getBooleanExtra(MainActivity.ML_EXPERT_DISPONIBLE, false);
        int icone    = donnees.getIntExtra(MainActivity.ML_EXPERT_ICONE, R.drawable.ic_plombier);
        int position = donnees.getIntExtra(MainActivity.ML_EXPERT_POSITION, 0);
        int total    = donnees.getIntExtra(MainActivity.ML_EXPERT_TOTAL, 0);

        // remplir kol vue fi activity_detail.xml bl données récupérées mn intent, w l'affichage profil l'expert.
        ((ImageView) findViewById(R.id.detail_icone)).setImageResource(icone);
        ((TextView) findViewById(R.id.detail_rang))
                .setText(getString(R.string.format_rang, position, total));
        ((TextView) findViewById(R.id.detail_nom)).setText(nomExpert);
        ((TextView) findViewById(R.id.detail_specialite)).setText(specialite);
        ((TextView) findViewById(R.id.detail_tarif))
                .setText(getString(R.string.format_tarif, (int) tarif));
        ((TextView) findViewById(R.id.detail_tel))
                .setText(getString(R.string.format_tel, telephone));
        ((TextView) findViewById(R.id.detail_email))
                .setText(getString(R.string.format_email, email));
        ((TextView) findViewById(R.id.detail_gps))
                .setText(getString(R.string.format_gps, latitude, longitude));
        ((TextView) findViewById(R.id.detail_dispo))
                .setText(dispo ? R.string.disponible : R.string.indisponible);

        // tarbt kol btn fi layout bl action (appeler, localiser, devis)
        Button btnAppeler   = findViewById(R.id.btn_appeler);
        Button btnLocaliser = findViewById(R.id.btn_localiser);
        Button btnDevis     = findViewById(R.id.btn_devis);

        btnAppeler.setOnClickListener(v -> actionAppeler());
        btnLocaliser.setOnClickListener(v -> actionLocaliser());
        btnDevis.setOnClickListener(v -> actionDemanderDevis());
    }

    // ouvrir application telephonique m3a numero l expert ba3d ma t verifier li fama application telephonique
    private void actionAppeler() {
        Intent intention = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
        verifierEtLancer(intention, R.string.erreur_pas_appel);
    }

    // ouvrir cartographie fi l cordonnees gps mt3 l expert
    private void actionLocaliser() {
        Uri uri = Uri.parse("geo:" + latitude + "," + longitude
                + "?q=" + latitude + "," + longitude
                + "(" + Uri.encode(nomExpert) + ")");
        Intent intention = new Intent(Intent.ACTION_VIEW, uri);
        verifierEtLancer(intention, R.string.erreur_pas_carte);
    }

    // ouvrir application email bl email mt3 expert, w nl message li bch nb3thoh, ith app email mafamech, nt3adw SMS
    private void actionDemanderDevis() {
        String sujet = "Demande de devis - " + specialite;
        String corps = "Bonjour " + nomExpert + ",\n\n"
                + "Je souhaiterais obtenir un devis pour une intervention de type « "
                + specialite + " ».\n"
                + "Merci de me recontacter au plus vite.\n"
                + SIGNATURE; //message

        //cree intent bch todkhl llapp email
        Intent intention = new Intent(Intent.ACTION_SENDTO);
        intention.setData(Uri.parse("mailto:" + email));
        intention.putExtra(Intent.EXTRA_SUBJECT, sujet);
        intention.putExtra(Intent.EXTRA_TEXT, corps);

    //itha mafamech app email net3daw sms
        if (intention.resolveActivity(getPackageManager()) == null) {
            intention = new Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:" + telephone));
            intention.putExtra("sms_body", corps);
        }

        verifierEtLancer(intention, R.string.erreur_pas_messagerie);
    }

    //t verifer fama app wele (email, ou sms) itha mafama 7ata app t afficher erreur
    private void verifierEtLancer(Intent intention, int messageErreur) {
        if (intention.resolveActivity(getPackageManager()) != null) {
            startActivity(intention);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}