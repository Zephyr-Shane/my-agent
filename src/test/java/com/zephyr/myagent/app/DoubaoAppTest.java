package com.zephyr.myagent.app;

import cn.hutool.core.lang.UUID;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
class DoubaoAppTest {

    @Resource
    private DoubaoApp doubaoApp;

    @Test
    void doChat() {
        String chatId = UUID.randomUUID().toString();
        // 第一轮
        String message = "你好，你是什么模型！";
        String answer = doubaoApp.doChat(message, chatId);
//
//        // 第二轮
//        message = "我想让另一半（编程导航）更爱我";
//        answer = doubaoApp.doChat(message, chatId);
//        Assertions.assertNotNull(answer);
//        // 第三轮
//        message = "我的另一半叫什么来着？刚跟你说过，帮我回忆一下";
//        answer = doubaoApp.doChat(message, chatId);
//        Assertions.assertNotNull(answer);

    }


    @Test
    void doChatWithMcp() {
        String chatId = UUID.randomUUID().toString();
        // 第一轮
        String message = "猫咪";
        String answer = doubaoApp.doChatWithMcp(message, chatId);
        Assertions.assertNotNull(answer);
    }
}