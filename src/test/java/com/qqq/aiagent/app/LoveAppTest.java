package com.qqq.aiagent.app;


import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LoveAppTest {

    @Resource
    private LoveApp loveApp;

    @Test
    void testLoveApp() {
    String chatId = UUID.randomUUID().toString();

    String message = "你好，我是qqq";
    String answer = loveApp.doChat(message, chatId);
        Assertions.assertNotNull(answer);

    message = "我想让另一半（swq）更爱我";
    answer = loveApp.doChat(message, chatId);
        Assertions.assertNotNull(answer);

    message = "我的另一半叫什么来着？刚跟你说过，帮我回忆一下";
    answer = loveApp.doChat(message, chatId);
        Assertions.assertNotNull(answer);
}


    @Test
    void doChatWithReport() {
        String chatId = UUID.randomUUID().toString();

        String message = "你好，我是qqq,我想让另一半（swq）更爱我,但是我不知道该怎么做";
        LoveApp.LoveReport answer = loveApp.doChatWithReport(message, chatId);
        Assertions.assertNotNull(answer);
    }

    @Test
    void doChatWithRag() {

        String chatId = UUID.randomUUID().toString();
        String message = "我已经结婚了，但是婚后关系不太亲密，怎么办？";
        String answer = loveApp.doChatWithRag(message, chatId);
        Assertions.assertNotNull(answer);
    }
}