import java.util.Random;

public class SceneBuilder {

    public static void addHouses(Board board, SceneType type, int count) {
        Random random = new Random();
        HouseFactory factory;

        switch (type) {
            case ASIAN:
                factory = new AsianHouseFactory();
                break;
            case AFRICAN:
                factory = new AfricanHouseFactory();
                break;
            default:
                factory = new EuropeanHouseFactory();
                break;
        }

        int created = 0;
        int tries = 0;

        while (created < count && tries < count * 20) {
            tries++;

            int houseWidth = 4;
            int houseHeight = 4;

            int x = random.nextInt(Math.max(1, boardWidth(board) - houseWidth));
            int y = random.nextInt(Math.max(1, boardHeight(board) - houseHeight));

            Position pos = new Position(x, y);
            Size size = new Size(houseWidth, houseHeight);
            House house = factory.createHouse("House" + (created + 1), pos, size);

            if (board.canPlace(house)) {
                board.addObject(house);
                created++;
            }
        }
    }

    private static int boardWidth(Board b) {
        try {
            java.lang.reflect.Field f = Board.class.getDeclaredField("width");
            f.setAccessible(true);
            return f.getInt(b);
        } catch (Exception e) {
            return 50;
        }
    }

    private static int boardHeight(Board b) {
        try {
            java.lang.reflect.Field f = Board.class.getDeclaredField("height");
            f.setAccessible(true);
            return f.getInt(b);
        } catch (Exception e) {
            return 50;
        }
    }
}
