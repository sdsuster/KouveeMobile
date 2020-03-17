package com.startdown.kouvee.models.base;

import java.util.List;
import java.util.Map;

import lombok.Getter;

@Getter
public class BaseResponse<T> {
    private Integer code;
    private String status;
    private T data;
    private Paging paging;
    private Map<String, List<String>> errors;


}
