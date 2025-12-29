package com.krustykrab.ai;

public class RefactorAgent {
    public static void main(String[] args) throws Exception {
        GeminiClient ai = new GeminiClient();
        
        // 5.2.1 节中的待优化代码片段
        String codeToFix = "new Thread(() -> { while (true) { count++; Thread.sleep(1000); if (count >= 4) { ... } } }).start();";
        
        String prompt = "你是 JavaFX 专家。请将以下使用 while(true) 手动计数的代码重构为使用 javafx.concurrent.Task。"
                      + "要求：4秒延迟后跳转，确保线程安全。";

        String result = ai.getRefactoredCode(prompt, codeToFix);
        System.out.println("=== LLM 生成的重构方案 ===\n" + result);
    }
}