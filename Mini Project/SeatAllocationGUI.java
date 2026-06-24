import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class SeatAllocationGUI extends JFrame {

    private JTextArea outputArea;

    public SeatAllocationGUI() {

        setTitle("Exam Seat Allocation System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton loadButton =
                new JButton("Load CSV & Allocate Seats");

        outputArea = new JTextArea();
        outputArea.setEditable(false);

        JScrollPane scrollPane =
                new JScrollPane(outputArea);

        loadButton.addActionListener(e -> allocateSeats());

        add(loadButton, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        setVisible(true);
    }

    private void allocateSeats() {

        java.util.List<Student> students =
                new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader("students.csv"));

            br.readLine();

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                students.add(
                        new Student(
                                data[0],
                                data[1],
                                data[2]));
            }

            br.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading CSV file");

            return;
        }

        java.util.List<Student> allocated =
                SeatAllocator.allocateSeats(students);

        outputArea.setText("");

        int cols = 3;

        outputArea.append(
                "EXAM SEAT ALLOCATION\n\n");

        for (int i = 0; i < allocated.size(); i++) {

            String row =
                    String.valueOf(
                            (char) ('A' + (i / cols)));

            int col =
                    (i % cols) + 1;

            String seatNo =
                    row + col;

            outputArea.append(
                    seatNo + " : "
                            + allocated.get(i).getName()
                            + " ("
                            + allocated.get(i).getBranch()
                            + ")\n");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(
                SeatAllocationGUI::new);
    }
}
