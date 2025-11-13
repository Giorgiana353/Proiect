public class Character extends GameObject {

    private String race;
    private int age;

    public Character(String name, String race, int age) {

        super(name, new Position(0, 0), new Size(1, 1));
        this.race = race;
        this.age = age;
    }

    public boolean moveTo(int x, int y, Board board) {
        Position oldPos = this.position;
        this.position = new Position(x, y);

        if (!board.canPlace(this)) {

            this.position = oldPos;
            System.out.println("Nu pot muta personajul " + name + " la (" + x + "," + y + ")");
            return false;
        }
        return true;
    }

    @Override
    public String renderInfo() {
        return "Character '" + name + "' (" + race + ", age=" + age + ")" +
               " at " + position +
               " size=" + size;
    }
}
