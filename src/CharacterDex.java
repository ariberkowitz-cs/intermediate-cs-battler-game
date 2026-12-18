public class CharacterDex {
    /* A collection of all available Characters in the game. */
    public static final Character[] ALL_CHARACTERS = {
            new Character("Carrot", 100, 1.0, 1, new Type(ElementTypes.GRASS), 1, 5),
            new Character("Pumpkin", 100, 1.5, 1, new Type(ElementTypes.GRASS), 2, 3),
            new Character("Frog-Bacteria", 100, .75, 1,  new Type(ElementTypes.WATER), 1, 6),
            new Character("Wavele", 100, 1,1, new Type(ElementTypes.WATER),2,1),
            new Character("Spidle", 100, 1,2, new Type(ElementTypes.GRASS),1,10),
            new Character("Pikachu", 100, 5.0, 1, new Type(ElementTypes.GRASS), 15, 6),
            new Character("Eevee", 100, 4.75, 1, new Type(ElementTypes.WATER), 17, 5),
            new Character("Dog", 100, 1.0, 3, new Type(ElementTypes.FIRE), 10, 15),
            new Character("Flying Cat", 100, 0.75, 3, new Type(ElementTypes.WATER), 7, 20),
            new Character("Magikarp", 20, .9, 1, new Type(ElementTypes.WATER), 10, 80),
            new Character("Torchic", 20, .9, 1, new Type(ElementTypes.WATER), 10, 80),
            new Character("Slug", 80, .5, 1, new Type(ElementTypes.GRASS), 200, 150),
            new Character("Worm of Doom", 1, 0.5, 1, new Type(ElementTypes.FIRE), 255, 255),
            new Character("Turtle", 100, 1.25, 1, new Type(ElementTypes.WATER), 3, 3), 
            new Character("Fish", 100, 1.0, 1, new Type(ElementTypes.WATER), 4, 2),
            new Character("Purrmafrost", 100, .5, 1, new Type(ElementTypes.WATER), 2, 7),
            new Character("Moltipillar", 100, .3, 1, new Type(ElementTypes.FIRE), 5, 3),
            new Character("Woodstock", 100, 1.0, 1, new Type(ElementTypes.GRASS), 5, 15),
            new Character("Tartufo", 100, 50.0, 3, new Type(ElementTypes.WATER), 20, 4)
    };

    public static final String[][] ALL_SPRITES = {
        new String[] {
                    "     \\)/",
                    "    --v ",
                    "   /r )",
                    "  >r./",
                    " / '  ",
                    "c_/   ", // from ms.feng
            },
                  new String[] {  
                  "     /\\",
                  "     ||",
                  "   *****",
                  "  *     *",
                  " *(#) (#)*",
                  "*         *",
                  "*    L    *",
                  " * /---\\ *",
                  "  * \\-/ *",
                  "   *****"
          //from ascii art assignment - original from Iva
              },
              new String[] {  
                  "   ^     ^   ",
                  "   @     @   ",
                  " ( ------- ) ",
                  " (         ) ",
                  "  ( >   < )  ",
                  " |         | ",
                  "-------------",
                  "|||||||||||||"
          //original art by Iva
              },
                  new String[] {
                "                 ",
                "      OOO        ",
                "    OOOOOOO      ",
                "   OOOOOOOOO     ",
                "  OO  OOOOOOO    ",
                " OO   OOOOOOOO   ",
                " O     OxOOxOOO  ",
                "     OOO~~~~OO   ",
                "  OOOOOOOOOOOOOO ",
                "OOOOOOOOOOOOOOOOO"
            }, //  ASCII Art by Ari Berkowitz 

            new String[] {
                "              (\r\n" + //
                "               )\r\n" + //
                "              (\r\n" + //
                "        /\\  .-\"\"\"-.  /\\\r\n" + //
                "       //\\\\/  ,,,  \\//\\\\\r\n" + //
                "       |/\\| ,;;;;;, |/\\|\r\n" + //
                "       //\\\\\\;-\"\"\"-;///\\\\\r\n" + //
                "      //  \\/   .   \\/  \\\\\r\n" + //
                "     (| ,-_| \\ | / |_-, |)\r\n" + //
                "       //`__\\.-.-./__`\\\\\r\n" + //
                "      // /.-(() ())-.\\ \\\\\r\n" + //
                "     (\\ |)   '---'   (| /)\r\n" + //
                "      ` (|           |) `\r\n" + //
                "jgs     \\)           (/"
            }, // ASCII art by Joan G. Stark (Spunk)
            new String[]{
                    "/\\        /\\",
                    "\\ \\______/ \\",
                    "(  O    O  )",
                    "( @   O  @ ) /^/",
                    " |        | / /",
                    "(_)-------(_)", // made by Kathy Chen
            },
            new String[] {
                    "/\\       /\\",
                    "/ \\_____/  \\",
                    "(  O    O  )",
                    "(    w     )",
                    "////|||||\\\\ (^)",
                    " | w     w | ( )",
                    "(_)-------(_)", // made by Kathy Chen
            },
            new String[] {
                    "        ,___    ",
                    "   ___/     \\   ",
                    " o|    0  ## )  ",
                    "   \\___  |## )  ",
                    "      /   \\     ",
                    "      |   |#|-- ",
                    "       \\  \\#|\\-)",
                    "     __| |      ",
                    "     /_____|    ", // from jane
            },
            new String[] {
                    "        ______________     ",
                    "___----/ ___________  \\    ",
                    "___----| | o  *  /\\_|_|_/\\ ",
                    "___--/ | |*  o  /         \\",
                    "___--\\_| |______| 0  ^  0 |",
                    "___----\\_________\\_______/ ",
                    "       |_/|_|     |_| |_|  ", // from jane
            },           
            new String[] {
                    "                    /\\",
                    "               | \\/   \\",
                    "               ___\\  _/",
                    "        —----          ___       /\\",
                    "       /    o  __              /  |",
                    "      O       / _/         \\  /  /",
                    "       \\  __        _____      \\  \\",
                    "             —-----             \\  |",
                    "            \\   /  \\    |   |    \\/",
                    "             \\ /    \\   / \\/",
                    "                      \\/"
                    // from Samira Fraser
            },
            new String[] {
                    "            _    |   _",
                    "             \\ \\ |  /  /",
                    "             __\\ \\/  /__",
                    "          -                -  ",
                    "         (   o          o    )",
                    "          \\ __    ^     __  /",
                    "                —-",
                    "         /                  \\",
                    "        / _/ (        ) \\_ \\",
                    "              ( ____  )",
                    "               |     |",
                    "               ^     ^"                    // from Samira Fraser
            },
        new String[]{
            " \\     /",
             "  o   o ",
             " /     \\ ", 
            "(       ) ", 
             "--------- ~~~~ " //from Lark Deaton      
            } ,
            new String[]{
            "     _____",
            " ___/ ___ \\__ ",
            "(_((_/   \\__o)" ,
                //from reddit user StoneStoryRPG on their post: https://www.reddit.com/r/IndieDev/comments/eozmpl/ascii_wurm_walk_cycle/
            }, 
            new String[] {
                    "   ___",
                    "  /@ @\\",
                    "  \\   /",
                    "__//|\\\\__",
                    "/ /\\|//\\ \\",
                    "\\/\\/|\\\\/\\/",
                    "  \\\\|//",
                    "   //\\\\ "
            },//turtle - viola cafagna - original art
            new String[] {
                    "     O",
                    "    O",
                    "  /\\/\\",
                    " / @  \\",
                    " \\    /",
                    "  \\  /",
                    "  /  \\",
                    " /    \\ ",
                    " ------"
            }, // fish - vixola cafagna - original art
            new String[] {
                    " /\\,,,/\\       *",
                    ">|o x o|<     /",
                    " '-----'_____//",
                    " |  _______ |",
                    " '_;_'  '_;_'"
            }, // Caroline Kam
            new String[] { 
                    "              ,   ,",
                    "             /(  /(",
                    "           _(  )(  )_",
                    ".''''''',.\"          \".",
                    "> o * o <            |>",
                    "\'._____.\'-w-w------w-w\'",
            }, // Caroline Kam

            new String[] {
            "       ", //Original ASCII art by Sofia Cafagna / Woodstock (from Peanuts by Charles M. Schulz) 
            " _(\\(_",
            " <  '_)",
            "   ) (",
            "  </  )",
            "   √√", 
            },
            new String[] { 
            "      \\\\_______       ", //Original ASCII art by Sofia Cafagna / Tartufo
            "       /=======\\     ",
            "      |  -   -  |     ",
            "       \\  ###  /      ",
            "        XXXXXXX       ",
            " /XXXXX/       \\XXXXX\\",
            " |   /     _     \\   |",
            " |  /     |@|     \\  |",
            " | X       -       X |",
            " | X               X |",
            " | X               X |",
            " | X_______________X |",
            " (X)_______________(X)",
            "    \\             //   ",
            "   / \\           / \\  ",
            "  /   XX       XX   \\ ",
            " (    / XXXXXXX \\    ) ",
            "  XXXX           XXXX ",
            "                         "
            
            }
        };



    public static void main(String[] args) {
        System.out.println("Available Characters:");
        for (int i = 0; i < ALL_CHARACTERS.length; i++) {
            Character character = ALL_CHARACTERS[i];
            System.out.println(character);
            // TODO: uncomment the next lines when Sprite is implemented...
            // Sprite sprite = new Sprite(ALL_SPRITES[i]);
            // character.setSprite(new Sprite(ALL_SPRITES[i]));
            // System.out.println(character.getSprite());

            // and delete this when Sprite is implemented
            for (String line : ALL_SPRITES[i]) {
                System.out.println(line);
            }

        }
    }

    public static void printSprite (int index){
        for (String line : ALL_SPRITES[index]) {
            System.out.println(line);
        }
    }

    public static void main2(String[] args) {
        System.out.println("Available Characters:");
        for (int i = 0; i < ALL_CHARACTERS.length; i++) {
            Character character = ALL_CHARACTERS[i];
            System.out.println(character);
        }
    }
}
