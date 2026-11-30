# Tool Learning Log

## Tool: **libGDX**

## Project: **Running game**

---

### 10/25/2026:
* Watched this video [libgdx tutorial](https://www.youtube.com/watch?v=EAV5CNRBOWE) and tried to follow along on my computer.
* I installed the files for libgdx but I can't figure out how to run it.
* Next time im going to focus on trying to code with it.

### 11/8/2026:
* Used the [libgdx website](https://libgdx.com/wiki/start/setup) to download `gdx-liftoff` to create libgdx files and added them to codespace.
* Used chatgpt to figure out how to code and open libgdx in web browser.
* You can run `python3 -m http.server 8080 --bind 0.0.0.0 --directory html/build/dist` in your terminal to open libgdx in your browser but you have to use `./gradlew html:dist` in the terminal each time you update your code to update the game in the browser.

### 11/21/2026
* There is a `create()`, `render()`, and `dispose()` method.
    * `create()` runs once when the game launches and it loads in all the assets and creates the textures and sprites
    * `render()` runs constantly at a specific amount of frames per second and is used to update and draw sprites 
    * `dispose()` runs once when the game is closed and clears up the resources that the game takes
* I created a sprite and added a cat texture onto it
* Learned how to add movement and inputs to sprites and added movement(up,down,left,right) to my cat sprite
* Followed this tutorial: (https://libgdx.com/wiki/start/a-simple-game)

### 11/29/2026
* Continued to follow this tutorial: (https://libgdx.com/wiki/start/a-simple-game)
* Added a background of a cat cafe to this [file](libgdx-tinker/core/src/main/java/com/libgdxtext/LibgdxTest.java) which has a cat sprite
* Used the [libgdx wiki](https://libgdx.com/wiki/) to find how to make a view port in the tutorial

<!-- 
* Links you used today (websites, videos, etc)
* Things you tried, progress you made, etc
* Challenges, a-ha moments, etc
* Questions you still have
* What you're going to try next
-->
