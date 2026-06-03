package com.zsgs.foms.features.invoice;

import com.zsgs.foms.data.dto.Invoice;
import com.zsgs.foms.data.dto.Order;
import com.zsgs.foms.data.dto.OrderItem;
import com.zsgs.foms.data.dto.User;
import com.zsgs.foms.util.ConsoleInput;
import com.zsgs.foms.util.ParseHelper;

import java.util.Scanner;

public class InvoiceView {

    private final InvoiceModel invoiceModel;
    private final User user;
    private final Scanner scanner;

    public InvoiceView(User user) {
        this.invoiceModel = new InvoiceModel();
        this.user = user;
        this.scanner = ConsoleInput.getScanner();
    }

    public void showInvoice() {
        System.out.print("Enter order numeric ID: ");
        Integer orderId = ParseHelper.parsePositiveInt(scanner.nextLine());
        if (orderId == null) {
            System.out.println("Invalid order ID.");
            return;
        }
        Order order = invoiceModel.getOrder(user, orderId.longValue());
        Invoice invoice = invoiceModel.getInvoice(orderId.longValue());
        if (order == null || invoice == null) {
            System.out.println("Invoice not found.");
            return;
        }
        System.out.println();
        System.out.println("Invoice No : " + invoice.getInvoiceNo());
        System.out.println("Order No   : " + order.getOrderNo());
        System.out.println("Customer   : " + order.getCustomerName());
        System.out.println("Generated  : " + ParseHelper.formatDateTime(invoice.getGeneratedTime()));
        System.out.println("----------------------------------------");
        for (OrderItem item : order.getItems()) {
            System.out.println(item.getItemName() + " x " + item.getQuantity()
                    + " @ " + ParseHelper.formatMoney(item.getUnitPrice())
                    + " = " + ParseHelper.formatMoney(item.getLineTotal()));
        }
        System.out.println("----------------------------------------");
        System.out.println("Grand Total: " + ParseHelper.formatMoney(invoice.getTotalAmount()));
    }
}
