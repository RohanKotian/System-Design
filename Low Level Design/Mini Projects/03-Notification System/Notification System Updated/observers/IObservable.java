package observers;

// Observer Design Pattern
public interface IObservable{
    void addObserver(IObserver observer);
    void removeObserver(IObserver observer);
    void notifyObservers();
}
