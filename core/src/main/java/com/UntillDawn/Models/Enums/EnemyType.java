package com.UntillDawn.Models.Enums;

public enum EnemyType {
    LAMPREY("images/enemies/Lamprey.PNG", "Lamprey"),
    LURKER("images/enemies/Lurker.PNG", "Lurker"),
    SPLODER("images/enemies/Sploder.PNG", "Sploder");

    private final String texturePath;
    private final String name;

    EnemyType(String texturePath, String name) {
        this.texturePath = texturePath;
        this.name = name;
    }

    public String getTexturePath() {
        return texturePath;
    }

    public static EnemyType getRandomType() {
        EnemyType[] values = values();
        return values[(int) (Math.random() * values.length)];
    }
}
