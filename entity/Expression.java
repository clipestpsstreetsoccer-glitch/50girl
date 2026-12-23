package com.venice.girls.entity;

public enum Expression {
    NEUTRAL("neutral", 0),
    BLUSH("blush", 60),
    PANT("pant", 100),
    MOAN("moan", 40),
    CRIED("cried", 120),
    LUNATIC("lunatic", 80);

    public final String suffix;
    public final int duration;

    Expression(String s, int d) { suffix = s; duration = d; }
}
