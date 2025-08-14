package com.ityyj.aicoderhelper.ai;

import dev.langchain4j.service.Result;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
class AICodeHelperServiceTest {

    @Resource
    private AICodeHelperService aiCodeHelperService;

    @Test
    void chat() {
        String result = aiCodeHelperService.chat("你好");
        System.out.println(result);
    }

    @Test
    void chatWithMemory() {
        String result = aiCodeHelperService.chat("你好,我是程序员yy");
        System.out.println(result);
        result = aiCodeHelperService.chat("我是谁来着？");
        System.out.println(result);
    }

    @Test
    void chatWithReport() {
        AICodeHelperService.Report result = aiCodeHelperService.chatWithReport("你好，我是yy，有没有什么java学习建议");
        System.out.println(result);
    }

    @Test
    void chatWithRAG() {
        String result = aiCodeHelperService.chat("怎么学习Java，有哪些常见的面试题？");
        System.out.println(result);
    }

    @Test
    void chatWithRag() {
        Result<String> result = aiCodeHelperService.chatWithRag("怎么学习Java，有哪些常见的面试题？");
        System.out.println("资源目录：" + result.sources());
        System.out.println("结果：" + result.content());
    }
}