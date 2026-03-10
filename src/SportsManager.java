class SportsManager implements IGameObserver {
    private String name;
    private BasketballGame game;
    private int reserveCounter = 6; // Номери запасних гравців

    public SportsManager(String name, BasketballGame game) {
        this.name = name;
        this.game = game;
    }

    @Override
    public void onPlayerFatigued(String playerName, int fatigueLevel) {
        // Менеджер реагує, якщо втома перевищує 70%
        if (fatigueLevel > 70) {
            System.out.println("[МЕНЕДЖЕР " + name + "]: " + playerName + " занадто втомився (" + fatigueLevel + "%). Потрібна заміна!");
            String newPlayer = "Гравець №" + (reserveCounter++);
            game.substitutePlayer(playerName, newPlayer);
        }
    }
}