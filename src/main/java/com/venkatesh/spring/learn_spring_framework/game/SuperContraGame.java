package com.venkatesh.spring.learn_spring_framework.game;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class SuperContraGame implements GamingConsole{
    public void up() {
        System.out.println("superContra jump");
    }

    public void down() {
        System.out.println("superContra crouch");
    }

    public void left() {
        System.out.println("superContra backward");
    }

    public void right() {
        System.out.println("superContra forward");
    }
}

