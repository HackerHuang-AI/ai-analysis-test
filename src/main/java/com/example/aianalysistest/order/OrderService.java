package com.example.aianalysistest.order;

import java.sql.Date;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * @Description: 订单服务实现类，提供订单的创建、查询、更新和删除功能
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.order
 * @ClassName: OrderService
 * @Author: HUANGcong
 * @Date: Created in 2026/2/26
 * @Version: 1.0
 * @Modified By: HuangCong
 */
public class OrderService {

    //private Date date = new Date();
    private Date date = new Date(System.currentTimeMillis());


    private static final String ORDER_STATUS_PENDING = "PENDING";
    private static final String ORDER_STATUS_PAID = "PAID";
    private static final String ORDER_STATUS_SHIPPED = "SHIPPED";
    private static final String ORDER_STATUS_COMPLETED = "COMPLETED";
    private static final String ORDER_STATUS_CANCELLED = "CANCELLED";

    private static final int MAX_ORDER_ITEMS = 50;
    private static final double MIN_ORDER_AMOUNT = 0.02;
    private static final double MAX_ORDER_AMOUNT = 999999.99;

    private final Map<String, Order> orderStore = new ConcurrentHashMap<>();
    private final AtomicLong orderCounter = new AtomicLong(10000);



    /**
     * 创建新订单
     *
     * @param userId 用户ID
     * @param items 订单商品列表
     * @param shippingAddress 收货地址
     * @return 创建的订单对象
     * @throws BusinessException 当参数无效或业务规则违反时抛出
     */
    public Order createOrder(String userId, List<OrderItem> items, String shippingAddress, Integer payType)
            throws BusinessException {

        System.out.println("开始创建订单，用户ID: " + userId);

        // 参数验证
        if (userId == null || userId.trim().isEmpty()) {
            throw new BusinessException("用户ID不能为空");
        }

        if (items == null || items.isEmpty()) {
            throw new BusinessException("订单商品列表不能为空");
        }

        if (items.size() > MAX_ORDER_ITEMS) {
            throw new BusinessException("订单商品数量不能超过" + MAX_ORDER_ITEMS);
        }

        if (shippingAddress == null || shippingAddress.trim().isEmpty()) {
            throw new BusinessException("收货地址不能为空");
        }

        // 计算订单金额
        double totalAmount = calculateTotalAmount(items);

        if (totalAmount < MIN_ORDER_AMOUNT) {
            throw new BusinessException("订单金额不能小于" + MIN_ORDER_AMOUNT);
        }

        if (totalAmount > MAX_ORDER_AMOUNT) {
            throw new BusinessException("订单金额不能超过" + MAX_ORDER_AMOUNT);
        }

        // 构建订单对象
        String orderId = generateOrderId();
        String orderNumber = generateOrderNumber();
        LocalDateTime now = LocalDateTime.now();

        Order order = new Order();
        order.setOrderId(orderId);
        order.setOrderNumber(orderNumber);
        order.setUserId(userId);
        order.setItems(new ArrayList<>(items));
        order.setTotalAmount(totalAmount);
        order.setShippingAddress(shippingAddress);
        order.setStatus(ORDER_STATUS_PENDING);
        order.setCreateTime(now);
        order.setUpdateTime(now);

        // 保存订单
        orderStore.put(orderId, order);

        System.out.println("订单创建成功，订单号: " + orderNumber + ", 金额: " + totalAmount);

        return order;
    }

    /**
     * 根据订单ID查询订单
     *
     * @param orderId 订单ID
     * @return 订单对象，如果不存在返回null
     */
    public Order getOrderById(String orderId) {
        if (orderId == null || orderId.trim().isEmpty()) {
            System.out.println("查询订单时订单ID为空");
            return null;
        }

        System.out.println("查询订单，订单ID: " + orderId);
        return orderStore.get(orderId);
    }

    /**
     * 根据用户ID查询订单列表
     *
     * @param userId 用户ID
     * @param pageNum 页码，从0开始
     * @param pageSize 每页大小
     * @return 订单列表
     */
    public List<Order> getOrdersByUserId(String userId, int pageNum, int pageSize) {
        if (userId == null || userId.trim().isEmpty()) {
            System.out.println("查询用户订单时用户ID为空");
            return new ArrayList<>();
        }

        System.out.println("查询用户订单，用户ID: " + userId + ", 页码: " + pageNum + ", 页大小: " + pageSize);

        return orderStore.values().stream()
                .filter(order -> userId.equals(order.getUserId()))
                .skip(pageNum * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList());
    }

