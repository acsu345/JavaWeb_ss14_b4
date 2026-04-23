package org.example.session14.repository;

import lombok.RequiredArgsConstructor;
import org.example.session14.model.Account;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TransferRepositoryImpl implements ITransferRepository{
    private final SessionFactory sessionFactory;
    @Override
    public void banking(Long senderId, Long receiverId, Double amount) {
//        1. Mở phiên Session
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
//        2. Tìm ra đối tượng sender và receiver
        Account sender = session.get(Account.class, senderId);
        Account receiver = session.get(Account.class, receiverId);

//        3. Kiểm tra đủ tiền hay không
        if (amount < 0){
            System.err.println("Số tiền không hợp lệ");
            tx.rollback();
        }
        if (sender.getBalance() < amount){
            System.err.println("Số dư không đủ");
            tx.rollback();
            return;
        }

//        4.Cập nhật tiền trong tài khoản
        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

//        5. Lưu vào Database
        session.merge(sender);
        session.merge(receiver);


        tx.commit();
//        6. Áp dụng transaction

    }
}
