package com.autoxpor.modules.catalogue.vo;

import lombok.Data;

import java.util.List;

/**
 * Brand VO with optional nested model list for cascade filters.
 */
@Data
public class BrandVO {

    private Long id;
    private String name;
    private String slug;
    private String logoUrl;
    private Integer sort;
    private List<ModelItem> models;

    @Data
    public static class ModelItem {
        private Long id;
        private String name;
    }
}
