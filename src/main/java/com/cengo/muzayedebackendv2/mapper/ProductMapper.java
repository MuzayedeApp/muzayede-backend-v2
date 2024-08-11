package com.cengo.muzayedebackendv2.mapper;

import com.cengo.muzayedebackendv2.domain.entity.Product;
import com.cengo.muzayedebackendv2.domain.request.ProductSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.ProductUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.AssetResponse;
import com.cengo.muzayedebackendv2.domain.response.admin.ProductAdminResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

import java.util.List;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE, componentModel = "spring")
public interface ProductMapper {

    Product convertToProduct(ProductSaveRequest request);

    @Mapping(target = "id", source = "product.id")
    ProductAdminResponse convertToProductAdminResponse(Product product, AssetResponse coverImage,
                                                       List<AssetResponse> mediaAssets, String artistName);

    void updateProduct(@MappingTarget Product product, ProductUpdateRequest productUpdateRequest);
}
