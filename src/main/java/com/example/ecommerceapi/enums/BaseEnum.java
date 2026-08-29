package com.example.ecommerceapi.enums;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Interface chung cho toàn bộ Enum trong hệ thống.
 * Giúp chuẩn hóa việc lưu trữ vào DB và Serialize / Deserialize JSON.
 */
public interface BaseEnum<T> {

    /**
     * Thuộc tính đại diện cho giá trị lưu DB / JSON (ví dụ: "16cm", "mong")[cite: 1]
     */
    @JsonValue
    T getValue();

    /**
     * Utility method dùng chung cho tất cả Enum kế thừa BaseEnum.
     * Tự động tìm Enum instance tương ứng với value truyền vào.
     */
    static <E extends Enum<E> & BaseEnum<T>, T> E fromValue(Class<E> enumClass, T value) {
        if (value == null) {
            return null;
        }
        for(E enumConstant : enumClass.getEnumConstants()) {
            if(enumConstant.getValue().equals(value) ||
                    (value instanceof String && enumConstant.getValue().toString().equalsIgnoreCase(value.toString()))){
                return enumConstant;
            }
        }
        return null;
    }
}
