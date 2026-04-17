package com.pluralsight;

import java.util.Scanner;

public class FullNameApplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter your first name: ");
        String firstName = input.nextLine();
        firstName = firstName.substring(0, 1).toUpperCase() + firstName.substring(1);
        
        System.out.print("Please enter your middle name: ");
        String middleName = input.nextLine();

        System.out.print("Please enter your last name: ");
        String lastName = input.nextLine();
        lastName = lastName.substring(0, 1).toUpperCase() + lastName.substring(1);
        
        System.out.print("Please enter your suffix: ");
        String suffix = input.nextLine();


        String fullName = firstName;
        if (middleName.isEmpty()){
            fullName += " " + lastName;
        }else {
            middleName = middleName.substring(0, 1).toUpperCase() + middleName.substring(1);
            fullName += " " + middleName + " " + lastName;
        }

        if (!suffix.isEmpty()){
            suffix = suffix.substring(0, 1).toUpperCase() + suffix.substring(1);
            fullName += ", " + suffix;
        }

        System.out.println("Your full name is: "+ fullName);

    }
}
