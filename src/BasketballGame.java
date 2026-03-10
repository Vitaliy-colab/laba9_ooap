import java.util.*;

class BasketballGame implements IGameSubject {
    private List<IGameObserver> observers = new ArrayList<>();
    private Map<String, Integer> playersFatigue = new HashMap<>();

    public BasketballGame() {
        // Початковий склад команди
        playersFatigue.put("Гравець №1", 0);
        playersFatigue.put("Гравець №2", 0);
        playersFatigue.put("Гравець №3", 0);
        playersFatigue.put("Гравець №4", 0);
        playersFatigue.put("Гравець №5", 0);
    }

    @Override
    public void addObserver(IGameObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(IGameObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String playerName, int fatigueLevel) {
        for (IGameObserver observer : observers) {
            observer.onPlayerFatigued(playerName, fatigueLevel);
        }
    }

    // Симуляція ігрового процесу та зростання втоми
    public void playQuarter(int quarterNumber) {
        System.out.println("\n--- Чверть " + quarterNumber + " почалася ---");
        Random random = new Random();

        // Створюємо копію списку гравців для ітерації, щоб уникнути помилки при заміні
        List<String> currentPlayers = new ArrayList<>(playersFatigue.keySet());

        for (String player : currentPlayers) {
            // Отримуємо поточну втому (перевірка на null, бо гравець міг бути вже замінений)
            Integer fatigue = playersFatigue.get(player);
            if (fatigue == null) continue;

            int fatigueIncrease = random.nextInt(40);
            int currentFatigue = fatigue + fatigueIncrease;
            playersFatigue.put(player, currentFatigue);

            System.out.println(player + " | Поточна втома: " + currentFatigue + "%");

            // Сповіщаємо менеджера (Спостерігача)
            notifyObservers(player, currentFatigue);
        }
    }

    public void substitutePlayer(String tiredPlayer, String freshPlayer) {
        playersFatigue.remove(tiredPlayer);
        playersFatigue.put(freshPlayer, 0); // Новий гравець не втомлений
        System.out.println("[ГРА]: Заміна проведена! " + freshPlayer + " вийшов замість " + tiredPlayer);
    }
}