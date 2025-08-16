package com.hrd.homeworkjpa.service.impl;

import com.hrd.homeworkjpa.exceptionHandler.CustomerNotFound;
import com.hrd.homeworkjpa.exceptionHandler.OrderNotFound;
import com.hrd.homeworkjpa.exceptionHandler.ProductNotFound;
import com.hrd.homeworkjpa.model.entity.*;
import com.hrd.homeworkjpa.model.enums.OrderEnum;
import com.hrd.homeworkjpa.model.reponse.OrderResponse;
import com.hrd.homeworkjpa.model.reponse.ProductResponse;
import com.hrd.homeworkjpa.model.request.OrderRequest;
import com.hrd.homeworkjpa.repository.CustomerRepository;
import com.hrd.homeworkjpa.repository.OrderProductRepository;
import com.hrd.homeworkjpa.repository.OrderRepository;
import com.hrd.homeworkjpa.repository.ProductRepository;
import com.hrd.homeworkjpa.service.OrderService;
import com.hrd.homeworkjpa.utils.PageResponse;
import com.hrd.homeworkjpa.utils.Pagination;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImp implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderProductRepository orderProductRepository;

    @Override
    public PageResponse<OrderResponse> getAllOrders(int page, int size, OrderEnum orderEnum, Sort.Direction direction) {
        Pagination<Order> pagination = Pagination.<Order>builder()
                .currentPage(page)
                .pageSize(size)
                .build();
        Pageable pageable = pagination.getPageable(orderEnum, direction);
        pagination.initPages(orderRepository.findAll(pageable));

        return PageResponse.<OrderResponse>builder()
                .items(pagination.getItems().stream().map(Order::toOrderResponse).toList())
                .pagination(pagination)
                .build();
    }

    @Override
    public OrderResponse createNewOrder(Long customerId, List<OrderRequest> orderRequests) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> CustomerNotFound.byId(customerId));

        Order order = new Order();
        order.setStatus(OrderEnum.PENDING);
        order.setCustomer(customer);
        orderRepository.save(order);

        BigDecimal total = BigDecimal.ZERO;
        List<ProductResponse> productResponses = new ArrayList<>();

        for (OrderRequest req : orderRequests) {
            Product product = productRepository.findById(req.productId())
                    .orElseThrow(() -> ProductNotFound.byId(req.productId()));

            OrderProduct op = new OrderProduct();
            op.setOrders(order);
            op.setProducts(product);
            op.setQuantity(req.quantity());
            orderProductRepository.save(op);

            BigDecimal lineTotal = product.getUnitPrice()
                    .multiply(BigDecimal.valueOf(req.quantity()));
            total = total.add(lineTotal);

            productResponses.add(product.toProductResponse());
        }

        order.setTotalAmount(total);
        orderRepository.save(order);

        return new OrderResponse(
                order.getId(),
                LocalDateTime.now(),
                total,
                order.getStatus(),
                customer.toCustomerResponse(),
                productResponses
        );
    }

    @Override
    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> OrderNotFound.byId(id));
        return null;
    }

    @Override
    public OrderResponse updateOrderById(Long id, OrderRequest orderRequest) {
        return null;
    }

    @Override
    public void deleteOrderById(Long id) {

    }
}
