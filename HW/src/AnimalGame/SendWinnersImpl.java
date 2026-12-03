package AnimalGame;

import AnimalGame.Animals.Animal;

public class SendWinnersImpl implements ISendWinners {
    @Override
    public void send(Animal[] winners) {
        for (int i = 0; i < winners.length; i++) {
            if (winners[i] != null) {
                System.out.println(winners[i].getName());
            }
        }
    }
}
