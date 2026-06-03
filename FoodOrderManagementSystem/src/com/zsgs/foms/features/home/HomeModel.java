package com.zsgs.foms.features.home;

import com.zsgs.foms.data.dto.User;

class HomeModel {

    private final HomeView homeView;

    HomeModel(HomeView homeView) {
        this.homeView = homeView;
    }

    void init(User user) {
        if (user.getRole() == User.Role.ADMIN) {
            homeView.showAdminMenu();
        } else {
            homeView.showCustomerMenu();
        }
    }
}
