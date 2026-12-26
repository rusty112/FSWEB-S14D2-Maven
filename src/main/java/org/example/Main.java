package org.example;

import org.example.model.*;
import org.example.model.enums.LampType;
import org.example.model.enums.PaintColor;

public class Main {
    public static void main(String[] args) {
        Bedroom bedroom = new Bedroom("Yatak Odası",
                new Wall("North"), new Wall("South"), new Wall("East"), new Wall("West"),
                new Ceiling(3, PaintColor.WHITE),
                new Bed("Modern", 4, 1, 2, 1),
                new Lamp(LampType.NEON, false, 75),
                new Wardrobe(2, 3, 80.5),
                new Carpet(3, 5, PaintColor.GREEN));

        bedroom.getWall1().create();
        bedroom.getCeiling().create();
        bedroom.getCarpet().lying();
        bedroom.getWardrobe().add();
        bedroom.getBed().make();
        bedroom.getLamp().turnOn();
        System.out.println(bedroom.getName() + " lamba tipi: " + bedroom.getLamp().getStyle());
    }
}
