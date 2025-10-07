package com.sboot.dto;

public class RawMaterialRequest {
    private String rwName;
    private String rwDescription;
    private Float rwUnitPrice;
    private Integer rwQuantity;
    private String rwImage;

    public String getRwName() {
        return rwName;
    }

    public void setRwName(String rwName) {
        this.rwName = rwName;
    }

    public String getRwDescription() {
        return rwDescription;
    }

    public void setRwDescription(String rwDescription) {
        this.rwDescription = rwDescription;
    }

    public Float getRwUnitPrice() {
        return rwUnitPrice;
    }

    public void setRwUnitPrice(Float rwUnitPrice) {
        this.rwUnitPrice = rwUnitPrice;
    }

    public Integer getRwQuantity() {
        return rwQuantity;
    }

    public void setRwQuantity(Integer rwQuantity) {
        this.rwQuantity = rwQuantity;
    }

    public String getRwImage() {
        return rwImage;
    }

    public void setRwImage(String rwImage) {
        this.rwImage = rwImage;
    }
}
