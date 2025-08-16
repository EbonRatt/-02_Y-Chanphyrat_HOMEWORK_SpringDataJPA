package com.hrd.homeworkjpa.service;

import com.hrd.homeworkjpa.model.enums.OrderEnum;
import com.hrd.homeworkjpa.model.reponse.OrderResponse;
import com.hrd.homeworkjpa.model.request.OrderRequest;
import com.hrd.homeworkjpa.utils.PageResponse;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface OrderService {

    PageResponse<OrderResponse> getAllOrders(int page, int size, OrderEnum orderEnum, Sort.Direction direction);

    OrderResponse createNewOrder(Long customerId, List<OrderRequest> orderRequest);

    OrderResponse getOrderById(Long id);

    OrderResponse updateOrderById(Long id, OrderRequest orderRequest);

    void deleteOrderById(Long id);
}
