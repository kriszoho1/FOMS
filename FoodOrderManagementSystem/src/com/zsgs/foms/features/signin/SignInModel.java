package com.zsgs.foms.features.signin;

import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.data.repository.FOMSDB;

class SignInModel {

    private final SignInView signInView;
    private final FOMSDB db = FOMSDB.getInstance();

    SignInModel(SignInView signInView) {
        this.signInView = signInView;
    }

    void authenticate(String email, String password) {
        User user = db.authenticate(email, password);
        if (user == null) {
            signInView.showFailure();
            return;
        }
        signInView.showHome(user);
    }
}
