package com.ityyj.aicoderhelper.ai;

import dev.langchain4j.service.Result;
import dev.langchain4j.service.SystemMessage;

import java.util.List;

public interface AICodeHelperService {

    @SystemMessage(fromResource = "system-message.md")
    String chat(/*@MemoryId int memoryId,*/ String message);


    /*
        结构化输出，输出结构按返回类输出，自动映射
     */
    @SystemMessage(fromResource = "system-message.md")
    Report chatWithReport(String message);


    @SystemMessage(fromResource = "system-message.md")
    Result<String> chatWithRag(String message);

    /*
         record 是一种特殊的类，主要用于存储不可变数据
         它自动提供了构造函数、getter方法、equals()、hashCode() 和 toString() 方法
        主要用于替代传统的POJO（Plain Old Java Object）类
    */
    record Report(String name, List<String> issues) {
    }
}
