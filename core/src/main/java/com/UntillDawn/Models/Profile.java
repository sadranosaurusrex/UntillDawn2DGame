package com.UntillDawn.Models;

import com.UntillDawn.Models.Enums.HeroType;

public class Profile {
    public String username;
    public String password;
    public String securityWord;
    public String heroName;
    public String heroTexture;
    public int score = 0;
    public int kills = 0;
    public float survivalTime = 0f;

    // Required no-arg constructor for libGDX Json
    public Profile() {
    }

    public Profile(String username, String password, String securityWord, HeroType heroType) {
        this.username = username;
        this.password = password;
        this.securityWord = securityWord;
        this.heroName = heroType.name();
        this.heroTexture = heroType.getTexturePath();
    }
}
