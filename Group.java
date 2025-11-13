import java.util.ArrayList;
import java.util.List;

public class Group extends GameObject {

    private List<Character> members = new ArrayList<>();

    public Group(String name) {
        super(name, new Position(0, 0), new Size(0, 0));
    }

    public void addMember(Character c) {
        members.add(c);
        recalcBounds();
    }

    public List<Character> getMembers() {
        return members;
    }

    private void recalcBounds() {
        if (members.isEmpty()) {
            position = new Position(0, 0);
            size = new Size(0, 0);
            return;
        }

        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;

        for (Character c : members) {
            int x1 = c.getPosition().x;
            int y1 = c.getPosition().y;
            int x2 = x1 + c.getSize().width;
            int y2 = y1 + c.getSize().height;

            if (x1 < minX) minX = x1;
            if (y1 < minY) minY = y1;
            if (x2 > maxX) maxX = x2;
            if (y2 > maxY) maxY = y2;
        }

        position = new Position(minX, minY);
        size = new Size(maxX - minX, maxY - minY);
    }

    public boolean moveTo(int x, int y, Board board) {
        int dx = x - position.x;
        int dy = y - position.y;

        ArrayList<Position> oldPositions = new ArrayList<>();
        for (Character c : members) {
            oldPositions.add(c.getPosition());
        }

        for (Character c : members) {
            Position p = c.getPosition();
            c.position = p.moveBy(dx, dy);
        }
        recalcBounds();

        if (!board.canPlaceGroup(this)) {

            for (int i = 0; i < members.size(); i++) {
                members.get(i).position = oldPositions.get(i);
            }
            recalcBounds();
            System.out.println("Nu pot muta grupul " + name + " la (" + x + "," + y + ")");
            return false;
        }

        return true;
    }

    @Override
    public String renderInfo() {
        return "Group '" + name + "' at " + position +
               " size=" + size +
               " members=" + members.size();
    }
}
