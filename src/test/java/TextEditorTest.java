import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TextEditorTest {

    @Test
    void shouldRestorePreviousState() {
        TextEditor editor = new TextEditor();
        History history = new History();

        editor.type("Hello ");
        history.push(editor.saveState());

        editor.type("World!");
        history.push(editor.saveState());

        editor.type(" This will be removed.");

        assertEquals("Hello World! This will be removed.", editor.getText());

        // Undo last change
        editor.restoreState(history.pop());

        assertEquals("Hello World!", editor.getText());

        // Undo second change
        editor.restoreState(history.pop());

        assertEquals("Hello ", editor.getText());
    }
}
