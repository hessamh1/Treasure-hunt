import java.util.Random;
import java.util.Scanner;

public class Player extends Entity {

    private final Random random = new Random();
    private final Scanner input = new Scanner(System.in);

    private int x;
    private int y;
    private int score;
    private int hp;
    private int longJumpCount;
    private int destructionCount;
    private int spawnTrapCount;
    private String lastTurnAction;

    public Player(int x, int y, String tag, boolean destroyable, int score, int hp,
                  int longJumpCount, int destructionCount, int spawnTrapCount) {
        super(tag, destroyable);
        this.x = x;
        this.y = y;
        this.score = score;
        this.hp = hp;
        this.longJumpCount = longJumpCount;
        this.destructionCount = destructionCount;
        this.spawnTrapCount = spawnTrapCount;
    }

    public Player() {
        super("", false);
    }


    public int getX() { return x; }
    public int getY() { return y; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public int getHP() { return hp; }
    public void setHP(int hp) { this.hp = hp; }
    public int getLongJumpCount() { return longJumpCount; }
    public void setLongJumpCount(int longJumpCount) { this.longJumpCount = longJumpCount; }
    public int getDestructionCount() { return destructionCount; }
    public void setDestructionCount(int destructionCount) { this.destructionCount = destructionCount; }
    public int getSpawnTrapCount() { return spawnTrapCount; }
    public void setSpawnTrapCount(int spawnTrapCount) { this.spawnTrapCount = spawnTrapCount; }

    public String getLastTurnAction() {
        return (lastTurnAction == null) ? "Game has just Started." : lastTurnAction;
    }

    public void setLastTurnAction(String lastTurnAction) {
        this.lastTurnAction = lastTurnAction;
    }

    public String getAbilities() {
        return "Destruction: " + getDestructionCount() +
                " | Long Jump: " + getLongJumpCount() +
                " | Spawn Trap: " + getSpawnTrapCount();
    }


    public void move(Object[][] gameTiles, String directionKey) {
        int step = directionKey.endsWith("J") ? 2 : 1;
        if (step == 2 && longJumpCount <= 0) return;

        int[] delta = getDirectionDelta(directionKey);
        int targetX = x + (delta[0] * step);
        int targetY = y + (delta[1] * step);

        if (!isValidTile(gameTiles, targetX, targetY)) {
            System.out.println("Cannot move outside gametiles");
            return;
        }

        Object targetTile = gameTiles[targetY][targetX];

        if (targetTile instanceof Breakablewall || targetTile instanceof Unbreakablewall) {
            play(gameTiles);
            return;
        }

        executeMove(gameTiles, targetX, targetY, targetTile);

        if (step == 2) {
            longJumpCount--;
        }
    }

    private void executeMove(Object[][] gameTiles, int targetX, int targetY, Object targetTile) {
        int oldX = x, oldY = y;

        if (targetTile == null) {
            updatePlayerPosition(gameTiles, targetX, targetY);
            setLastTurnAction(this + " moved from [" + oldY + "][" + oldX + "] to [" + y + "][" + x + "].");
        } else if (targetTile instanceof Treasure) {
            score += 10;
            ((Treasure) targetTile).reSpawn(gameTiles);
            updatePlayerPosition(gameTiles, targetX, targetY);
            setLastTurnAction(this + " picked up treasure and obtained +10 Scores.");
        } else if (targetTile instanceof Tnt) {
            applyDamageAndMove(gameTiles, targetX, targetY, 15, 3);
        } else if (targetTile instanceof Bomb) {
            applyDamageAndMove(gameTiles, targetX, targetY, 10, 2);
        } else if (targetTile instanceof Mousetrap) {
            applyDamageAndMove(gameTiles, targetX, targetY, 5, 1);
        } else if (targetTile == gameTiles[9][7] || targetTile == gameTiles[0][2]) {
            handlePortal(gameTiles, targetTile);
        } else if (targetTile instanceof Spin) {
            handleSpin(gameTiles, targetX, targetY);
        }
    }


    private int[] getDirectionDelta(String key) {
        return switch (key.toUpperCase()) {
            case "L", "LJ", "LE", "LT" -> new int[]{-1, 0};
            case "R", "RJ", "RE", "RT" -> new int[]{1, 0};
            case "U", "UJ", "UE", "UT" -> new int[]{0, -1};
            case "D", "DJ", "DE", "DT" -> new int[]{0, 1};
            default -> new int[]{0, 0};
        };
    }

    private boolean isValidTile(Object[][] gameTiles, int targetX, int targetY) {
        return targetY >= 0 && targetY < gameTiles.length &&
                targetX >= 0 && targetX < gameTiles[0].length;
    }

    private void updatePlayerPosition(Object[][] gameTiles, int newX, int newY) {
        gameTiles[y][x] = null;
        this.x = newX;
        this.y = newY;
        gameTiles[y][x] = this;
    }

    private void applyDamageAndMove(Object[][] gameTiles, int targetX, int targetY, int scorePenalty, int hpPenalty) {
        this.score -= scorePenalty;
        this.hp -= hpPenalty;
        updatePlayerPosition(gameTiles, targetX, targetY);
        setLastTurnAction(this + " stepped on trap! Lost " + scorePenalty + " Scores and " + hpPenalty + " HP.");
    }

    private void handlePortal(Object[][] gameTiles, Object targetTile) {
        boolean isBottomPortal = (targetTile == gameTiles[9][7]);
        int[][] targetSpots = isBottomPortal ? new int[][]{{0, 1}, {0, 3}, {1, 2}} : new int[][]{{9, 8}, {9, 6}, {8, 7}};

        int startIndex = random.nextInt(3);
        for (int i = 0; i < 3; i++) {
            int index = (startIndex + i) % 3;
            int py = targetSpots[index][0];
            int px = targetSpots[index][1];

            if (gameTiles[py][px] == null) {
                updatePlayerPosition(gameTiles, px, py);
                break;
            }
        }

        if (isBottomPortal) {
            gameTiles[9][7] = new Portal(7, 9, "PRT", false);
        } else {
            gameTiles[0][2] = new Portal(2, 0, "PRT", false);
        }
    }

    private void handleSpin(Object[][] gameTiles, int targetX, int targetY) {
        ((Spin) gameTiles[targetY][targetX]).reSpin(gameTiles);
        updatePlayerPosition(gameTiles, targetX, targetY);

        int spinNum = random.nextInt(7);
        switch (spinNum) {
            case 0 -> longJumpCount++;
            case 1 -> spawnTrapCount++;
            case 2 -> destructionCount++;
            case 3 -> spawnRandomTraps(gameTiles, 3);
            case 4 -> clearRandomTraps(gameTiles, 3);
            case 5 -> { if (getTag().equals("PL1")) updatePlayerPosition(gameTiles, 9, 0); }
            case 6 -> { if (getTag().equals("PL2")) updatePlayerPosition(gameTiles, 0, 9); }
        }
    }

    private void spawnRandomTraps(Object[][] gameTiles, int count) {
        int spawned = 0;
        while (spawned < count) {
            int rx = random.nextInt(10);
            int ry = random.nextInt(10);
            if (gameTiles[ry][rx] == null) {
                gameTiles[ry][rx] = new Tnt(rx, ry, "TNT", false);
                spawned++;
            }
        }
    }

    private void clearRandomTraps(Object[][] gameTiles, int count) {
        int cleared = 0;
        for (int i = 0; i < 100 && cleared < count; i++) {
            int rx = random.nextInt(10);
            int ry = random.nextInt(10);
            if (gameTiles[ry][rx] instanceof Bomb || gameTiles[ry][rx] instanceof Mousetrap || gameTiles[ry][rx] instanceof Tnt) {
                gameTiles[ry][rx] = null;
                cleared++;
            }
        }
    }


    public void destroy(Object[][] gameTiles, String directionKey) {
        if (destructionCount <= 0) return;

        int[] delta = getDirectionDelta(directionKey);
        int targetX = x + delta[0];
        int targetY = y + delta[1];

        if (isValidTile(gameTiles, targetX, targetY)) {
            Object target = gameTiles[targetY][targetX];
            if (target instanceof Mousetrap || target instanceof Bomb || target instanceof Breakablewall) {
                gameTiles[targetY][targetX] = null;
            }
        }
        destructionCount--;
    }

    public void spawnTrap(Object[][] gameTiles, String directionKey) {
        if (spawnTrapCount <= 0) return;

        int[] delta = getDirectionDelta(directionKey);
        int targetX = x + delta[0];
        int targetY = y + delta[1];

        if (isValidTile(gameTiles, targetX, targetY) && gameTiles[targetY][targetX] == null) {
            int rand = random.nextInt(3);
            gameTiles[targetY][targetX] = switch (rand) {
                case 0 -> new Tnt(targetX, targetY, "TNT", false);
                case 1 -> new Bomb(targetX, targetY, "BMB", true);
                default -> new Mousetrap(targetX, targetY, "MST", true);
            };
        }
        spawnTrapCount--;
    }


    public void play(Object[][] gameTiles) {
        while (true) {
            String choice = input.nextLine().trim().toUpperCase();

            if (choice.equals("Z")) {
                System.exit(0);
            }

            if (choice.endsWith("J") || choice.length() == 1) {
                move(gameTiles, choice);
                break;
            } else if (choice.endsWith("E")) {
                destroy(gameTiles, choice);
                break;
            } else if (choice.endsWith("T")) {
                spawnTrap(gameTiles, choice);
                break;
            }
        }
    }
}