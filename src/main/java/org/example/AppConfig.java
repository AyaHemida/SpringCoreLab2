package org.example;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(
        basePackages = "org.example",
        includeFilters ={
                @ComponentScan.Filter( type = FilterType.ANNOTATION, classes = MyAnnotation.class)
        }
)
public class AppConfig {
}
