
package com.unpri.charactermanager.model;

import java.util.Objects;

public class Character {

    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attackPower;

    public Character(String name, CharacterType type, int level,
                     int hitPoints, int attackPower) {
        setName(name);
        this.type = Objects.requireNonNull(type);

        if (level < 1 || hitPoints < 0 || attackPower < 0) {
            throw new IllegalArgumentException("Statistik tidak valid.");
        }

        this.level = level;
        this.hitPoints = hitPoints;
        this.attackPower = attackPower;
    }

    public Character(String name, CharacterType type) {
        this(name, type, 1, 100, 10);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong.");
        }
        this.name = name.trim();
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getAttackPower() {
        return attackPower;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Character other)) return false;
        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return "Character{name='" + name
                + "', type=" + type
                + ", level=" + level
                + ", hitPoints=" + hitPoints
                + ", attackPower=" + attackPower + "}";
    }
}
