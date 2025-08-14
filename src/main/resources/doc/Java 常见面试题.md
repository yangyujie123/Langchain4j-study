### **Java 常见面试题大全（精选 50+ 高频题目）**
涵盖 **基础语法、集合、并发、JVM、框架、数据库、设计模式、分布式** 等方向，适合 **校招 & 社招** 复习。

---

## **📌 Java 基础（10+ 题）**
### **1. Java 8 新特性有哪些？**
✅ **答案：**
- **Lambda 表达式**：`(a, b) -> a + b`
- **Stream API**：集合操作（`filter`, `map`, `reduce`）
- **Optional**：避免 NPE，`Optional.ofNullable(xxx).orElse(default)`
- **默认方法**：接口 `default` 方法
- **新的日期 API**：`LocalDate`, `LocalDateTime`

---

### **2. `==` vs `equals()` vs `hashCode()`**
| **对比项**| **`==`**| **`equals()`**| **`hashCode()`**|
|-------------|------------------|----------------------|-----------------------|
| **作用**| 比较内存地址| 比较对象内容| 计算对象哈希值|
| **重写规则**| 不能重写| 必须重写 `equals()`| 重写 `equals()` 必须重写 `hashCode()` |
| **示例**| `a == b`（引用） | `"a".equals("A")`| `HashMap` 的 `key` 依赖它 |

**📌 注意：**
- `String` 已重写 `equals()` 和 `hashCode()`，内容相同则 `equals` 返回 `true`。
- 自定义类必须重写 `equals()` 和 `hashCode()`，否则 `HashSet`/`HashMap` 可能出错。

---

## **📌 集合框架（10+ 题）**
### **3. ArrayList 和 LinkedList 区别？**
| **对比项**| **ArrayList**| **LinkedList**|
|------------------|--------------------|----------------------|
| **底层实现**| 动态数组| 双向链表|
| **查询速度**| `O(1)`（索引访问） | `O(n)`（遍历查找）|
| **增删速度**| `O(n)`（需移位）| `O(1)`（直接改指针） |
| **内存占用**| 连续内存| 额外存储指针|
| **适用场景**| 高频随机访问| 高频插入/删除|

---

### **4. HashMap 如何解决哈希冲突？**
✅ **答案：**
1. **链式寻址**（JDK 8 之前）：冲突时用链表存储
2. **红黑树优化**（JDK 8+）：链表长度 ≥8 时转红黑树（防止链表过长导致查询变慢）
3. **扩容机制**：默认负载因子 `0.75`，超过则扩容 2 倍

**📌 高频追问：**
- **为什么用红黑树？**
- 链表查询 `O(n)`，红黑树 `O(log n)`，提高冲突严重时的查询速度。
- **为什么负载因子是 0.75？**
- 空间利用率 & 冲突概率的平衡（0.5 浪费空间，1.0 冲突严重）。

---

## **📌 并发编程（10+ 题）**
### **5. synchronized 和 ReentrantLock 的区别？**
| **对比项**| **synchronized**| **ReentrantLock**|
|-----------------|-----------------------|-------------------------|
| **锁类型**| JVM 内置锁| JDK 实现|
| **公平锁**| 非公平| 可配置公平锁|
| **锁中断**| 不可中断| `lockInterruptibly()`|
| **条件变量**| 单一 `wait/notify`| 多 `Condition`|
| **适用场景**| 简单同步| 复杂锁控制|

✅ **锁升级过程（synchronized 优化）：**
无锁 → 偏向锁 → 轻量级锁（CAS）→ 重量级锁

---

### **6. 线程池核心参数有哪些？**
```java
ThreadPoolExecutor(
int corePoolSize,// 核心线程数（长期存活）
int maximumPoolSize,// 最大线程数（临时线程 = max - core）
long keepAliveTime,// 临时线程空闲存活时间
TimeUnit unit,// 时间单位
BlockingQueue<Runnable> workQueue, // 任务队列
RejectedExecutionHandler handler// 拒绝策略
)
```

**📌 常见拒绝策略：**
1. `AbortPolicy`（默认）：抛异常
2. `CallerRunsPolicy`：让提交任务的线程执行
3. `DiscardPolicy`：直接丢弃
4. `DiscardOldestPolicy`：丢弃队列最旧任务，再尝试提交

