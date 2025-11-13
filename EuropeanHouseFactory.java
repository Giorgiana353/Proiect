public class EuropeanHouseFactory implements HouseFactory {

    @Override
    public House createHouse(String name, Position position, Size size) {
        return new House(name, position, size, "concrete", "standard roof");
    }
}
