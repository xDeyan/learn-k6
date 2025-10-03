package bg.dyurukov.learnk6;

import org.springframework.boot.SpringApplication;

public class TestLearnK6Application {

    public static void main(String[] args) {
        SpringApplication.from(LearnK6Application::main).with(TestcontainersConfiguration.class).run(args);
    }

}
