package com.venkatesh.spring.learn_spring_framework.game;

import org.springframework.stereotype.Component;

@Component
public class MarioGame implements GamingConsole{
    public void up() {
        System.out.println("mario jump");
    }

    public void down() {
        System.out.println("mario crouch");
    }

    public void left() {
        System.out.println("mario backward");
    }

    public void right() {
        System.out.println("mario forward");
    }
}

