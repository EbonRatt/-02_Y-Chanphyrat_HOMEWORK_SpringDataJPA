package com.hrd.homeworkjpa.repository;

import com.hrd.homeworkjpa.model.entity.OrderProduct;
import com.hrd.homeworkjpa.model.entity.OrderProductsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderProductRepository extends JpaRepository<OrderProduct, OrderProductsId> {
}
