public class TextEditor {

    private String text = "";

    public void type(String newText) {
        this.text += newText;
    }

    public String getText() {
        return this.text;
    }

    public TextMemento saveState() {
        return new TextMemento(this.text);
    }

    public void restoreState(TextMemento memento) {
        this.text = memento.getState();
    }
}
