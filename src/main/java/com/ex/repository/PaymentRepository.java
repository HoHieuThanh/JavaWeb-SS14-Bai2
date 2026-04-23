package com.ex.repository;

import com.ex.HibernateUtils;
import com.ex.entity.Order;
import com.ex.entity.Product;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class PaymentRepository {
    public void cancelOrder(Long orderId) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();
            Order order = session.find(Order.class, orderId);
            if (order == null) {
                throw new Exception("Đơn hàng không tồn tại!");
            }
            order.setStatus("CANCELLED");
            Product product = session.find(Product.class, order.getProductId());
            if (product == null) {
                throw new Exception("Sản phẩm không tồn tại!");
            }
            product.setStock(product.getStock() + order.getQuantity());
            tx.commit();
            System.out.println("Hủy đơn và hoàn kho thành công!");
        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
        } finally {
            session.close();
        }
    }

}
