
import java.io.*;
import java.util.Scanner;

class StudentManagement
{
    static Scanner s = new Scanner(System.in);

    static int roll[] = new int[100];
    static String name[] = new String[100];

    static int JAVA[] = new int[100];
    static int HTML[] = new int[100];
    static int CSS[] = new int[100];

    static int count = 0;

    static String fileName = "students.txt";

    // Read integer input safely
    static int readInt(String message)
    {
        int value;

        while (true)
        {
            System.out.println(message);

            try
            {
                value = Integer.parseInt(s.nextLine());

                return value;
            }
            catch (NumberFormatException e)
            {
                System.out.println("Invalid input! Enter a number.");
            }
        }
    }

    // Validate marks
    static int readMarks(String message)
    {
        int mark;

        while (true)
        {
            mark = readInt(message);

            if (mark >= 0 && mark <= 100)
            {
                return mark;
            }

            System.out.println("Invalid marks! Enter marks from 0 to 100.");
        }
    }

    // Validate student name
    static String readName()
    {
        String n;

        while (true)
        {
            System.out.println("Enter student name:");
            n = s.nextLine().trim();

            if (!n.isEmpty() && !n.contains("|"))
            {
                return n;
            }

            System.out.println("Invalid name! Enter a valid name.");
        }
    }

    // Search student index
    static int searchIndex(int r)
    {
        for (int i = 0; i < count; i++)
        {
            if (roll[i] == r)
            {
                return i;
            }
        }

        return -1;
    }

    // Calculate total
    static int calculateTotal(int i)
    {
        return JAVA[i] + HTML[i] + CSS[i];
    }

    // Calculate average
    static double calculateAverage(int i)
    {
        return calculateTotal(i) / 3.0;
    }

    // Calculate grade
    static String calculateGrade(int i)
    {
        double avg = calculateAverage(i);

        if (avg >= 90)
        {
            return "A";
        }
        else if (avg >= 75)
        {
            return "B";
        }
        else if (avg >= 50)
        {
            return "C";
        }
        else
        {
            return "D";
        }
    }

    // Display student details
    static void displayStudent(int i)
    {
        System.out.println("\n------ STUDENT DETAILS ------");

        System.out.println("Roll Number: " + roll[i]);
        System.out.println("Name: " + name[i]);
        System.out.println("JAVA Marks: " + JAVA[i]);
        System.out.println("HTML Marks: " + HTML[i]);
        System.out.println("CSS Marks: " + CSS[i]);

        System.out.println("Total Marks: " + calculateTotal(i));

        System.out.printf("Average Marks: %.2f%n",
                          calculateAverage(i));

        System.out.println("Grade: " + calculateGrade(i));
    }

    // Save student details into file
    static void saveData()
    {
        try
        {
            BufferedWriter bw =
                new BufferedWriter(new FileWriter(fileName));

            for (int i = 0; i < count; i++)
            {
                bw.write(roll[i] + "|" + name[i] + "|" +
                         JAVA[i] + "|" + HTML[i] + "|" + CSS[i]);

                bw.newLine();
            }

            bw.close();

            System.out.println("Student data saved successfully!");
        }
        catch (IOException e)
        {
            System.out.println("Error saving student data!");
        }
    }

    // Load student details from file
    static void loadData()
    {
        try
        {
            File file = new File(fileName);

            if (!file.exists())
            {
                return;
            }

            BufferedReader br =
                new BufferedReader(new FileReader(file));

            String line;

            while ((line = br.readLine()) != null && count < 100)
            {
                String data[] = line.split("\\|", -1);

                if (data.length == 5)
                {
                    try
                    {
                        int r = Integer.parseInt(data[0]);
                        String n = data[1];
                        int j = Integer.parseInt(data[2]);
                        int h = Integer.parseInt(data[3]);
                        int c = Integer.parseInt(data[4]);

                        if (r > 0 && !n.trim().isEmpty() &&
                            j >= 0 && j <= 100 &&
                            h >= 0 && h <= 100 &&
                            c >= 0 && c <= 100 &&
                            searchIndex(r) == -1)
                        {
                            roll[count] = r;
                            name[count] = n;
                            JAVA[count] = j;
                            HTML[count] = h;
                            CSS[count] = c;

                            count++;
                        }
                    }
                    catch (NumberFormatException e)
                    {
                        System.out.println("Invalid record skipped.");
                    }
                }
            }

            br.close();
        }
        catch (IOException e)
        {
            System.out.println("Error loading student data!");
        }
    }

