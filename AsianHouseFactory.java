public class AsianHouseFactory implements HouseFactory {

    @Override
    public House createHouse(String name, Position position, Size size) {
        return new House(name, position, size, "bamboo", "curved roof");
    }
}
