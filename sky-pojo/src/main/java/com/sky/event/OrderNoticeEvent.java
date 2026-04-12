package com.sky.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderNoticeEvent implements Serializable {
    private Integer type;
    private Long orderId;
    private String content;
}
