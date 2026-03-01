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

        transportes.add(camion);
        transportes.add(buque);


        for (int i = 0; i < transportes.size(); i++) {
            transportes.get(i).viajar(100);
        }
    }
}