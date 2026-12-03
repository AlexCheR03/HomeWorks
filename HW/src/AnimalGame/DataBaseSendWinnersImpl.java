package AnimalGame;

import AnimalGame.Animals.Animal;

public class DataBaseSendWinnersImpl implements ISendWinners{

    @Override
    public void send(Animal[] winners) {
        for (int i = 0; i < winners.length; i++) {
            //database logic...
            //database logic...
            //database logic...
            //database logic...
            //database logic...
            //database logic...
            if (winners[i] != null)
                System.out.println("Data base was updated.\nStatus-code: 200");
        }
    }
}
