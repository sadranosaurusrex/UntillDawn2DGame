package com.UntillDawn.Models.Enums;

public enum HeroType {
    Diamond("images/heroes/Diamond.PNG", "Diamond"),
    Scarlett("images/heroes/Scarlett.png", "Scarlett"),
    Shana("images/heroes/Shana.PNG", "Shana");

    private final String texturePath;
    private final String name;

    HeroType(String texturePath, String name) {
        this.texturePath = texturePath;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getTexturePath() {
        return texturePath;
    }

    public static HeroType getRandomType() {
        HeroType[] values = values();
        return values[(int) (Math.random() * values.length)];
    }
}
