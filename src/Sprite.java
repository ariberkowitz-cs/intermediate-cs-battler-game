/**
 * Write out this class.
 * See the "Sprite" section of the README.md for the full spec.
 */
public class Sprite {

    // fields:
        private String[] art;
        private int width;
        private int height;
        private int offsetX;
        private int offsetY;
        private Screen added_screen; // screen class says to do this


    // my beautiful constructor

    public Sprite(String[] art) {
        if (art==null || art.length==0) //makes sure its not empty 
    {
        throw new IllegalArgumentException("You actually need art with stuff in it"); // says this if its empty
    }

    this.art = new String[art.length];
    this.height = art.length;
    this.width = 0; //for now
    this.offsetX = 0;
    this.offsetY = 0;

    for (int i=0;i<art.length;i++) {
        if (art[i] == null) {
            throw new IllegalArgumentException("You actually need art with stuff in it"); // says this if its empty
        }

        this.art[i] = art[i];

        if (art[i].length() > width) {
            width = art[i].length(); // that way it takes the biggest width
                }

        
    }

    if (width == 0) {
            throw new IllegalArgumentException("You actually need art with stuff in it"); // says this if its empty
    }
 }

        
    

    // methods: (the get methods first)

    // getters
    public String[] getArt() {
        return art.clone(); // now if you mess up the art its fine because it sends a clone anyway
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getOffsetX() {
        return offsetX;
    }
    
    public int getOffsetY() {
        return offsetY;
    }
    //setting methods
    public void setOffset(int dx, int dy) {
        this.offsetX = dx;
        this.offsetY = dy;
    }

    public void setScreen(Screen screen) { // connects the sprite to the added screen
        this.added_screen = screen;
    }

    public void animateHit() { 
        if (added_screen == null) {
            return; // you actually need a screen
        }
        String[] old_art = art;
        int old_width = width; // so the animation doesn't mess everything up
        int old_height = height;
        int old_offsetX = offsetX;
        int old_offsetY = offsetY;

        art = turn_sideways(art);
        int switcher = width; // in between variable to switch them
        width = height;
        height = switcher;

        long starting_time = System.nanoTime(); // takes the dx in time instead of just starting from 0
        long time_of_animation = 3_000_000_000L; // I used long bc double doesn't have enough storage for big numbers


        int frame = 0; // frame for animation

        // actual animation part :D

        while (System.nanoTime() - starting_time < time_of_animation) // while time diff < 3 secs {
        {

            // shakeing part
            int shakeX = 0;
            int shakeY = 0;

            if (frame % 2 == 0) {
                shakeX = -2;
            } else {
                shakeX = 2;
            }

            if (frame % 4 < 2) {
                shakeY = -1;
            } else {
                shakeY = 1;
            }

            offsetX = old_offsetX + shakeX; // so it actually moves
            offsetY = old_offsetY + shakeY;

            added_screen.render();
            Screen.pause(50); // so everything relaxes for a bit
            frame++;
        }   

        // restore everything
        art = old_art;
        width = old_width;
        height = old_height;
        offsetX = old_offsetX;
        offsetY = old_offsetY;

        added_screen.render(); // shows the sprite
    }

    private String[] turn_sideways(String[] sprite) {
        String[] rotated_art = new String[width]; // you return this

        for (int col = 0; col < width; col++) {
            StringBuilder new_row = new StringBuilder();

            for (int row = height - 1; row >= 0; row--) {
                char character;
                if (col < sprite[row].length()) {
                    character = sprite[row].charAt(col);
                } else {
                    character = ' ';
                }
                new_row.append(character);
            }

            rotated_art[col] = new_row.toString(); // converts it back
        }

        return rotated_art;
    }

}
