import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class Simulator extends JFrame {

    private JComboBox<String> playerBox;
    private JTextArea outputArea;

    private HashMap<String, Player> players = new HashMap<>();

    public Simulator() {

        setTitle("Softball Scenario Simulator");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        loadData();

        playerBox = new JComboBox<>(players.keySet().toArray(new String[0]));

        JButton simulateButton = new JButton("Simulate At-Bat");

        outputArea = new JTextArea();
        outputArea.setEditable(false);

        JPanel topPanel = new JPanel();

        topPanel.add(new JLabel("Select Player:"));
        topPanel.add(playerBox);
        topPanel.add(simulateButton);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        simulateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                simulateScenario();
            }
        });

        setVisible(true);
    }

    private void loadData() {

        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("src\\batting2021.csv"));

            String line = br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                String name = data[0];

                double ba = Double.parseDouble(data[2]);

                int hr = Integer.parseInt(data[13]);
                int strikeouts = Integer.parseInt(data[17]);
                int walks = Integer.parseInt(data[16]);

                players.put(name,
                        new Player(name, ba, hr, strikeouts, walks));
            }

            br.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading CSV:\n" + e.getMessage());
        }
    }

    private void simulateScenario() {

        String selected = (String) playerBox.getSelectedItem();

        Player p = players.get(selected);

        Random rand = new Random();

        double chance = rand.nextDouble();

        String result;

        if (chance < p.getBA()) {
            result = "HIT!";
        } else if (chance < p.getBA() + 0.10) {
            result = "Walk";
        } else {
            result = "Strikeout";
        }

        outputArea.append(
                "\nPlayer: " + p.getName() +
                "\nBatting Average: " + p.getBA() +
                "\nHome Runs: " + p.getHR() +
                "\nOutcome: " + result +
                "\n----------------------------\n");
    }

    public static void main(String[] args) {
        new Simulator();
    }
}

