public class House extends GameObject {

    private String material;
    private String roof;

    public House(String name, Position position, Size size, String material, String roof) {
        super(name, position, size);
        this.material = material;
        this.roof = roof;
    }

    @Override
    public String renderInfo() {
        return "House '" + name + "' at " + position +
               " size=" + size +
               " material=" + material +
               " roof=" + roof;
    }
}
