import java.util.*;

public class SeatAllocator {

    public static List<Student> allocateSeats(List<Student> students) {

        Map<String, Queue<Student>> branchMap = new HashMap<>();

        for (Student s : students) {

            branchMap.putIfAbsent(
                    s.getBranch(),
                    new LinkedList<>());

            branchMap.get(
                    s.getBranch())
                    .add(s);
        }

        List<Student> allocated = new ArrayList<>();

        boolean studentsLeft = true;

        while (studentsLeft) {

            studentsLeft = false;

            for (String branch : branchMap.keySet()) {

                Queue<Student> queue =
                        branchMap.get(branch);

                if (!queue.isEmpty()) {

                    allocated.add(queue.poll());

                    studentsLeft = true;
                }
            }
        }

        return allocated;
    }
}