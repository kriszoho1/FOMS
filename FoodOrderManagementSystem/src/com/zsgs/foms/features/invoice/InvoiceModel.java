package com.zsgs.foms.features.invoice;

import com.zsgs.foms.data.dto.Invoice;
import com.zsgs.foms.data.dto.Order;
import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.data.repository.FOMSDB;

class InvoiceModel {

    private final FOMSDB db = FOMSDB.getInstance();

    Order getOrder(User user, Long orderId) {
        Order order = db.getOrderById(orderId);
        if (order == null) return null;
        if (user.getRole() == User.Role.ADMIN || user.getId().equals(order.getCustomerId())) return order;
        return null;
    }

    Invoice getInvoice(Long orderId) {
        return db.getInvoiceByOrderId(orderId);
    }
}
