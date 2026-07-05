package com.example.VirtualCardPayment.specification;

import com.example.VirtualCardPayment.entity.Transactions;
import com.example.VirtualCardPayment.enums.TransactionStatus;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class TransactionSpecification {

    public static Specification<Transactions> userId(Long userId) {
        return (root, query, cb) ->
                cb.equal(root.get("user").get("id"), userId);
    }

    public static Specification<Transactions> virtualCardId(Long virtualCardId) {
        return (root, query, cb) ->
                virtualCardId == null ? null :
                        cb.equal(root.get("virtualCard").get("id"), virtualCardId);
    }

    public static Specification<Transactions> merchantName(String merchantName) {
        return (root, query, cb) ->
                merchantName == null ? null :
                        cb.like(
                                cb.lower(root.get("merchantName")),
                                "%" + merchantName.toLowerCase() + "%"
                        );
    }

    public static Specification<Transactions> status(TransactionStatus status) {
        return (root, query, cb) ->
                status == null ? null :
                        cb.equal(root.get("status"), status);
    }

    public static Specification<Transactions> startDate(LocalDate startDate) {
        return (root, query, cb) ->
                startDate == null ? null :
                        cb.greaterThanOrEqualTo(
                                root.get("transactionTime"),
                                startDate.atStartOfDay()
                        );
    }

    public static Specification<Transactions> endDate(LocalDate endDate) {
        return (root, query, cb) ->
                endDate == null ? null :
                        cb.lessThanOrEqualTo(
                                root.get("transactionTime"),
                                endDate.atTime(23, 59, 59)
                        );
    }
}
