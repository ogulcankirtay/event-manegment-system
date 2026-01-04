package com.oglcnkrty.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoComment extends DtoBase {
    private String text;
    private Integer rating; // 1-5
}
