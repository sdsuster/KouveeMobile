package com.startdown.kouvee.models.base;

import com.google.gson.annotations.SerializedName;

import java.util.List;
import java.util.Map;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BaseResponse<T> {
    private Integer code;
    private String status;
    private T data;
//    private Paging paging;
    private Map<String, List<String>> errors;

    public class Paging{

//        @("page")
        private Integer page;
        @SerializedName("total_page")
        private Integer totalPage;
        @SerializedName("item_per_page")
        private Integer itemPerPage;
        @SerializedName("total_item")
        private Integer totalItem;

    }
}