---

## **📌 JVM（5+ 题）**
### **7. JVM 内存模型（运行时数据区）**
| **区域**| **作用**| **是否线程私有** |
|------------------|----------------------------------|----------------|
| **程序计数器**| 记录当前线程执行位置| ✔️ 私有|
| **虚拟机栈**| 存储栈帧（局部变量表、操作数栈）| ✔️ 私有|
| **本地方法栈**| 执行 Native 方法| ✔️ 私有|
| **堆**| 存储对象实例| ❌ 共享|
| **方法区**| 类信息、常量池、静态变量| ❌ 共享|

**📌 高频追问：堆内存分代模型？**
- **新生代**（`Eden + S0 + S1`）：新对象，Minor GC
- **老年代**：长期存活对象，Major GC / Full GC

---

## **📌 Spring & Spring Boot（5+ 题）**
### **8. Spring Bean 的生命周期**
1. **实例化**（构造函数）
2. **属性赋值**（`@Autowired` 注入依赖）
3. **Aware 接口回调**（如 `BeanNameAware`）
4. **BeanPostProcessor 前置处理**（`postProcessBeforeInitialization`）
5. **初始化方法**（`@PostConstruct`、`InitializingBean`）
6. **BeanPostProcessor 后置处理**（`postProcessAfterInitialization`）
7. **销毁**（`@PreDestroy`、`DisposableBean`）

---

### **9. Spring Boot 自动装配原理**
✅ **核心流程：**
1. `@SpringBootApplication` → `@EnableAutoConfiguration`
2. 加载 `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`
3. 按条件装配（`@ConditionalOnClass`、`@ConditionalOnMissingBean`）

**📌 高频追问：如何自定义 Starter？**
- 创建 `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports`
- 定义 `@Configuration` + `@Conditional` 条件装配

---

## **📌 数据库 & Redis（5+ 题）**
### **10. MySQL 索引失效的常见情况？**
✅ **失效场景：**
1. **模糊查询左模糊**：`LIKE '%xxx'`（右模糊 `LIKE 'xxx%'` 可用索引）
2. **索引列计算**：`WHERE age + 1 > 20`（应该 `WHERE age > 19`）
3. **隐式类型转换**：`WHERE name = 123`（`name` 是字符串，却用数字比较）
4. **OR 条件有非索引列**：`WHERE id=1 OR name='Tom'`（`name` 无索引）

**📌 优化建议：**
- 使用 `EXPLAIN` 分析 SQL 执行计划
- 避免 `SELECT *`，只查需要的列

---

## **📌 分布式 & 微服务（5+ 题）**
### **11. CAP 理论是什么？如何取舍？**
✅ **答案：**
- **C（Consistency）**：所有节点数据一致
- **A（Availability）**：服务一直可用
- **P（Partition Tolerance）**：分区容错性（网络分区时仍能工作）

**📌 取舍方案：**
- **CP**（强一致）：ZooKeeper、ETCD（放弃高可用）
- **AP**（高可用）：Eureka、Nacos（放弃强一致）

---

## **📌 设计模式（5+ 题）**
### **12. 单例模式的实现方式？**
✅ **推荐：DCL（双重检查锁）**
```java
public class Singleton {
private static volatile Singleton instance;

private Singleton() {}

public static Singleton getInstance() {
if (instance == null) {
synchronized (Singleton.class) {
if (instance == null) {
instance = new Singleton();
}
}
}
return instance;
}
}
```
**📌 高频追问：为什么要加 `volatile`？**
防止指令重排序，避免返回未初始化的对象。

---

## **💡 总结 & 复习建议**
1. **分类复习**：基础、集合、并发、JVM、框架、数据库、分布式
2. **手写代码**：单例、线程池、快速排序（面试可能考手写）
3. **模拟面试**：找朋友互相提问，锻炼表达能力

> **📚 推荐刷题资料：**
> - 《Java 编程思想》
> - 《深入理解 Java 虚拟机》
> - LeetCode（Top 100 面试题）
> - 牛客网 / 力扣（大厂真题）

✅ **建议收藏，面试前快速回顾！** 🚀