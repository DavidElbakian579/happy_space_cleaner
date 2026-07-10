package com.elbakian.game.objects;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import com.elbakian.game.GameSettings;
import com.badlogic.gdx.physics.box2d.Filter;

import java.util.Random;

public class LifeObject extends GameObject {
    // Создаём сердце в случайной позиции сверху и задаём ему скорость падения вниз.

    private static final int PADDING_HORIZONTAL = 30;
    private boolean collected;

    public LifeObject(int width, int height, String texturePath, World world) {
        super(
                texturePath,
                width / 2 + PADDING_HORIZONTAL
                        + new Random().nextInt(GameSettings.SCREEN_WIDTH - 2 * PADDING_HORIZONTAL - width),
                GameSettings.SCREEN_HEIGHT + height / 2,
                width, height,
                GameSettings.LIFE_BIT,
                world
        );

        // Сердце не сталкивается с пулями
        Filter filter = body.getFixtureList().first().getFilterData();
        filter.maskBits = (short) (filter.maskBits & ~GameSettings.BULLET_BIT);
        body.getFixtureList().first().setFilterData(filter);

        body.setLinearVelocity(new Vector2(0, -GameSettings.TRASH_VELOCITY));
        collected = false;
    }

    public void collect() {
        collected = true;
    }

    public boolean hasToBeDestroyed() {
        return collected || getY() + height / 2 <= 0;
    }
}

