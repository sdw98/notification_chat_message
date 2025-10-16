package com.example.notification_chat_message.listener;

import com.example.notification_chat_message.model.NotificationMessage;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;

@Component
@RequiredArgsConstructor
@Slf4j
public class RedisMessageListener implements MessageListener {
    // Custom WebSocketHandler로 변경 예정
    private final WebSocketHandler webSocketHandler;
    private final ObjectMapper objectMapper;

    @Override
    public void onMessage(Message message, byte[] pattern) {
        try {
            String channel = new String(message.getChannel());
            String messageBody = new String(message.getBody());

            log.debug("Redis 메시지 수신 - 채널: {}, 내용: {}", channel, messageBody);

            if (channel.startsWith("notification:user:")) {
                // 유저 알림
            } else if (channel.startsWith("notification:system")) {
                // 시스템 알림
            } else if (channel.startsWith("notification:group")) {
                // 그룹 알림
            } else if (channel.startsWith("chat:")) {
                // 채팅 알림
            } else if (channel.equals("chatroom:created")) {
                // 채팅방 생성 알림
            }
        } catch (Exception e) {
            log.error("메시지 처리 중 오류 발생", e);
        }
    }

    private void handleUserNotification(String channel, String messageBody) {
        try {
            String userId = channel.substring("notification:user:".length());

            NotificationMessage notification = objectMapper.readValue(messageBody, NotificationMessage.class);

            webSocketHandler.broadcast(notification);

            log.info("시스템 알림 처리 완료 - 타입: {}", notification.getType());
        } catch (Exception e) {
            log.error("사용자 알림 처리 실패", e);
        }
    }
}