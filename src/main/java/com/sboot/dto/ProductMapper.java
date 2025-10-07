package com.sboot.dto;
import com.sboot.dto.*;
import com.sboot.entity.*;
public class ProductMapper {
	
	public static ProductDto toDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setProductId(product.getProductId());
        dto.setProductName(product.getProductName());

        if (product.getCategory() != null) {
            dto.setCategoryName(product.getCategory().getCategoryName());
        }

        return dto;
    }

}
