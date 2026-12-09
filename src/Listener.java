import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


class Listener implements ActionListener {
    int countWords;
    int countSymbols;
    String buffer;
    private final Notepad note;

    Listener(Notepad note) {
        this.note = note;
    }

    public void actionPerformed(ActionEvent e) {
        String text = note.textArea.getText();
        countSymbols = text.length();
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                countWords++;
            }

        }

        note.textField.setText("Words " + this.countWords + " Symbols " + this.countSymbols);
        countSymbols = 0;
        switch (e.getActionCommand()) {
            case "Copy": buffer = note.textArea.getSelectedText();break;
            case "Paste":note.textArea.setText(buffer);break;
            case "Delete":note.textArea.replaceSelection("");break;
            case "Create":note.textArea.setText("");break;
            }

        }
    }


