package practica5;
import java.util.Comparator;

public class sorting {

    public static void main(String[] args) {
        System.out.println("ПРАКТИКА 5. СОРТИРОВКИ\n");

        Student[] students = {
                new Student("Иванов", 3.5),
                new Student("Петров", 4.8),
                new Student("Сидоров", 4.2),
                new Student("Козлов", 5.0),
                new Student("Смирнов", 3.9)
        };

        // Задание 1: Сортировка вставками
        System.out.println("Задание 1: Сортировка вставками (по ID)");
        Student[] studentsForInsertion = students.clone();
        insertionSort(studentsForInsertion);
        printArray(studentsForInsertion);

        // Задание 2: Быстрая сортировка по GPA
        System.out.println("\nЗадание 2: Быстрая сортировка по GPA (по убыванию)");
        Student[] studentsForQuick = students.clone();
        SortingStudentsByGPA gpaComparator = new SortingStudentsByGPA();
        quickSort(studentsForQuick, 0, studentsForQuick.length - 1, gpaComparator);
        printArray(studentsForQuick);

        // Задание 3: Сортировка слиянием двух списков
        System.out.println("\nЗадание 3: Сортировка слиянием (Merge Sort)");
        Student[] list1 = {
                new Student("Алексеев", 4.0),
                new Student("Борисов", 3.2)
        };
        Student[] list2 = {
                new Student("Волков", 4.9),
                new Student("Григорьев", 3.8)
        };
        Student[] merged = mergeSort(list1, list2);
        printArray(merged);

        System.out.println("\nЗадание 4: Реализация Comparable");
        System.out.println("Класс Student реализует интерфейс Comparable и сортируется по ID.");
    }

    // Задание 4: Реализация
    static class Student implements Comparable<Student> {
        private static int nextId = 1;
        private int idNumber;
        private String name;
        private double gpa;

        public Student(String name, double gpa) {
            this.idNumber = nextId++;
            this.name = name;
            this.gpa = gpa;
        }

        public String getName() { return name; }
        public double getGpa() { return gpa; }
        public int getIdNumber() { return idNumber; }

        // Задание 4: Реализация метода compareTo
        @Override
        public int compareTo(Student other) {
            return Integer.compare(this.idNumber, other.idNumber);
        }

        @Override
        public String toString() {
            return "ID:" + idNumber + " " + name + " (GPA: " + gpa + ")";
        }
    }

    // Задание 1: Сортировка вставками
    public static void insertionSort(Student[] array) {
        for (int i = 1; i < array.length; i++) {
            Student key = array[i];
            int j = i - 1;

            // Используем compareTo для сравнения элементов
            while (j >= 0 && array[j].compareTo(key) > 0) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
        }
    }

    // Задание 2: Класс SortingStudentsByGPA
    static class SortingStudentsByGPA implements Comparator<Student> {
        @Override
        public int compare(Student s1, Student s2) {
            return Double.compare(s2.getGpa(), s1.getGpa());
        }
    }

    public static void quickSort(Student[] array, int low, int high, Comparator<Student> comparator) {
        if (low < high) {
            int pi = partition(array, low, high, comparator);
            quickSort(array, low, pi - 1, comparator);
            quickSort(array, pi + 1, high, comparator);
        }
    }

    private static int partition(Student[] array, int low, int high, Comparator<Student> comparator) {
        Student pivot = array[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (comparator.compare(array[j], pivot) <= 0) {
                i++;
                Student temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        Student temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        return i + 1;
    }

    // Задание 3: Сортировка слиянием (Merge Sort)
    public static Student[] mergeSort(Student[] list1, Student[] list2) {
        Student[] result = new Student[list1.length + list2.length];
        int i = 0, j = 0, k = 0;

        while (i < list1.length && j < list2.length) {
            if (list1[i].getName().compareTo(list2[j].getName()) < 0) {
                result[k++] = list1[i++];
            } else {
                result[k++] = list2[j++];
            }
        }

        while (i < list1.length) {
            result[k++] = list1[i++];
        }

        while (j < list2.length) {
            result[k++] = list2[j++];
        }

        return result;
    }

    public static void printArray(Student[] array) {
        for (Student s : array) {
            System.out.println(s);
        }
    }
}