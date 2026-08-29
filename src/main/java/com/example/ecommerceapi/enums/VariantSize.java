package com.example.ecommerceapi.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@JsonFormat(shape = JsonFormat.Shape.OBJECT)
public enum VariantSize implements BaseEnum<String> {
    SIZE_16("16cm", "Size nhỏ"),
    SIZE_20("20cm", "Size vừa"),
    SIZE_30("30cm", "Size lớn");

    private final String code;
    private final String description;

    // Báo cho BaseEnum biết thuộc tính 'code' là giá trị đại diện chính
    @Override
    public String getValue() {
        return this.code;
    }

    @JsonCreator
    public static VariantSize fromValue(String code, String description) {
        return BaseEnum.fromValue(VariantSize.class, code);
    }
}
