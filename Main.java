import java.util.Scanner;
import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.File;
import java.util.HashMap;

class Student {

    String name;
    int age;
    String major;

    Student(String name, int age, String major) {
        this.name = name;
        this.age = age;
        this.major = major;
    }
}

class Main {
    public static void studentlist(ArrayList<Student> students, Scanner input) {
        for (int i = 0; i < students.size(); i++) {
            System.out.print(i + 1);
            System.out.print(". ");

            System.out.print(students.get(i).name);
            System.out.print(", ");

            System.out.print(students.get(i).age);
            System.out.print(", ");

            System.out.print(students.get(i).major);

            System.out.println();
        }

        System.out.println();
    }

    public static Student studentadd(Scanner input) {
        input.nextLine();

        System.out.print("Name : ");
        String nama = input.nextLine();

        System.out.print("Age : ");

        int aga = 0;

        try {
            aga = input.nextInt();
        } catch (Exception e) {
            System.out.println("Age must be a number.");
            input.nextLine();
            return null;
        }

        input.nextLine();

        System.out.print("Major : ");
        String major = input.nextLine();

        return new Student(
                nama,
                aga,
                major);

    }

    public static void studentfind(HashMap<String, Student> studentMap, Scanner input) {

        input.nextLine();

        System.out.print("Search Name : ");
        String search = input.nextLine();
        Student found = studentMap.get(search);
        if (found != null) {
            System.out.println("FOUND !");
            System.out.print(found.name);
            System.out.print(", ");
            System.out.print(found.age);
            System.out.print(", ");
            System.out.print(found.major);
            System.out.println();
        } else {
            System.out.print("Not FOUND");
        }
    }

    public static void studentremove(HashMap<String, Student> studentMap, ArrayList<Student> students,
            Scanner input) {

        input.nextLine();

        System.out.print("Remove : ");
        String remove = input.nextLine();
        Student removename = studentMap.get(remove);

        if (removename == null) {
            System.out.println("Nope");
        } else {
            studentMap.remove(remove);
            students.remove(removename);
        }

    }

    public static void studentageupd(HashMap<String, Student> studentMap, ArrayList<Student> students, Scanner input) {

        input.nextLine();

        System.out.print("Update Age : ");
        String update = input.nextLine();
        Student updatename = studentMap.get(update);
        if (updatename != null) {
            System.out.print("Change into : ");
            int ageChange;

            try {
                ageChange = input.nextInt();
            } catch (Exception e) {
                System.out.println("Age must be a number.");
                input.nextLine();
                return;
            }
            updatename.age = ageChange;
        } else {
            System.out.println("Nope");
        }
    }

    public static void studentmajorupd(HashMap<String, Student> studentMap, ArrayList<Student> students,
            Scanner input) {

        input.nextLine();

        System.out.print("Update Major : ");
        String update = input.nextLine();
        Student majorupd = studentMap.get(update);

        if (majorupd == null) {
            System.out.println("Nope");
        } else {
            System.out.print("Change into : ");
            String updatemajor = input.nextLine();
            majorupd.major = updatemajor;
        }
    }

    public static void main(String[] args) throws Exception {

        ArrayList<Student> students = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        File file = new File("Studentfile.txt");

        Scanner reader = new Scanner(file);
        HashMap<String, Student> studentMap = new HashMap<>();
        if (file.exists()) {
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                System.out.println(line);
                String[] parts = line.split(",");
                String namee = parts[0];
                int agee = Integer.parseInt(parts[1]);
                String majorr = parts[2];
                Student s = new Student(namee, agee, majorr);
                students.add(s);
                studentMap.put(namee, s);
            }
            reader.close();
        }

        while (true) {

            System.out.println("1. See Students List");
            System.out.println("2. Add Students");
            System.out.println("3. Find Students with Names");
            System.out.println("4. Remove Students with Names");
            System.out.println("5. Update Students' Age");
            System.out.println("6. Update Students' Major");
            System.out.println("7. Exit");

            System.out.print("What do you want to do : ");

            int N;

            try {
                N = input.nextInt();
            } catch (Exception e) {
                System.out.println("Please enter a number.");
                input.nextLine();
                continue;
            }

            if (N == 1) {
                studentlist(students, input);
            }

            else if (N == 2) {
                Student added = studentadd(input);
                if (added != null) {
                    students.add(added);
                    studentMap.put(added.name, added);
                }

            }

            else if (N == 3) {
                studentfind(studentMap, input);
            }

            else if (N == 4) {
                studentremove(studentMap, students, input);
            }

            else if (N == 5) {
                studentageupd(studentMap, students, input);
            }

            else if (N == 6) {
                studentmajorupd(studentMap, students, input);
            }

            else if (N == 7) {
                PrintWriter writer = new PrintWriter("Studentfile.txt");
                for (int i = 0; i < students.size(); i++) {
                    writer.println(
                            students.get(i).name
                                    + ","
                                    + students.get(i).age
                                    + ","
                                    + students.get(i).major);
                }
                writer.close();
                System.out.println("Goodbye!");
                break;
            }
        }
    }
}