package com.flipkart1;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.flipkart.config.AppConfig;
import com.flipkart.shopping.Shopping;

public class MainApp {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Shopping shopping = context.getBean(Shopping.class);

        shopping.doShopping();

        context.close();
    }
}