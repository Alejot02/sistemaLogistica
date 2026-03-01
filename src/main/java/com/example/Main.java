package com.example;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        CamionDeReparto camion = new CamionDeReparto("SQIUESEDD", 100, 65, true);
        BuqueCarga buque = new BuqueCarga("ISISJSJDH", 300, 100, 50);

        camion.setCombustible(-20);
        buque.setCombustible(-20);
        System.out.println(camion.getCombustible());
        System.out.println(buque.getCombustible());

        ArrayList<Transporte> transportes = new ArrayList<>();

        transportes.add(new CamionDeReparto("CAM-01", 100, 5000, true));
        transportes.add(new CamionDeReparto("CAM-02", 80, 6000, false));
        transportes.add(new CamionDeReparto("CAM-03", 60, 7000, true));

        for (int i = 0; i < transportes.size(); i++) {
            transportes.get(i).viajar(100);
        }
    }
}