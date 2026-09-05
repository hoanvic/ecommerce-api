package com.example.ecommerceapi.enums;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@JsonFormat(shape = JsonFormat.Shape.OBJECT)
public enum VariantSize  {
    SIZE_16(),
    SIZE_20(),
    SIZE_30();

}
