package AnimalGame;

public class Main {
    public static void main(String[] args) {
        Game game = new Game(new SendWinnersImpl(), new DataBaseSendWinnersImpl());

        game.startGame();
    }
}
