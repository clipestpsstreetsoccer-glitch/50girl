package com.venice.girls.data;

import java.util.List;

public final class GirlRegistry {
    public static final List<GirlProfile> ALL = List.of(
        /* 01 Jenny  */ new GirlProfile(1,  "Jenny",    Personality.CLINGY,     SpawnRule.RARE,    2, 0xB5533A, 0xFFFFFF),
        /* 02 Mia    */ new GirlProfile(2,  "Mia",      Personality.GOTH,       SpawnRule.CAVE,    1, 0x2B1B3A, 0xB57EDC),
        /* 03 Luana  */ new GirlProfile(3,  "Luana",    Personality.WILD,       SpawnRule.DAY,     2, 0xF2C14E, 0x3B6EA5),
        /* 04 Kaori  */ new GirlProfile(4,  "Kaori",    Personality.BRAT,       SpawnRule.NIGHT,   2, 0xFF3FA4, 0x22D3EE),
        /* 05 Bianca */ new GirlProfile(5,  "Bianca",   Personality.FLIRTY,     SpawnRule.DAY,     2, 0xF7C8D8, 0xF2E9C9),
        /* 06 Nyx    */ new GirlProfile(6,  "Nyx",      Personality.GOTH,       SpawnRule.CAVE,    1, 0x141B2E, 0xB9C2CC),
        /* 07 Sole   */ new GirlProfile(7,  "Sole",     Personality.WILD,       SpawnRule.DAY,     3, 0xE86A2B, 0xE0C9A6),
        /* 08 Vera   */ new GirlProfile(8,  "Vera",     Personality.LAZY,       SpawnRule.VILLAGE, 1, 0x6B7A4F, 0x4A3324),
        /* 09 Hana   */ new GirlProfile(9,  "Hana",     Personality.SHY,        SpawnRule.DAY,     1, 0xF7A8C4, 0xFFFFFF),
        /* 10 Roxy   */ new GirlProfile(10, "Roxy",     Personality.DOM,        SpawnRule.NIGHT,   3, 0xC1272D, 0x1A1A1A),
        /* 11 Iris   */ new GirlProfile(11, "Iris",     Personality.SHY,        SpawnRule.NIGHT,   0, 0x8E44AD, 0xC0392B),
        /* 12 Cami   */ new GirlProfile(12, "Cami",     Personality.CLINGY,     SpawnRule.FOREST,  1, 0x6FA8DC, 0x4A3324),
        /* 13 Trix   */ new GirlProfile(13, "Trix",     Personality.BRAT,       SpawnRule.CAVE,    3, 0xB6F04D, 0x1A1A1A),
        /* 14 Dandara*/ new GirlProfile(14, "Dandara",  Personality.DOM,        SpawnRule.DAY,     2, 0xE8B923, 0x2B1B12),
        /* 15 Suki   */ new GirlProfile(15, "Suki",     Personality.SHY,        SpawnRule.NIGHT,   1, 0xC9B6E8, 0x2B2B2B),
        /* 16 Bel    */ new GirlProfile(16, "Bel",      Personality.CLINGY,     SpawnRule.VILLAGE, 1, 0xE8D5B7, 0xC0392B),
        /* 17 Nina   */ new GirlProfile(17, "Nina",     Personality.TSUNDERE,   SpawnRule.FOREST,  1, 0xC1272D, 0x8B0000),
        /* 18 Zuri   */ new GirlProfile(18, "Zuri",     Personality.WILD,       SpawnRule.FOREST,  2, 0xC1663A, 0x2B1B12),
        /* 19 Pandora*/ new GirlProfile(19, "Pandora",  Personality.BRAT,       SpawnRule.CAVE,    2, 0x4A4E57, 0xD4AF37),
        /* 20 Mel    */ new GirlProfile(20, "Mel",      Personality.CLINGY,     SpawnRule.FOREST,  1, 0xE8A317, 0x8B5A2B),
        /* 21 Aurora */ new GirlProfile(21, "Aurora",   Personality.FLIRTY,     SpawnRule.NIGHT,   2, 0x4A90D9, 0xF4A6C0),
        /* 22 Yuki   */ new GirlProfile(22, "Yuki",     Personality.SHY,        SpawnRule.SNOW,    0, 0xEAF4FF, 0x8AB6D6),
        /* 23 Duda   */ new GirlProfile(23, "Duda",     Personality.BRAT,       SpawnRule.CAVE,    2, 0x5B2C6F, 0x1A1A1A),
        /* 24 Skye   */ new GirlProfile(24, "Skye",     Personality.FLIRTY,     SpawnRule.DAY,     2, 0x87CEEB, 0xE8D5A0),
        /* 25 Cora   */ new GirlProfile(25, "Cora",     Personality.DOM,        SpawnRule.NIGHT,   2, 0x7B1E28, 0x3A0C12),
        /* 26 Ayumi  */ new GirlProfile(26, "Ayumi",    Personality.CLINGY,     SpawnRule.FOREST,  1, 0x9FE2BF, 0x2B2B2B),
        /* 27 Nala   */ new GirlProfile(27, "Nala",     Personality.WILD,       SpawnRule.FOREST,  3, 0xD4AF37, 0x2B1B12),
        /* 28 Vivian */ new GirlProfile(28, "Vivian",   Personality.TSUNDERE,   SpawnRule.NIGHT,   2, 0xE8E8E8, 0x0A0A0A),
        /* 29 Solange*/ new GirlProfile(29, "Solange",  Personality.LAZY,       SpawnRule.DAY,     1, 0xF5F5F5, 0xA9713F),
        /* 30 Kitty  */ new GirlProfile(30, "Kitty",    Personality.FLIRTY,     SpawnRule.VILLAGE, 3, 0xFF69B4, 0xFFFFFF),
        /* 31 Bruna  */ new GirlProfile(31, "Bruna",    Personality.CLINGY,     SpawnRule.FOREST,  1, 0x4CAF50, 0x4A3324),
        /* 32 Lena   */ new GirlProfile(32, "Lena",     Personality.LAZY,       SpawnRule.CAVE,    1, 0x3B6EA5, 0xBFA76B),
        /* 33 Faye   */ new GirlProfile(33, "Faye",     Personality.SHY,        SpawnRule.FOREST,  1, 0xC0392B, 0xE8E8E8),
        /* 34 Raven  */ new GirlProfile(34, "Raven",    Personality.GOTH,       SpawnRule.NIGHT,   2, 0x0A0A0A, 0x4B0082),
        /* 35 Gi     */ new GirlProfile(35, "Gi",       Personality.FLIRTY,     SpawnRule.VILLAGE, 2, 0xFFB6C1, 0xD4AF37),
        /* 36 Alba   */ new GirlProfile(36, "Alba",     Personality.SHY,        SpawnRule.SNOW,    0, 0xF5F5F5, 0x8FA8B8),
        /* 37 Taina  */ new GirlProfile(37, "Taina",    Personality.WILD,       SpawnRule.FOREST,  2, 0x2E8B57, 0xE8B923),
        /* 38 Jinx   */ new GirlProfile(38, "Jinx",     Personality.BRAT,       SpawnRule.CAVE,    3, 0x8E44AD, 0x7DC242),
        /* 39 Nora   */ new GirlProfile(39, "Nora",     Personality.LAZY,       SpawnRule.VILLAGE, 1, 0xC0392B, 0x7F8C8D),
        /* 40 Zoe    */ new GirlProfile(40, "Zoe",      Personality.WILD,       SpawnRule.NIGHT,   2, 0xE67E22, 0x1A1A1A),
        /* 41 Aiko   */ new GirlProfile(41, "Aiko",     Personality.DOM,        SpawnRule.DAY,     3, 0xE8A0A0, 0xC1272D),
        /* 42 Mabel  */ new GirlProfile(42, "Mabel",    Personality.SHY,        SpawnRule.FOREST,  1, 0xE8D5A0, 0xE75480),
        /* 43 Rute   */ new GirlProfile(43, "Rute",     Personality.CLINGY,     SpawnRule.VILLAGE, 1, 0x8B6F47, 0x2E8B57),
        /* 44 Cleo   */ new GirlProfile(44, "Cleo",     Personality.DOM,        SpawnRule.DAY,     2, 0xD4AF37, 0x0A0A0A),
        /* 45 Fauna  */ new GirlProfile(45, "Fauna",    Personality.WILD,       SpawnRule.FOREST,  2, 0x6B8E23, 0xC0392B),
        /* 46 Bex    */ new GirlProfile(46, "Bex",      Personality.BRAT,       SpawnRule.CAVE,    3, 0x7DC242, 0x1A1A1A),
        /* 47 Iolanda*/ new GirlProfile(47, "Iolanda",  Personality.FLIRTY,     SpawnRule.NIGHT,   2, 0xC9B6E8, 0xF5F5F5),
        /* 48 Nara   */ new GirlProfile(48, "Nara",     Personality.DOM,        SpawnRule.NIGHT,   2, 0x1B2A4A, 0x0A0A0A),
        /* 49 Tessa  */ new GirlProfile(49, "Tessa",    Personality.CLINGY,     SpawnRule.CAVE,    2, 0xE8A317, 0x8B0000),
        /* 50 Venus  */ new GirlProfile(50, "Venus",    Personality.DOM,        SpawnRule.END,     3, 0xD4AF37, 0xFFFFFF)
    );

    public static GirlProfile byId(int id) {
        return id >= 1 && id <= ALL.size() ? ALL.get(id - 1) : ALL.get(0);
    }
}
