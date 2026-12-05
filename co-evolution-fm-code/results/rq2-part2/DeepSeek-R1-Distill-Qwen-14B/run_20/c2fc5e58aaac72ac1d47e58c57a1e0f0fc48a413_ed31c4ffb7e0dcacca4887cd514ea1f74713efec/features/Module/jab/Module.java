package jab.module;

public interface Module {
    SelectEnemy selectEnemy();
    Movement movement();
    Gun gun();
    Radar radar();
    Targeting targeting();
}