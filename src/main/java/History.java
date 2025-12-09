import java.util.ArrayList;
import java.util.List;

public class History {

    private List<TextMemento> states = new ArrayList<>();

    public void push(TextMemento memento) {
        states.add(memento);
    }

    public TextMemento pop() {
        if (states.isEmpty()) {
            return null;
        }
        return states.remove(states.size() - 1);
    }
}
