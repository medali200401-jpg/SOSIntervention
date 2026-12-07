package com.example.sosintervention.Donnees;

import com.example.sosintervention.Modele.Expert;
import com.example.sosintervention.R;

import java.util.ArrayList;

// creation 12 experts variés

public class BanqueExperts {
    // chargerExperts methode static 3ana l acces liha mn ay class fl projet bch njmo nkhmdo bl liste experts crées
    public static ArrayList<Expert> chargerExperts() {
        //liste type mt3ha expert bch ytzed fiha experts
        ArrayList<Expert> liste = new ArrayList<>();

        //1 expert Plombier + R.drawable.ic_plombier + disponible
        liste.add(new Expert("Ahmed Ben Salah",
                "Plombier",
                45.0,
                "22199580",
                "ahmedbensalah@gmail.com",
                36.8065, 10.1815,
                true,
                R.drawable.ic_plombier));

        //2 expert Serrurier +R.drawable.ic_serrurier + mahoch disponible
        liste.add(new Expert(
                "Sami Trabelsi",
                "Serrurier",
                60.0,
                "21220560",
                "samitrabelsi@gmail.com",
                36.7990, 10.1700,
                false,
                R.drawable.ic_serrurier));

        //3  expert Réparateur Telecom + R.drawable.ic_telecom + mahoch disponible
        liste.add(new Expert(
                "Mohamed Korbi",
                "Réparateur Telecom",
                70.0,
                "26230593",
                "mohamedkorbi@gmail.com",
                36.8500, 10.2000,
                false,
                R.drawable.ic_telecom));

        //4 expert Réparateur machine à café  + R.drawable.ic_cafe + disponible
        liste.add(new Expert(
                "Yassine Gharbi",
                "Réparateur machine à café",
                35.0,
                "21210654",
                "yassinegharbi@gmail.com",
                36.8100, 10.1500,
                true,
                R.drawable.ic_cafe));

        //5 expert Électricien + R.drawable.ic_electricien + disponible
        liste.add(new Expert(
                "Hatem Jaziri",
                "Électricien",
                55.0,
                "22280666",
                "hatemjaziri@gmail.com",
                36.7900, 10.1900,
                true,
                R.drawable.ic_electricien));

        //6 expert Plombier +R.drawable.ic_plombier + mahoch disponible
        liste.add(new Expert(
                "Nabil Chaabane",
                "Plombier",
                80.0,
                "25216980",
                "nabilchaabane@gmail.com",
                36.8200, 10.1700,
                false,
                R.drawable.ic_plombier));

        //7 expert Serrurier + R.drawable.ic_serrurier + disponible
        liste.add(new Expert(
                "Ridha Mansouri",
                "Serrurier",
                40.0,
                "28210380",
                "ridhamansouri@gmail.tn",
                36.7700, 10.2200,
                true,
                R.drawable.ic_serrurier));

        //8 expert Réparateur Telecom + R.drawable.ic_telecom + mahoch disponible
        liste.add(new Expert(
                "Fethi Bouazizi",
                "Réparateur Telecom",
                90.0,
                "21600000008",
                "fethibouazizi@gmail.com",
                36.8300, 10.2100,
                false,
                R.drawable.ic_telecom));

        //9 expert Électricien + R.drawable.ic_electricien + disponible
        liste.add(new Expert(
                "Anis Belhaj",
                "Électricien",
                30.0,
                "22155669",
                "anisbelhaj@gmail.tn",
                36.7500, 10.2500,
                true,
                R.drawable.ic_electricien));

        //10 expert Réparateur machine à café + R.drawable.ic_cafe + mahoch disponible
        liste.add(new Expert(
                "Walid Ferchichi",
                "Réparateur machine à café",
                65.0,
                "25666133",
                "walidferchichi@gmail.tn",
                36.8600, 10.1300,
                false,
                R.drawable.ic_cafe));

        //11 expert Plombier + R.drawable.ic_plombier + disponible
        liste.add(new Expert(
                "Slim Khelifi",
                "Plombier",
                50.0,
                "28216551",
                "slimkhelifi@gmail.com",
                36.8800, 10.1800,
                true,
                R.drawable.ic_plombier));

        //12 expert Serrurier +  R.drawable.ic_serrurier + mahoch disponible
        liste.add(new Expert(
                "Bilel Ayari",
                "Serrurier",
                75.0,
                "28995969",
                "bilelayari@gmail.com",
                36.7400, 10.1200,
                false,
                R.drawable.ic_serrurier));

        return liste;  //traj3 liste experts
    }
}