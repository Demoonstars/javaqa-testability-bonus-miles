public class BonusMilesService {
    public int calculate(int price) {
        int rublesPerMile = 20; // рублей за одну бонусную милю
        int miles = price / rublesPerMile;
        return miles;
    }
}
