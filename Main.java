import java.io.*;
import java.util.Date;
import java.util.Random;

public class Main implements Gameboard {

    Random random = new Random(new Date().getTime());

    Player Player1;
    Player Player2;
    public static final String WHITE_BACKGROUND = "\033[0;107m";
    public static final String YELLOW = "\033[0;93m";
    public static final String RESET = "\u001B[0m";
    public static final String BLACK = "\033[1;90m";
    public static final String RED = "\033[0;91m";
    public static final String GREEN = 	"\u001B[32m";
    public static final String CYAN ="\u001B[36m";
    public static final String PURPLE ="\033[1;35m";

    int Turn = 1;

    public static void main(String[] args) {

        new Main();

    }

    Main() {

        boolean Gameover = false;

        Player1 = new Player(9, 0, "PL1", false, 0, 5, 6, 3, 3);
        Player2 = new Player(0, 9, "PL2", false, 0, 5, 6, 3, 3);
        Gametiles[9][0] = Player2;
        Gametiles[0][9] = Player1;


        while (true) {
            int randomx = random.nextInt(0, 10);
            int randomy = random.nextInt(0, 10);
            if (Gametiles[randomx][randomy] == null) {
                Gametiles[randomx][randomy] = new Treasure(randomx, randomy, "TSR", false);
                break;
            }
        }
        while (true){
            int randomx = random.nextInt(0, 10);
            int randomy = random.nextInt(0, 10);
            if (Gametiles[randomx][randomy] == null) {
                Gametiles[randomx][randomy] = new Spin(randomx, randomy, "SPN", false);
                break;
            }

        }

        while (true){
            for(int i = 0; i < 10;) {
                int randomx = random.nextInt(0, 10);
                int randomy = random.nextInt(0, 10);
                if (Gametiles[randomx][randomy] == null) {
                    Gametiles[randomx][randomy] = new Tnt(randomx, randomy, "TNT", false);
                    i++;
                }
            }
                break;

        }

        while (true){
            for(int i = 0; i < 10;) {
                int randomx = random.nextInt(0, 10);
                int randomy = random.nextInt(0, 10);
                if (Gametiles[randomx][randomy] == null) {
                    Gametiles[randomx][randomy] = new Bomb(randomx, randomy, "BMB", true);
                    i++;
                }
            }
            break;

        }

        while (true){
            for(int i = 0; i < 10;) {
                int randomx = random.nextInt(0, 10);
                int randomy = random.nextInt(0, 10);
                if (Gametiles[randomx][randomy] == null) {
                    Gametiles[randomx][randomy] = new Mousetrap(randomx, randomy, "MST", true);
                    i++;
                }
            }
            break;
        }

        while (true){
            for(int i = 0; i < 10;) {
                int randomx = random.nextInt(0, 10);
                int randomy = random.nextInt(0, 10);
                if (Gametiles[randomx][randomy] == null) {
                    Gametiles[randomx][randomy] = new Breakablewall(randomx, randomy, "BWT", true);
                    i++;
                }
            }
            break;
        }
        while (true){
            for(int i = 0; i < 10;) {
                int randomx = random.nextInt(0, 10);
                int randomy = random.nextInt(0, 10);
                if (Gametiles[randomx][randomy] == null) {
                    Gametiles[randomx][randomy] = new Unbreakablewall(randomx, randomy, "UWT", false);
                    i++;
                }
            }
            break;
        }

        while (true){
                Gametiles[0][2] = new Portal(2, 0, "PRT", false);
                Gametiles[9][7] = new Portal(7, 9, "PRT", false);
                break;
        }

        while (!Gameover) {

            if (Turn % 2 == 1) { // PL1 turn

                System.out.println(Player2.getLastTurnAction());
                print(Player1);
                Player1.play(Gametiles);
                Turn++;

            } else if (Turn % 2 == 0) { // PL2 Turn

                System.out.println(Player1.getLastTurnAction());
                print(Player2);
                Player2.play(Gametiles);
                Turn++;

            }

            // End game condition
            if (Player1.getHP() <= 0 || Player2.getHP() <= 0 || Player1.getScore() >= 100 || Player2.getScore() >= 100) {
                Gameover = true;
                if (Player1.getHP() <= 0) {
                    System.out.println("PL1 died. PL2 Victory.");
                    break;
                } else if (Player1.getScore() >= 100) {
                    System.out.println("PL1 reached +100 scores. PL1 Victory");
                    break;
                }
                if (Player2.getHP() <= 0) {
                    System.out.println("PL2 died. PL1 Victory.");
                    break;
                } else if (Player2.getScore() >= 100) {
                    System.out.println("PL2 reached +100 scores. PL2 Victory");
                    break;
                }

            }

        }


    }

