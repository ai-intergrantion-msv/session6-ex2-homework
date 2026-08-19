package com.example.bank;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import java.util.function.Function;

@SpringBootApplication
public class BankApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(BankApplication.class, args);
        
        // Kiểm tra bean đã được đăng ký thành công chưa
        boolean hasBean = context.containsBean("bankTransferTool");
        System.out.println("==========================================================");
        System.out.println("Bean 'bankTransferTool' registered: " + hasBean);
        if (hasBean) {
            Object bean = context.getBean("bankTransferTool");
            System.out.println("Bean type: " + bean.getClass().getName());
            if (bean instanceof Function) {
                System.out.println("Spring Context đã đăng ký thành công Bean Function dưới dạng một AI Tool.");
            }
        }
        System.out.println("==========================================================");
    }
}
