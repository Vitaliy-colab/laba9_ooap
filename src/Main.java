public class Main {
    public static void main(String[] args) {
        // Створюємо суб'єкт (Гру)
        BasketballGame lakersGame = new BasketballGame();

        // Створюємо спостерігача (Менеджера)
        SportsManager manager = new SportsManager("Філ Джексон", lakersGame);

        // Реєструємо менеджера як спостерігача за грою
        lakersGame.addObserver(manager);

        // Моделюємо 4 чверті гри
        for (int i = 1; i <= 4; i++) {
            lakersGame.playQuarter(i);
            try {
                Thread.sleep(1000); // Пауза між чвертями
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("\nГра завершена.");
    }
}