package AnimalGame;

import AnimalGame.Animals.*;

public class Game {
    public static int fieldWidth = 999;
    public static int fieldHeight = 999;

    private int countGamer = 4;
    private int[] rect = {200, 200, 300, 270};

    private Animal[] gamers;
    private ISendWinners sendWinners;
    private ISendWinners dataBaseSend;

    public Game(ISendWinners sendWinners, ISendWinners dataBaseSend) {
        gamers = new Animal[countGamer];
        gamers[0] = new Snake("Python", 500, 0);
        gamers[1] = new Somebody("somebody", 500, 0);
        gamers[2] = new Hare("BucksBunny", 500, 0);
        gamers[3] = new Crab("StupidBuzz", 500, 0);

        this.sendWinners = sendWinners;
        this.dataBaseSend = dataBaseSend;
    }

    //процесс игры
    public void startGame() {
        boolean isWinners = false;

        while (!isWinners) {
            for (int i = 0; i < countGamer; i++) {
                gamers[i].move();
            }

            Animal[] winners = getWinner();

            //проверка winners на наличие not null cells
            for (int i = 0; i < countGamer; i++) {
                if (winners[i] != null) {
                    isWinners = true;
                }
            }
            sendWinners.send(winners);
            dataBaseSend.send(winners);

        }
    }

    //проверка на победителя (сравнение акутального положения и выигрышного)
    private Animal[] getWinner() {
        Animal[] winners = new Animal[countGamer];
        for (int i = 0; i < countGamer; i++) {
            //если выполняется условие, что игрок попал в конечное поле, то заносим в winners
            if (gamers[i].getXPos() > rect[0] && gamers[i].getXPos() < rect[2] &&
                    gamers[i].getYPos() > rect[1] && gamers[i].getYPos() < rect[3]) {
                winners[i] = gamers[i];
            }
        }
        return winners;
    }

}
