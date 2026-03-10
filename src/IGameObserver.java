// Інтерфейс спостерігача (Менеджера)
interface IGameObserver {
    void onPlayerFatigued(String playerName, int fatigueLevel);
}

// Інтерфейс суб'єкта (Гри)
interface IGameSubject {
    void addObserver(IGameObserver observer);
    void removeObserver(IGameObserver observer);
    void notifyObservers(String playerName, int fatigueLevel);
}