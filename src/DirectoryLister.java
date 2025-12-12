import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import static java.lang.System.exit;

public class DirectoryLister extends JFrame {
    private JPanel mainPnl;
    private JPanel contentPnl;
    private JPanel btnPnl;
    private JButton startBtn;
    private JButton exitBtn;
    private JTextArea textArea;
    private JScrollPane scrollPane;
    private JLabel titleLbl;

    public DirectoryLister() {
        mainPnl = new JPanel();
        mainPnl.setLayout(new BorderLayout());
        titleLbl = new JLabel("Recursive Directory Lister", SwingConstants.CENTER);
        titleLbl.setFont(new Font("Arial",Font.BOLD, 26));

        textArea = new JTextArea(25,15);
        scrollPane = new JScrollPane(textArea);

        mainPnl.add(titleLbl, BorderLayout.NORTH);
        mainPnl.add(scrollPane, BorderLayout.CENTER);

        createButtonPnl();
        mainPnl.add(btnPnl, BorderLayout.SOUTH);

        add(mainPnl);

        setTitle("Recursive Directory Lister");
        setVisible(true);
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void createButtonPnl(){
        btnPnl = new JPanel();
        startBtn = new JButton("Start");
        exitBtn = new JButton("Quit");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startBtn);
        buttonPanel.add(exitBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        startBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                chooseDirectoryAndListFiles();
            }
        });

        exitBtn.addActionListener((ActionEvent e) -> exit(0));

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void chooseDirectoryAndListFiles() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedDirectory = fileChooser.getSelectedFile();
            listFiles(selectedDirectory);
        }
    }

    private void listFiles(File directory) {
        textArea.setText("");
        listFilesRecursive(directory, "");
    }

    private void listFilesRecursive(File file, String indent) {
        if (file.isDirectory()) {
            textArea.append(indent + "Directory: " + file.getName() + "\n");
            File[] files = file.listFiles();
            if (files != null) {
                for (File f : files) {
                    listFilesRecursive(f, indent + "    ");
                }
            }
        } else {
            textArea.append(indent + "File: " + file.getName() + "\n");
        }
    }
}
