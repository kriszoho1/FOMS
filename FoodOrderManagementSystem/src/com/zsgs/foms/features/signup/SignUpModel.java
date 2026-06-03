package com.zsgs.foms.features.signup;

import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.data.repository.FOMSDB;

class SignUpModel {

    private final SignUpView signUpView;
    private final FOMSDB db = FOMSDB.getInstance();

    SignUpModel(SignUpView signUpView) {
        this.signUpView = signUpView;
    }

    void createCustomer(User user) {
        if (db.getUserByEmail(user.getEmail()) != null) {
            signUpView.showFailure("Email already exists. Please sign in.");
            return;
        }
        user.setRole(User.Role.CUSTOMER);
        User created = db.addUser(user);
        if (created == null) {
            signUpView.showFailure("Unable to create account. Check the details and try again.");
            return;
        }
        signUpView.showSuccess(created);
    }
}
