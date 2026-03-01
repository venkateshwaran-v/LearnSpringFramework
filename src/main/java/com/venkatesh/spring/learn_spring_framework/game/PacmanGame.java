package com.venkatesh.spring.learn_spring_framework.game;


import org.springframework.stereotype.Component;

@Component
public class PacmanGame implements GamingConsole{
    public void up() {
        System.out.println("pacman jump");
    }

    public void down() {
        System.out.println("pacman crouch");
    }

    public void left() {
        System.out.println("pacman backward");
    }

    public void right() {
        System.out.println("pacman forward");
    }
}

