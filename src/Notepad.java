import javax.swing.*;
import java.awt.*;

class Notepad {
    JTextField textField;
    JTextArea textArea;

    Notepad(){
        Listener con = new Listener(this);
        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        JMenu file = new JMenu("File");
        JMenuItem create = new JMenuItem("Create");
        file.add(create);
        create.addActionListener(con);
        JMenuItem save = new JMenuItem("Save");
        file.add(save);
        JMenuItem open = new JMenuItem("Open");
        file.add(open);
        JMenu edit = new JMenu("Edit");
        JMenuItem copy = new JMenuItem("Copy");
        edit.add(copy);
        copy.addActionListener(con);
        JMenuItem paste = new JMenuItem("Paste");
        edit.add(paste);
        paste.addActionListener(con);
        JMenuItem delete = new JMenuItem("Delete");
        edit.add(delete);
        delete.addActionListener(con);
        JMenuBar menuBar = new JMenuBar();
        menuBar.add(file);
        menuBar.add(edit);
        textField = new JTextField();
        JButton button = new JButton("Symbols");
        button.addActionListener(con);
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(textField, BorderLayout.CENTER);
        bottomPanel.add(button, BorderLayout.EAST);

            JFrame frame = new JFrame();
            frame.setSize(550, 500);
            frame.setLocation(50, 50);
            frame.add(bottomPanel, BorderLayout.SOUTH);
            frame.setJMenuBar(menuBar);
            frame.add(scrollPane, BorderLayout.CENTER);
            frame.setTitle("Notepad");
            frame.setVisible(true);
        }}
