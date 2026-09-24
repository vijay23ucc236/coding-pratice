
package javaapplication17;


import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class BioData {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            FileWriter fw = new FileWriter("biodata.txt");

            // Personal Details
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Gender: ");
            String gender = sc.nextLine();

            System.out.print("Enter Date of Birth: ");
            String dob = sc.nextLine();

            System.out.print("Enter Blood Group: ");
            String bloodGroup = sc.nextLine();

            // Educational Details
            System.out.print("Enter Qualification: ");
            String qualification = sc.nextLine();

            System.out.print("Enter College Name: ");
            String college = sc.nextLine();

            System.out.print("Enter Percentage / CGPA: ");
            String percentage = sc.nextLine();

            // Professional Details
            System.out.print("Enter Skills: ");
            String skills = sc.nextLine();

            System.out.print("Enter Experience (in years): ");
            String experience = sc.nextLine();

            // Contact Details
            System.out.print("Enter Phone Number: ");
            String phone = sc.nextLine();

            System.out.print("Enter Email ID: ");
            String email = sc.nextLine();

            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            // Family Details
            System.out.print("Enter Father Name: ");
            String fatherName = sc.nextLine();

            System.out.print("Enter Mother Name: ");
            String motherName = sc.nextLine();

            // Writing data into file
            fw.write("=========== BIO DATA ===========\n\n");

            fw.write("Personal Details\n");
            fw.write("Name : " + name + "\n");
            fw.write("Age : " + age + "\n");
            fw.write("Gender : " + gender + "\n");
            fw.write("DOB : " + dob + "\n");
            fw.write("Blood Group : " + bloodGroup + "\n\n");

            fw.write("Education\n");
            fw.write("Qualification : " + qualification + "\n");
            fw.write("College : " + college + "\n");
            fw.write("Percentage / CGPA : " + percentage + "\n\n");

            fw.write("Professional Details\n");
            fw.write("Skills : " + skills + "\n");
            fw.write("Experience : " + experience + " Years\n\n");

            fw.write("Contact Details\n");
            fw.write("Phone : " + phone + "\n");
            fw.write("Email : " + email + "\n");
            fw.write("Address : " + address + "\n\n");

            fw.write("Family Details\n");
            fw.write("Father Name : " + fatherName + "\n");
            fw.write("Mother Name : " + motherName + "\n");

            fw.write("\n================================");

            fw.close();

            System.out.println("\nBio Data saved successfully!");
            System.out.println("File Name: biodata.txt");

        } catch (IOException e) {
            System.out.println("Error while writing file.");
        }

        sc.close();
    }
}