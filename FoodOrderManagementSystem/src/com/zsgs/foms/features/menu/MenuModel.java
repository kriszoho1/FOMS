package com.zsgs.foms.features.menu;

import com.zsgs.foms.data.dto.FoodItem;
import com.zsgs.foms.data.repository.FOMSDB;

import java.util.List;

class MenuModel {

    private final FOMSDB db = FOMSDB.getInstance();

    List<FoodItem> getMenuItems() {
        return db.getFoodItems();
    }
}
