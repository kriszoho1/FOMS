package com.zsgs.foms.features.signin;

import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.features.home.HomeView;
import com.zsgs.foms.util.ConsoleInput;

import java.util.Scanner;

public class SignInView {

    private final SignInModel signInModel;
    private final Scanner scanner;

    public SignInView() {
        this.signInModel = new SignInModel(this);
        this.scanner = ConsoleInput.getScanner();
    }

    public void init() {
        System.out.println();
        System.out.println("Sign In");
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        signInModel.authenticate(email, password);
    }

    void showHome(User user) {
        System.out.println("Welcome, " + user.getName() + ".");
        new HomeView(user).init();
    }

    void showFailure() {
        System.out.println("Invalid email or password.");
    }
}
