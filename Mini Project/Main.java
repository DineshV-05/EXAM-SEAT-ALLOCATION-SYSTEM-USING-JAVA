import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader("students.csv"));

            String line;

            // Skip header row
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                String rollNo = data[0];
                String name = data[1];
                String branch = data[2];

                students.add(
                        new Student(
                                rollNo,
                                name,
                                branch));
            }

            br.close();

        } catch (Exception e) {

            System.out.println(
                    "Error reading file: "
                            + e.getMessage());

            return;
        }

        List<Student> allocated =
                SeatAllocator.allocateSeats(students);

        System.out.println("\n=================================");
        System.out.println("     EXAM SEAT ALLOCATION");
        System.out.println("=================================\n");

        int cols = 3;

        for (int i = 0; i < allocated.size(); i++) {

            String row =
                    String.valueOf((char) ('A' + (i / cols)));

            int col =
                    (i % cols) + 1;

            String seatNo = row + col;

            System.out.printf(
                    "%-30s",
                    seatNo + " : "
                            + allocated.get(i).getName()
                            + " ("
                            + allocated.get(i).getBranch()
                            + ")"
            );

            if ((i + 1) % cols == 0) {
                System.out.println();
            }
        }

        System.out.println("\n\nAllocation Completed Successfully!");
    }
}