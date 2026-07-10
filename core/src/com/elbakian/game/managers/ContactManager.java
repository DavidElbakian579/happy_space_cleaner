package com.elbakian.game.managers;

import com.badlogic.gdx.physics.box2d.*;
import com.elbakian.game.GameSettings;
import com.elbakian.game.objects.GameObject;
import com.elbakian.game.objects.LifeObject;
import com.elbakian.game.objects.ShipObject;

public class ContactManager {
    World world;

    public ContactManager(World world) {
        this.world = world;

        world.setContactListener(new ContactListener() {
            @Override
            public void beginContact(Contact contact) {

                Fixture fixA = contact.getFixtureA();
                Fixture fixB = contact.getFixtureB();

                int cDef = fixA.getFilterData().categoryBits;
                int cDef2 = fixB.getFilterData().categoryBits;

                // проверка столкновения сердца с кораблем
                if (cDef == GameSettings.LIFE_BIT && cDef2 == GameSettings.SHIP_BIT
                        || cDef2 == GameSettings.LIFE_BIT && cDef == GameSettings.SHIP_BIT) {
                    GameObject life = cDef == GameSettings.LIFE_BIT
                            ? (GameObject) fixA.getUserData() : (GameObject) fixB.getUserData();
                    ShipObject ship = cDef == GameSettings.SHIP_BIT
                            ? (ShipObject) fixA.getUserData() : (ShipObject) fixB.getUserData();

                    ((LifeObject) life).collect();
                    ship.addLife();
                    return;
                }

                if (cDef == GameSettings.TRASH_BIT && cDef2 == GameSettings.BULLET_BIT
                        || cDef2 == GameSettings.TRASH_BIT && cDef == GameSettings.BULLET_BIT
                        || cDef == GameSettings.TRASH_BIT && cDef2 == GameSettings.SHIP_BIT
                        || cDef2 == GameSettings.TRASH_BIT && cDef == GameSettings.SHIP_BIT) {

                    ((GameObject) fixA.getUserData()).hit();
                    ((GameObject) fixB.getUserData()).hit();
                }
            }

            @Override
            public void endContact(Contact contact) {
            }

            @Override
            public void preSolve(Contact contact, Manifold oldManifold) {
            }

            @Override
            public void postSolve(Contact contact, ContactImpulse impulse) {
            }
        });
    }
}
