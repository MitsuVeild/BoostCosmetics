package com.boostcosmetics;

import java.util.ArrayList;
import java.util.List;

/** All cosmetics are free and built from colored boxes (no texture files needed). */
public class Cosmetics {
    public record Box(float x, float y, float z, float w, float h, float d, int rgb) {}
    public record Cosmetic(String name, boolean onHead, List<Box> boxes) {}

    public static final List<Cosmetic> ALL = new ArrayList<>();

    private static Box b(float x, float y, float z, float w, float h, float d, int c) { return new Box(x, y, z, w, h, d, c); }
    private static void add(String n, boolean head, Box... boxes) { ALL.add(new Cosmetic(n, head, List.of(boxes))); }

    static {
        // Head origin: x -4..4, y -8..0 (up is negative), z -4..4 (front is -z)
        add("Halo", true, b(-3, -11, -3, 6, 1, 1, 0xFFE066), b(-3, -11, 2, 6, 1, 1, 0xFFE066), b(-3, -11, -2, 1, 1, 4, 0xFFE066), b(2, -11, -2, 1, 1, 4, 0xFFE066));
        add("Gold Crown", true, b(-4, -10, -4, 8, 2, 8, 0xFFD700), b(-4, -12, -4, 2, 2, 2, 0xFFD700), b(2, -12, -4, 2, 2, 2, 0xFFD700), b(-4, -12, 2, 2, 2, 2, 0xFFD700), b(2, -12, 2, 2, 2, 2, 0xFFD700), b(-1, -12, -1, 2, 2, 2, 0xE02020));
        add("Top Hat", true, b(-6, -9, -6, 12, 1, 12, 0x111111), b(-4, -17, -4, 8, 8, 8, 0x1A1A1A), b(-4, -11, -4.1f, 8, 1, 0.2f, 0xC02020));
        add("Devil Horns", true, b(-4, -11, -1, 1, 3, 1, 0xD01010), b(3, -11, -1, 1, 3, 1, 0xD01010), b(-4, -13, -1, 1, 2, 1, 0x901010), b(3, -13, -1, 1, 2, 1, 0x901010));
        add("Cat Ears", true, b(-4, -11, -1, 2, 3, 1, 0xF4A460), b(2, -11, -1, 2, 3, 1, 0xF4A460), b(-3.5f, -10, -1.1f, 1, 2, 0.2f, 0xFF9AA2), b(2.5f, -10, -1.1f, 1, 2, 0.2f, 0xFF9AA2));
        add("Bunny Ears", true, b(-3, -18, 0, 2, 10, 1, 0xFFFFFF), b(1, -18, 0, 2, 10, 1, 0xFFFFFF), b(-2.5f, -16, -0.1f, 1, 6, 0.2f, 0xFFB6C1), b(1.5f, -16, -0.1f, 1, 6, 0.2f, 0xFFB6C1));
        add("Cool Shades", true, b(-4.2f, -5, -4.3f, 8.4f, 1.5f, 0.4f, 0x050505), b(-3.8f, -5, -4.5f, 3, 2.5f, 0.4f, 0x050505), b(0.8f, -5, -4.5f, 3, 2.5f, 0.4f, 0x050505));
        add("Rainbow Headband", true, b(-4.2f, -8.5f, -4.2f, 8.4f, 1, 0.5f, 0xFF3030), b(-4.2f, -8.5f, -3.7f, 8.4f, 1, 0.5f, 0xFFA030), b(-4.2f, -8.5f, -3.2f, 8.4f, 1, 0.5f, 0xFFFF30), b(-4.2f, -8.5f, -2.7f, 8.4f, 1, 0.5f, 0x30FF30), b(-4.2f, -8.5f, -2.2f, 8.4f, 1, 0.5f, 0x3080FF), b(-4.2f, -8.5f, -1.7f, 8.4f, 1, 0.5f, 0xA030FF));
        add("Propeller Cap", true, b(-4, -9, -4, 8, 1, 8, 0x3060FF), b(-0.5f, -12, -0.5f, 1, 3, 1, 0xCCCCCC), b(-5, -12.5f, -0.5f, 10, 0.5f, 1.5f, 0xFF4040), b(-0.75f, -12.5f, -5, 1.5f, 0.5f, 10, 0xFFE040));
        add("Wizard Hat", true, b(-6, -9, -6, 12, 1, 12, 0x3A2A8A), b(-4, -13, -4, 8, 4, 8, 0x4B3AAA), b(-2.5f, -17, -2.5f, 5, 4, 5, 0x5B4ACC), b(-1, -20, -1, 2, 3, 2, 0x6B5AEE), b(-4, -10, -4.1f, 8, 1, 0.2f, 0xFFD700));
        add("Antlers", true, b(-4, -12, -1, 1, 4, 1, 0x8B5A2B), b(3, -12, -1, 1, 4, 1, 0x8B5A2B), b(-6, -14, -1, 2, 1, 1, 0x8B5A2B), b(4, -14, -1, 2, 1, 1, 0x8B5A2B), b(-5, -12, -1, 1, 1, 1, 0x8B5A2B), b(4, -12, -1, 1, 1, 1, 0x8B5A2B));
        add("Santa Hat", true, b(-4.5f, -9, -4.5f, 9, 1.5f, 9, 0xFFFFFF), b(-4, -13, -4, 8, 4, 8, 0xD01818), b(-2.5f, -15, -2.5f, 5, 2, 5, 0xD01818), b(-1, -17, -1, 2, 2, 2, 0xFFFFFF));
        // Body origin: x -4..4, y 0..12, z -2..2 (back is +z)
        add("Angel Wings", false, b(-12, 1, 2.2f, 8, 10, 0.5f, 0xFFFFFF), b(4, 1, 2.2f, 8, 10, 0.5f, 0xFFFFFF), b(-10, 11, 2.2f, 6, 3, 0.5f, 0xEEEEFF), b(4, 11, 2.2f, 6, 3, 0.5f, 0xEEEEFF));
        add("Demon Wings", false, b(-13, 0, 2.2f, 9, 8, 0.5f, 0x701010), b(4, 0, 2.2f, 9, 8, 0.5f, 0x701010), b(-11, 8, 2.2f, 5, 3, 0.5f, 0x501010), b(6, 8, 2.2f, 5, 3, 0.5f, 0x501010));
        add("Red Cape", false, b(-4, 0, 2.2f, 8, 17, 0.5f, 0xC01818), b(-4, 0, 2.1f, 8, 1.5f, 0.3f, 0xFFD700));
        add("Royal Cape", false, b(-4, 0, 2.2f, 8, 18, 0.5f, 0x4020A0), b(-4, 0, 2.1f, 8, 2, 0.3f, 0xFFFFFF));
        add("Jetpack", false, b(-3, 1, 2.2f, 2.5f, 8, 3, 0x888888), b(0.5f, 1, 2.2f, 2.5f, 8, 3, 0x888888), b(-3, 9, 2.4f, 2.5f, 1, 2.5f, 0xFF7020), b(0.5f, 9, 2.4f, 2.5f, 1, 2.5f, 0xFF7020));
        add("Backpack", false, b(-3.5f, 1, 2.2f, 7, 9, 3, 0x8B5A2B), b(-3, 6, 5.2f, 6, 3, 0.8f, 0x6B3A1B));
        add("Fox Tail", false, b(-1.5f, 9, 2.2f, 3, 3, 4, 0xE87820), b(-1.5f, 11, 5.5f, 3, 3, 3, 0xFFFFFF));
        add("Rainbow Cape", false, b(-4, 0, 2.2f, 8, 3, 0.5f, 0xFF3030), b(-4, 3, 2.2f, 8, 3, 0.5f, 0xFFA030), b(-4, 6, 2.2f, 8, 3, 0.5f, 0xFFFF30), b(-4, 9, 2.2f, 8, 3, 0.5f, 0x30FF30), b(-4, 12, 2.2f, 8, 3, 0.5f, 0x3080FF), b(-4, 15, 2.2f, 8, 3, 0.5f, 0xA030FF));
    }
}
