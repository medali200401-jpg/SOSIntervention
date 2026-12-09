package com.example.sosintervention.Adaptateur;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.sosintervention.Modele.Expert;
import com.example.sosintervention.R;

import java.util.ArrayList;
import java.util.Locale;

//Adapter bch ykon intermediare bin donnees w l'affichage
public class ExpertAdapter extends ArrayAdapter<Expert> {

//attributs
    private final Context contexte;
    private final ArrayList<Expert> listeSource;
    private final ArrayList<Expert> listeAffichee;
    private boolean filtreDisponibleSeulement = false;

    public ExpertAdapter(@NonNull Context context, @NonNull ArrayList<Expert> source) {
        super(context, 0, source);
        this.contexte = context;
        this.listeSource = source;
        this.listeAffichee = new ArrayList<>(source);   // cree version ml liste expert cree
    }


    public void appliquerFiltre(boolean uniquementDisponibles) {
        //t appliquer filtre disponibilté mnghir mt3awd t3ml creer ll adapteur (new ExpertAdapter)
        this.filtreDisponibleSeulement = uniquementDisponibles; // tsajl itha kn filtre true ou false
        listeAffichee.clear();// vider lister 9bal mn3awdo l'affichage bl filtre
        if (uniquementDisponibles) {
            for (Expert e : listeSource) {
                if (e.isEstDisponible()) listeAffichee.add(e);
            }
        } else {
            listeAffichee.addAll(listeSource);
        } //ajout experts disponibile itha fama filtre wele lkol (itha mafamech filtre)
        notifyDataSetChanged();   // notification ll ListView li liste tbdlt bch t3ml mise a jour fi affichage
    }

    // permet ll mainactivity bch ta9ra donnnees mn adaptateur mnghir l'accees ll attributs private
    public Expert getExpertAffiche(int position) { return listeAffichee.get(position); }// traj3 expert fi position fi nafs position fi ListeAffichee
    public int getTailleAffichee() { return listeAffichee.size(); } //trj3 nombre expert fi affichage actuel
    public boolean isFiltreDisponibleSeulement() { return filtreDisponibleSeulement; } //traj3 filtre fi actuel itha true ou false (mahoch appliquer)


    @Override
    public int getCount() { return listeAffichee.size(); }// t7added nombre lignes ll affichage


    @Nullable
    @Override
    public Expert getItem(int position) { return listeAffichee.get(position); }// traj3 expert fi position fi nafs position fi ListeAffichee


    static class VueLigne {// ta7fedh ll references mt3 vues ( bch nts3mlohm w nkhdom bihom direct
        ImageView icone;  // référence imageView
        TextView nom; //référence TextView nom
        TextView specialite; //reference TextView spécialite
        TextView tarif; //reference TextView tarif
        View pastille; //reference View pastille
    }


    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) { //yasna3 l vue mt3 ligne ml liste


        VueLigne v;
        if (convertView == null) {// ya ysna3 vue jdida wele y3awd ykhm beiha  itha kn mawjouda (else)
            convertView = LayoutInflater.from(contexte)
                    .inflate(R.layout.item_expert, parent, false);
            v = new VueLigne();
            v.icone      = convertView.findViewById(R.id.img_icone);
            v.nom        = convertView.findViewById(R.id.txt_nom);
            v.specialite = convertView.findViewById(R.id.txt_specialite);
            v.tarif      = convertView.findViewById(R.id.txt_tarif);
            v.pastille   = convertView.findViewById(R.id.vue_pastille);
            convertView.setTag(v);
        } else {
            v = (VueLigne) convertView.getTag();
        }


        Expert expert = listeAffichee.get(position);//trja3 expert afficher fi position (position)

        // remplir ligne item_expert.xml b données mt3 l'Expert : icone, nom, spécialité, tarif
        v.icone.setImageResource(expert.getIconeResId());
        v.nom.setText(expert.getNom());
        v.specialite.setText(expert.getSpecialite());
        v.tarif.setText(String.format(Locale.FRANCE, "%.0f DT/h", expert.getTarifHoraire()));

        // t afficher l pastille vert itha expert disponible ou rouge itha non disponible
        v.pastille.setBackgroundResource(
                expert.isEstDisponible() ? R.drawable.pastille_verte : R.drawable.pastille_rouge);

        // traj3 l vue l parametere mt3ha par defaut
        convertView.setBackgroundColor(Color.TRANSPARENT);
        v.tarif.setTextColor(Color.parseColor("#333333"));
        v.tarif.setPaintFlags(v.tarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));

        // itha expert non disponible w tarif >50 fond ligne twali en grais clair
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50.0) {
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0"));   // gris clair
            v.tarif.setTextColor(Color.RED);                                // rouge
            v.tarif.setPaintFlags(v.tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG); // barré
        }

        return convertView;// tb3th vue ligne  l listeview ysirlha affichage
    }
}