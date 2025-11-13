public class Main {

    public static void main(String[] args) {

        Board board = new Board(60, 40);

        SceneType sceneType = SceneType.EUROPEAN;

        SceneBuilder.addHouses(board, sceneType, 5);

        Character p1 = new Character("Giorgi", "HUMAN", 25);
        Character p2 = new Character("Bob", "ELF", 120);

        board.addObject(p1);
        board.addObject(p2);

        Group g1 = new Group("Grupa1");
        g1.addMember(p1);
        g1.addMember(p2);
        board.addObject(g1);

        p1.moveTo(2, 2, board);
        p2.moveTo(3, 2, board);

        g1.moveTo(10, 5, board);

        board.render();
    }
}
