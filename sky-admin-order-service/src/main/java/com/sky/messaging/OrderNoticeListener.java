package com.sky.messaging;

import com.alibaba.fastjson.JSON;
import com.sky.constant.MqConstant;
import com.sky.event.OrderNoticeEvent;
import com.sky.websocket.WebSocketServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderNoticeListener {

    private final WebSocketServer webSocketServer;

    public OrderNoticeListener(WebSocketServer webSocketServer) {
        this.webSocketServer = webSocketServer;
    }

    @RabbitListener(queues = MqConstant.ORDER_NOTICE_QUEUE)
    public void handleOrderNotice(OrderNoticeEvent event) {
        if (event == null) {
            return;
        }
        webSocketServer.sendToAllClient(JSON.toJSONString(event));
        log.info("forward order notice to websocket, orderId={}, type={}", event.getOrderId(), event.getType());
    }
}
