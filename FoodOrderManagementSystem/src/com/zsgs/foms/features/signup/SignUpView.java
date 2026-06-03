package com.zsgs.foms.features.signup;

import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.util.ConsoleInput;

import java.util.Scanner;

public class SignUpView {

    private final SignUpModel signUpModel;
    private final Scanner scanner;

    public SignUpView() {
        this.signUpModel = new SignUpModel(this);
        this.scanner = ConsoleInput.getScanner();
    }

    public void init() {
        System.out.println();
        System.out.println("Customer Sign Up");
        User user = new User();
        System.out.print("Name: ");
        user.setName(scanner.nextLine().trim());
        System.out.print("Email: ");
        user.setEmail(scanner.nextLine().trim());
        System.out.print("Password: ");
        user.setPassword(scanner.nextLine().trim());
        System.out.print("Phone: ");
        user.setPhone(scanner.nextLine().trim());
        System.out.print("Address: ");
        user.setAddress(scanner.nextLine().trim());
        signUpModel.createCustomer(user);
    }

    void showSuccess(User user) {
        System.out.println("Account created successfully. Your customer id is " + user.getUserId() + ".");
    }

    void showFailure(String message) {
        System.out.println(message);
    }
}
