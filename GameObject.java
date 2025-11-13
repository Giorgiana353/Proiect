public abstract class GameObject {

    protected String name;
    protected Position position;
    protected Size size;

    public GameObject(String name, Position position, Size size) {
        this.name = name;
        this.position = position;
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public Position getPosition() {
        return position;
    }

    public Size getSize() {
        return size;
    }

    public Rect getBounds() {
        return new Rect(position, size);
    }

    public abstract String renderInfo();
}
