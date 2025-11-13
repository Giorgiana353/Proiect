public class Rect {
    Position pos;
    Size size;

    public Rect(Position pos, Size size) {
        this.pos = pos;
        this.size = size;
    }

    public boolean intersects(Rect other) {
        int ax1 = pos.x;
        int ay1 = pos.y;
        int ax2 = pos.x + size.width;
        int ay2 = pos.y + size.height;

        int bx1 = other.pos.x;
        int by1 = other.pos.y;
        int bx2 = other.pos.x + other.size.width;
        int by2 = other.pos.y + other.size.height;

        return ax1 < bx2 && ax2 > bx1 && ay1 < by2 && ay2 > by1;
    }
}
