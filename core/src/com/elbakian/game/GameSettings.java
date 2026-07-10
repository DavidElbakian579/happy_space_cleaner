package com.elbakian.game;

public class GameSettings {
    public static final int SCREEN_WIDTH = 720;
    public static final int SCREEN_HEIGHT = 1280;

    public static final float STEP_TIME = 1f / 60f;
    public static final int VELOCITY_ITERATIONS = 6;
    public static final int POSITION_ITERATIONS = 6;
    public static final float SCALE = 0.05f;

    public static float SHIP_FORCE_RATIO = 10;
    public static float TRASH_VELOCITY = 20;
    public static long STARTING_TRASH_APPEARANCE_COOL_DOWN = 2000;
    public static int BULLET_VELOCITY = 200;
    public static int SHOOTING_COOL_DOWN = 1000;
    public static long LIFE_APPEARANCE_COOL_DOWN = 100000; // интервал появления

    public static final short TRASH_BIT = 2; // объект является мусором
    public static final short SHIP_BIT = 4; // объект является кораблём
    public static final short BULLET_BIT = 8; // объект является пулей
    public static final short LIFE_BIT = 16; // объект является сердцем

    public static final int SHIP_WIDTH = 150;
    public static final int SHIP_HEIGHT = 150;
    public static final int TRASH_WIDTH = 140;
    public static final int TRASH_HEIGHT = 100;
    public static final int BULLET_WIDTH = 15;
    public static final int BULLET_HEIGHT = 45;
    public static final int LIFE_WIDTH = 70; // размеры сердца
    public static final int LIFE_HEIGHT = 70; // размеры сердца
}