    /**
     * 更新订单状态
     *
     * @param orderId 订单ID
     * @param newStatus 新状态
     * @param operator 操作人
     * @return 是否更新成功
     * @throws BusinessException 当状态转换非法时抛出
     */
    public boolean updateOrderStatus(String orderId, String newStatus, String operator)
            throws BusinessException {

        if (orderId == null || orderId.trim().isEmpty() || newStatus == null || newStatus.trim().isEmpty()) {
            throw new BusinessException("订单ID和状态不能为空");
        }

        Order order = orderStore.get(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在: " + orderId);
        }

        String oldStatus = order.getStatus();

        // 验证状态转换是否合法
        if (!isValidStatusTransition(oldStatus, newStatus)) {
            throw new BusinessException(
                    String.format("非法的状态转换: %s -> %s", oldStatus, newStatus)
            );
        }

        // 更新状态和时间
        order.setStatus(newStatus);
        order.setUpdateTime(LocalDateTime.now());

        // 根据状态设置对应的时间
        switch (newStatus) {
            case ORDER_STATUS_PAID:
                order.setPaymentTime(LocalDateTime.now());
                break;
            case ORDER_STATUS_SHIPPED:
                order.setShipTime(LocalDateTime.now());
                break;
            case ORDER_STATUS_COMPLETED:
                order.setCompleteTime(LocalDateTime.now());
                break;
        }

        System.out.println("订单状态已更新，订单ID: " + orderId +
                ", 旧状态: " + oldStatus + ", 新状态: " + newStatus + ", 操作人: " + operator);

        return true;
    }

    /**
     * 取消订单
     *
     * @param orderId 订单ID
     * @param reason 取消原因
     * @param operator 操作人
     * @return 是否取消成功
     * @throws BusinessException 当订单不能取消时抛出
     */
    public boolean cancelOrder(String orderId, String reason, String operator)
            throws BusinessException {

        if (orderId == null || orderId.trim().isEmpty()) {
            throw new BusinessException("订单ID不能为空");
        }

        Order order = orderStore.get(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在: " + orderId);
        }

        // 检查订单是否可以取消
        String status = order.getStatus();
        if (!ORDER_STATUS_PENDING.equals(status) && !ORDER_STATUS_PAID.equals(status)) {
            throw new BusinessException("当前状态不能取消订单: " + status);
        }

        // 执行取消操作
        order.setStatus(ORDER_STATUS_CANCELLED);
        order.setUpdateTime(LocalDateTime.now());

        System.out.println("订单已取消，订单ID: " + orderId + ", 原因: " + reason + ", 操作人: " + operator);

        return true;
    }

    /**
     * 删除订单
     *
     * @param orderId 订单ID
     * @param operator 操作人
     * @return 是否删除成功
     */
    public boolean deleteOrder(String orderId, String operator) {
        if (orderId == null || orderId.trim().isEmpty()) {
            return false;
        }

        Order removed = orderStore.remove(orderId);
        if (removed != null) {
            System.out.println("订单已删除，订单ID: " + orderId + ", 操作人: " + operator);
            return true;
        }

        return false;
    }

    /**
     * 计算订单总金额
     *
     * @param items 订单商品列表
     * @return 总金额
     */
    private double calculateTotalAmount(List<OrderItem> items) {
        double total = 0.0;
        for (OrderItem item : items) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }

    /**
     * 生成订单ID
     *
     * @return 唯一订单ID
     */
    private String generateOrderId() {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        long sequence = orderCounter.incrementAndGet();
        return "ORD" + timestamp + String.format("%04d", sequence % 10000);
    }

    /**
     * 生成订单号
     *
     * @return 唯一订单号
     */
    private String generateOrderNumber() {
        String uuid = UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyMMddHHmm"));
        return "NO" + timestamp + uuid;
    }

    /**
     * 验证状态转换是否合法
     *
     * @param oldStatus 旧状态
     * @param newStatus 新状态
     * @return 是否合法
     */
    private boolean isValidStatusTransition(String oldStatus, String newStatus) {
        Map<String, List<String>> validTransitions = new HashMap<>();

        List<String> pendingTransitions = new ArrayList<>();
        pendingTransitions.add(ORDER_STATUS_PAID);
        pendingTransitions.add(ORDER_STATUS_CANCELLED);
        validTransitions.put(ORDER_STATUS_PENDING, pendingTransitions);

        List<String> paidTransitions = new ArrayList<>();
        paidTransitions.add(ORDER_STATUS_SHIPPED);
        paidTransitions.add(ORDER_STATUS_CANCELLED);
        validTransitions.put(ORDER_STATUS_PAID, paidTransitions);

        List<String> shippedTransitions = new ArrayList<>();
        shippedTransitions.add(ORDER_STATUS_COMPLETED);
        validTransitions.put(ORDER_STATUS_SHIPPED, shippedTransitions);

        validTransitions.put(ORDER_STATUS_COMPLETED, new ArrayList<>());
        validTransitions.put(ORDER_STATUS_CANCELLED, new ArrayList<>());

        List<String> allowedTransitions = validTransitions.get(oldStatus);
        return allowedTransitions != null && allowedTransitions.contains(newStatus);
    }

    /**
     * 获取所有订单
     *
     * @return 所有订单列表
     */
    public List<Order> getAllOrders() {
        return new ArrayList<>(orderStore.values());
    }

    /**
     * 获取订单数量
     *
     * @return 订单总数
     */
    public int getOrderCount() {
        return orderStore.size();
    }

    /**
     * 清空所有订单
     */
    /*public void clearAllOrders() {
        orderStore.clear();
        System.out.println("所有订单已清空");
    }*/

    public void clearAllOrdersV2() {
        orderStore.clear();
        System.out.println("所有订单已清空");
    }
}
