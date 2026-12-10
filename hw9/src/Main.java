public class Main {

    public static String findBestStudent(Student[] students) {
        Student bestStudent = students[0];

        for (int i = 1; i < students.length; i++) {
            if (students[i].getAverageGrade() > bestStudent.getAverageGrade()) {
                bestStudent = students[i];
            }
        }

        return bestStudent.getFirstName() + " " + bestStudent.getLastName();
    }

    public static void main(String[] args) {

        Student[] students = new Student[5];

        students[0] = new Student("Giorgi", "Beridze", 19, 2, 91.5);
        students[1] = new Student("Nika", "Kapanadze", 20, 3, 95.0);
        students[2] = new Student("Ana", "Maisuradze", 18, 1, 98.5);
        students[3] = new Student("Luka", "Gelashvili", 21, 4, 87.0);
        students[4] = new Student("Mariam", "Chikovani", 19, 2, 93.0);

        System.out.println("Best student: " + findBestStudent(students));

        WeatherForecast forecast = new WeatherForecast(
                "Tbilisi", 15.5, 20, false, false, true
        );

        forecast.printForecast();

        System.out.println("Should go for a walk: " + forecast.shouldGoForWalk());
    }
}