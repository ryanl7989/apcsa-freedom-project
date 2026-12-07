package com.libgdxtext;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class LibgdxTest extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture cat;
    private Sprite catSprite;
    private Sprite catSprite2;
    private Texture catBackground;
    private FitViewport viewport;

    @Override
    public void create() {
        viewport = new FitViewport(2000, 1200);
        batch = new SpriteBatch();
        cat = new Texture("catImg.png");
        catSprite = new Sprite(cat);
        catSprite2 = new Sprite(cat);
        
        catSprite.setPosition(0, 0);
        catSprite2.setPosition(900, 600);

        catBackground = new Texture("catBackground.png");
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true); // true centers the camera
    }

    private void input() {
        float speed = 100f;
        float delta = Gdx.graphics.getDeltaTime();

        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            catSprite.translateX(speed * delta);
        } else if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            catSprite.translateX(-speed * delta);
        }

        if (Gdx.input.isKeyPressed(Input.Keys.UP)) {
            catSprite.translateY(speed * delta);
        } else if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            catSprite.translateY(-speed * delta);
        }
    }

    public void logic() {
        float maxX = Math.max(0f, viewport.getWorldWidth() - catSprite.getWidth());
        float maxY = Math.max(0f, viewport.getWorldHeight() - catSprite.getHeight());

        catSprite.setX(MathUtils.clamp(catSprite.getX(), 0f, maxX));
        catSprite.setY(MathUtils.clamp(catSprite.getY(), 0f, maxY));

        Rectangle r1 = catSprite.getBoundingRectangle();
        Rectangle r2 = catSprite2.getBoundingRectangle();

        if (r1.overlaps(r2)) {
            float overlapLeft = (r1.x + r1.width) - r2.x;
            float overlapRight = (r2.x + r2.width) - r1.x;
            float overlapBottom = (r1.y + r1.height) - r2.y;
            float overlapTop = (r2.y + r2.height) - r1.y;

            float minXOverlap = Math.min(overlapLeft, overlapRight);
            float minYOverlap = Math.min(overlapBottom, overlapTop);

            if (minXOverlap < minYOverlap) {
                if (overlapLeft < overlapRight) {
                    catSprite.setX(r2.x - r1.width);
                } else {
                    catSprite.setX(r2.x + r2.width);
                }
            } else {
                if (overlapBottom < overlapTop) {
                    catSprite.setY(r2.y - r1.height);
                } else {
                    catSprite.setY(r2.y + r2.height);
                }
            }
        }
    }

    @Override
    public void render() {
        input();
        logic();

        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();

        if (catSprite != null) {
            batch.begin();
            batch.draw(catBackground, 0, 0, worldWidth, worldHeight);
            catSprite2.draw(batch);
            catSprite.draw(batch);
            batch.end();
        }
    }

    @Override
    public void dispose() {
        if (batch != null) batch.dispose();
        if (cat != null) cat.dispose();
        if (catBackground != null) catBackground.dispose();
    }
}