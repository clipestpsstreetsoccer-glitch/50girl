package com.venice.girls.data;

import com.venice.girls.entity.Expression;

/**
 * Tudo que define uma menina. Textura e geo sao derivados do id.
 * slutLevel: 0 = timida ... 3 = te agarra sozinha.
 */
public record GirlProfile(
    int id,
    String name,
    Personality personality,
    SpawnRule rule,
    int slutLevel,
    int eggColor1,
    int eggColor2
) {
    public String key()      { return String.format("girl_%02d", id); }
    public String geo()      { return "geo/girl_base.geo.json"; }
    public String texture(Expression e) { return "textures/entity/" + key() + "_" + e.suffix + ".png"; }
}