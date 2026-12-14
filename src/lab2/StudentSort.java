package lab2;

import java.util.List;

public class StudentSort implements Sorting<Student> {
    @Override
    public void sort(List<Student> students) {
        if (students == null || students.size() <= 1) return;

        int n = students.size();

        for (int i = 0; i < n - 1; i++){
            int minIdx = i;

            for (int j = i + 1; j < n; j++) {
                if (students.get(j).getAge() < students.get(minIdx).getAge()) {
                    minIdx = j;
                }
            }

            if (minIdx != i) {
                Student temp = students.get(i);
                students.set(i, students.get(minIdx));
                students.set(minIdx, temp);
            }
        }

        for (int i = 1; i < n; i++) {
            Student current = students.get(i);
            int j = i - 1;

            while (j >= 0 && students.get(j).getName().compareTo(current.getName()) > 0) {
                students.set(j + 1, students.get(j));
                j--;
            }
            students.set(j + 1, current);
        }
    }
}