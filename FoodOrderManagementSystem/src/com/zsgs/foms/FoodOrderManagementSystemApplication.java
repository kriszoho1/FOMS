package com.zsgs.foms;

import com.zsgs.foms.features.signin.SignInView;
import com.zsgs.foms.features.signup.SignUpView;
import com.zsgs.foms.util.ConsoleInput;

import java.util.Scanner;

public class FoodOrderManagementSystemApplication {

    public static void main(String[] args) {
        System.out.println("Welcome to Food Order Management System");
        showLandingMenu();
    }

    private static void showLandingMenu() {
        Scanner scanner = ConsoleInput.getScanner();
        while (true) {
            System.out.println();
            System.out.println("1. Sign Up");
            System.out.println("2. Sign In");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    new SignUpView().init();
                    break;
                case "2":
                    new SignInView().init();
                    break;
                case "3":
                    System.out.println("Thank you for using FOMS");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
