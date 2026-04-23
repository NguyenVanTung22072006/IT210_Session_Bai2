package com.example.it210_session14_bai2.service;

import jakarta.persistence.criteria.Order;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class OrderService {
    public void cancelOrder(Long orderId) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            Order order = session.get(Order.class, orderId);
            if (order == null) {
                throw new RuntimeException("Đơn hàng không tồn tại!");
            }

            Product product = session.get(Product.class, order.getProductId());

            if (product == null) {
                throw new RuntimeException("Sản phẩm không tồn tại!");
            }

            order.setStatus("CANCELLED");
            session.update(order);

            int newStock = product.getStock() + order.getQuantity();
            product.setStock(newStock);
            session.update(product);
            tx.commit();

            System.out.println("Hủy đơn thành công & đã hoàn kho!");

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            System.out.println("Lỗi: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}