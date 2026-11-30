package com.libgdxtext;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class LibgdxTest extends ApplicationAdapter {
    private SpriteBatch batch;
    private Texture cat;
    private Sprite catSprite;
    private Texture catBackground;
    FitViewport viewport;

    @Override
    public void create() {
        viewport = new FitViewport(2000, 1200);
        batch = new SpriteBatch();
        cat = new Texture("catImg.png");
        catSprite = new Sprite(cat);
        // catSprite.setSize(400, 400);
        catSprite.setPosition(0, 0);

        catBackground = new Texture("catBackground.png");
        
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true); // true centers the camera
    }  

    private void input() {
        float speed = 100f;
        // the time between each frame
        float delta = Gdx.graphics.getDeltaTime();

        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT)){
            catSprite.translateX(speed * delta);
        } else if(Gdx.input.isKeyPressed(Input.Keys.LEFT)){
            catSprite.translateX(-speed * delta);
        }

        if(Gdx.input.isKeyPressed(Input.Keys.UP)){
            catSprite.translateY(speed * delta);
        } else if(Gdx.input.isKeyPressed(Input.Keys.DOWN)){
            catSprite.translateY(-speed * delta);
        }
    }

    @Override
    public void render() {
        input();

        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();
        if (catSprite != null) {
            batch.begin();
            batch.draw(catBackground, 0, 0, worldWidth, worldHeight);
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