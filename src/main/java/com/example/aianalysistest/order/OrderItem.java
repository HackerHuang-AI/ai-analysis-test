package com.example.aianalysistest.order;

/**
 * @Description: 订单项内部类
 * @ProjectName: ai-analysis-test
 * @Package: com.example.aianalysistest.order
 * @ClassName: OrderItem
 * @Author: HUANGcong
 * @Date: Created in 2026/2/26
 * @Version: 1.0
 * @Modified By: HuangCong
 */
public class OrderItem {
    private String productId;
    private String productName;
    private double price;
    private int quantity;
    private String specification;
    private String subTotal;

    public OrderItem() {}

    public OrderItem(String productId, String productName, double price, int quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductId() { return productId; }
    public void setProductId(String productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getSpecification() { return specification; }
    public void setSpecification(String specification) { this.specification = specification; }

    public double getSubtotal() {
        return this.price * this.quantity;
    }

    public String getSubTotal() {
        return subTotal;
    }

    public void setSubTotal(String subTotal) {
        this.subTotal = subTotal;
    }
}
