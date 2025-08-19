public class Main {
    public static void main(String[] args) {

        BonusMilesService bonuses = new BonusMilesService();
        int ticketPrice = 13676;

        System.out.println("Бонусных миль начислено: " + bonuses.calculate(ticketPrice));
    }
}