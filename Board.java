import java.util.ArrayList;
import java.util.List;

public class Board {

    private int width;
    private int height;
    private List<GameObject> objects = new ArrayList<>();

    public Board(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void addObject(GameObject obj) {
        objects.add(obj);
    }

    public List<GameObject> getObjects() {
        return objects;
    }

    private boolean insideBoard(GameObject obj) {
        return obj.position.x >= 0 &&
               obj.position.y >= 0 &&
               obj.position.x + obj.size.width <= width &&
               obj.position.y + obj.size.height <= height;
    }

    public boolean canPlace(GameObject obj) {
        if (!insideBoard(obj)) {
            return false;
        }

        for (GameObject other : objects) {
            if (other == obj) continue;
            if (obj.getBounds().intersects(other.getBounds())) {
                return false;
            }
        }
        return true;
    }

    public boolean canPlaceGroup(Group group) {
        if (!insideBoard(group)) {
            return false;
        }

        // verificam dreptunghiul grupului cu restul obiectelor
        for (GameObject other : objects) {
            if (other == group) continue;
            if (group.getBounds().intersects(other.getBounds())) {
                return false;
            }
        }

        // verificam si fiecare membru
        for (Character c : group.getMembers()) {
            if (!insideBoard(c)) return false;
            for (GameObject other : objects) {
                if (other == group || other == c) continue;
                if (c.getBounds().intersects(other.getBounds())) {
                    return false;
                }
            }
        }
        return true;
    }

    public void render() {
        System.out.println("=== BOARD RENDER ===");
        for (GameObject obj : objects) {
            System.out.println(obj.renderInfo());
            if (obj instanceof Group) {
                Group g = (Group) obj;
                for (Character c : g.getMembers()) {
                    System.out.println("   - " + c.renderInfo());
                }
            }
        }
    }
}
