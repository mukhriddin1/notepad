import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


class Listener implements ActionListener {
    int countWords;

    int countSymbols;
    private final Notepad  note;
    Listener(Notepad note) {
        this.note = note;
    }

    public void actionPerformed(ActionEvent e) {
        String text = note.textArea.getText();

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                countWords++;
            }
            countSymbols++;
        }

        note.textField.setText("Words " + this.countWords + " Simbols " + this.countSymbols);
    }
}


