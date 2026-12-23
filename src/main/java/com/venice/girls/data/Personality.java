package com.venice.girls.data;

/** Traços que modulam expressão, gemido e iniciativa. */
public enum Personality {
    SHY(0.2f, 1.15f), FLIRTY(0.8f, 1.05f), GOTH(0.5f, 0.90f),
    BRAT(0.7f, 1.10f), TSUNDERE(0.4f, 1.20f), CLINGY(0.9f, 1.00f),
    DOM(0.85f, 0.95f), SUBMISSIVE(0.6f, 1.30f), LAZY(0.3f, 1.00f), WILD(0.95f, 1.15f);

    public final float initiative; // chance de ela tomar a frente
    public final float moanPitch;   // multiplicador de tom

    Personality(float initiative, float moanPitch) {
        this.initiative = initiative;
        this.moanPitch = moanPitch;
    }
}
