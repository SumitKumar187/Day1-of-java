package com.sboot.dto;

public class InventoryProductDTO {
    private Integer id;
    private String productName;
    private String categoryName;
    private Integer productQuantity;
    private Integer threshold;

    public InventoryProductDTO(Integer id, String productName, String categoryName, Integer productQuantity, Integer threshold) {
        this.id = id;
        this.productName = productName;
        this.categoryName = categoryName;
        this.productQuantity = productQuantity;
        this.threshold = threshold;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public Integer getProductQuantity() { return productQuantity; }
    public void setProductQuantity(Integer productQuantity) { this.productQuantity = productQuantity; }

    public Integer getThreshold() { return threshold; }
    public void setThreshold(Integer threshold) { this.threshold = threshold; }
}
