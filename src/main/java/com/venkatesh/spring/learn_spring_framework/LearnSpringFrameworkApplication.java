package com.venkatesh.spring.learn_spring_framework;

import com.venkatesh.spring.learn_spring_framework.enterprise.example.web.MyWebController;
import com.venkatesh.spring.learn_spring_framework.game.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class LearnSpringFrameworkApplication {

	public static void main(String[] args) {

//		MarioGame game = new MarioGame();
//		SuperContraGame game = new SuperContraGame();

//		GamingConsole game = new MarioGame();
//		GameRunner runner = new GameRunner(game);
		ConfigurableApplicationContext context =
				SpringApplication.run(LearnSpringFrameworkApplication.class, args);

		GameRunner runner = context.getBean(GameRunner.class);
		runner.run();

		MyWebController controller = context.getBean(MyWebController.class);
		System.out.println(controller.returnValueFromBusinessService());
	}
}
