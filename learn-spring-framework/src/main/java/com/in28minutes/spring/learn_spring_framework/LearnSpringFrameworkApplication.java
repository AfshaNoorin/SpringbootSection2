package com.in28minutes.spring.learn_spring_framework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import com.in28minutes.spring.learn_spring_framework.enterprise.web.MyWebController;
import com.in28minutes.spring.learn_spring_framework.game.GameRunner;
import com.in28minutes.spring.learn_spring_framework.game.PacmanGame;
import com.in28minutes.spring.learn_spring_framework.game.MarioGame; 

 @SpringBootApplication
 @ComponentScan("com.in28minutes.spring.learn_spring_framework.enterprise")
public class LearnSpringFrameworkApplication {

    public static void main(String[] args) {

//    	SuperContraGame game = new SuperContraGame();
//    	PacmanGame game = new PacmanGame();
//    	MarioGame game = new MarioGame();
    	
        ConfigurableApplicationContext context=SpringApplication.run(LearnSpringFrameworkApplication.class, args);
//        GameRunner runner=context.getBean(GameRunner.class);
//        runner.run();
        
        MyWebController runner=context.getBean(MyWebController.class);
        System.out.println(runner.returnValueFromBusinessService());
    }
}