    public static void main(String args[])
    {
        loadData();

        int choice = 0;

        System.out.println("Welcome to Student Management System!");

        while (choice != 3)
        {
            System.out.println("\n====== STUDENT MANAGEMENT SYSTEM ======");
            System.out.println("1. Add Student");
            System.out.println("2. View Student Details");
            System.out.println("3. Exit");
            System.out.println("4. Search Student");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");

            choice = readInt("Enter Your Choice:");

            // ADD STUDENT
            if (choice == 1)
            {
                if (count < 100)
                {
                    int r = readInt("Enter roll number:");

                    if (r <= 0)
                    {
                        System.out.println("Roll number must be positive!");
                    }
                    else if (searchIndex(r) != -1)
                    {
                        System.out.println("Roll number already exists!");
                    }
                    else
                    {
                        roll[count] = r;

                        name[count] = readName();

                        JAVA[count] = readMarks("Enter JAVA marks:");
                        HTML[count] = readMarks("Enter HTML marks:");
                        CSS[count] = readMarks("Enter CSS marks:");

                        count++;

                        System.out.println("Student added successfully!");

                        saveData();
                    }
                }
                else
                {
                    System.out.println("Student limit reached!");
                }
            }

            // VIEW STUDENTS
            else if (choice == 2)
            {
                if (count > 0)
                {
                    System.out.println("\n====== ALL STUDENT DETAILS ======");

                    for (int i = 0; i < count; i++)
                    {
                        displayStudent(i);
                    }
                }
                else
                {
                    System.out.println("No student details available!");
                }
            }

            // EXIT
            else if (choice == 3)
            {
                System.out.println("Thank you! Program ended.");
            }

            // SEARCH STUDENT
            else if (choice == 4)
            {
                if (count > 0)
                {
                    int r = readInt("Enter roll number to search:");

                    int index = searchIndex(r);

                    if (index != -1)
                    {
                        System.out.println("Student found!");
                        displayStudent(index);
                    }
                    else
                    {
                        System.out.println("Student not found!");
                    }
                }
                else
                {
                    System.out.println("No student details available!");
                }
            }

            // UPDATE STUDENT
            else if (choice == 5)
            {
                if (count > 0)
                {
                    int r = readInt("Enter roll number to update:");

                    int index = searchIndex(r);

                    if (index != -1)
                    {
                        System.out.println("Student found! Enter new details.");

                        name[index] = readName();

                        JAVA[index] = readMarks("Enter new JAVA marks:");
                        HTML[index] = readMarks("Enter new HTML marks:");
                        CSS[index] = readMarks("Enter new CSS marks:");

                        System.out.println("Student updated successfully!");

                        saveData();
                    }
                    else
                    {
                        System.out.println("Student not found!");
                    }
                }
                else
                {
                    System.out.println("No student details available!");
                }
            }

            // DELETE STUDENT
            else if (choice == 6)
            {
                if (count > 0)
                {
                    int r = readInt("Enter roll number to delete:");

                    int index = searchIndex(r);

                    if (index != -1)
                    {
                        for (int i = index; i < count - 1; i++)
                        {
                            roll[i] = roll[i + 1];
                            name[i] = name[i + 1];

                            JAVA[i] = JAVA[i + 1];
                            HTML[i] = HTML[i + 1];
                            CSS[i] = CSS[i + 1];
                        }

                        count--;

                        System.out.println("Student deleted successfully!");

                        saveData();
                    }
                    else
                    {
                        System.out.println("Student not found!");
                    }
                }
                else
                {
                    System.out.println("No student details available!");
                }
            }

            else
            {
                System.out.println("Invalid choice! Try again.");
            }
        }

        s.close();
    }
}