    @Override
    public void print(Player player) {

        System.out.println("╔═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╦═════╗");
        for (int i = 0; i < Gametiles.length; i++) {
            System.out.print("║");
            for (int j = 0; j < Gametiles[i].length; j++) {
                if (Gametiles[i][j] == null) {
                    System.out.print("     ║");
                } else {
                    switch (Gametiles[i][j].getClass().getSimpleName()) {
                        case "Player":
                            System.out.print(" " + WHITE_BACKGROUND + BLACK + Gametiles[i][j] + RESET + " ║");
                            break;
                        case "Treasure":
                            System.out.print(" " + GREEN + Gametiles[i][j] + RESET + " ║");
                            break;
                        case "Tnt":
                                System.out.print(" " + RED + Gametiles[i][j] + RESET + " ║");
                                break;
                        case "Mousetrap":
                            System.out.print(" " + RED + Gametiles[i][j] + RESET + " ║");
                            break;
                        case "Bomb":
                            System.out.print(" " + RED + Gametiles[i][j] + RESET + " ║");
                            break;
                        case "Breakablewall":
                            System.out.print(" " + YELLOW + Gametiles[i][j] + RESET + " ║");
                            break;
                        case "Unbreakablewall":
                            System.out.print(" " + YELLOW + Gametiles[i][j] + RESET + " ║");
                            break;
                        case "Portal":
                            System.out.print(" " + CYAN + Gametiles[i][j] + RESET + " ║");
                            break;
                        case "Spin":
                            System.out.print(" " + PURPLE + Gametiles[i][j] + RESET + " ║");
                            break;
                    }

                }
            }
            System.out.println();
            if (i < Gametiles.length - 1) {
                System.out.println("╠═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╬═════╣");
            }
        }
        System.out.println("╚═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╩═════╝");

        System.out.println("PL1" + " Score: " + Player1.getScore() + " | " + "PL2" + " Score: " + Player2.getScore());
        System.out.println("PL1" + " HP: " + Player1.getHP() + " | " + "PL2" + " HP: " + Player2.getHP());
        System.out.println("PL1" + " Abilities -> " + Player1.getAbilities() + "\nPL2" + " Abilities -> " + Player2.getAbilities());
        System.out.println("------------- Turn: " + Turn + " " + player + "'s Turn , Choose an action -------------");
        System.out.println("U. Move Up - L. Move Left - D. Move Down - R. Move Right - E. Destruction - J. Long Jump - T. Spawn Trap");
        System.out.println("in order to use your abilities first Enter the Direction key then the key representing the ability (e.g., RT)");
        System.out.println("------------- Z. Exit -------------");
    }
   /* public void Save() {
        Gameinfo Info = new Gameinfo(Player1, Player2,Turn);

        try {
            File File = new File("GameInfo.txt");
            if (!File.exists())
                File.createNewFile();
            FileOutputStream FileOut = new FileOutputStream(File);
            ObjectOutputStream ObjectOut = new ObjectOutputStream(FileOut);
            ObjectOut.writeObject(Info);
            FileOut.close();
            ObjectOut.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    public void Load() {
        Gameinfo Info = new Gameinfo(Player1, Player2,Turn);

        File file = new File("GameInfo.txt");
        try {
            if (file.exists()) {
                FileInputStream FileIn = new FileInputStream("save.txt");
                ObjectInputStream ObjectIn = new ObjectInputStream(FileIn);
                Info = (Gameinfo) ObjectIn.readObject();
                ObjectIn.close();
                FileIn.close();
                Player1 = Info.getPlayer1();
                Player2 = Info.getPlayer2();
                Turn = Info.getTurn();
            }
            else {
                System.out.println("First start a new game!");
                return;
            }
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        //Runner();

    }*/
}