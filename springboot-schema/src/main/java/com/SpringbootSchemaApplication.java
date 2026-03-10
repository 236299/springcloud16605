package com;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import java.io.IOException;

@EnableEurekaClient
@SpringBootApplication
@MapperScan(basePackages = {"com.dao"})
public class SpringbootSchemaApplication extends SpringBootServletInitializer{

	public static void main(String[] args) {
			int port = 8080;
		String portPrefix = "--server.port=";
		for (String arg : args) {
			if (arg.startsWith(portPrefix)) {
				port = Integer.parseInt(arg.substring(portPrefix.length()));
			}
		}
		SpringApplication.run(SpringbootSchemaApplication.class, args);
try {
	Runtime.getRuntime().exec("cmd /c start http://localhost:" + port+"/springcloud16605/front/dist/index.html");

	Runtime.getRuntime().exec("cmd /c start http://localhost:" + port+"/springcloud16605/admin/dist/index.html");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	@Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder applicationBuilder) {
        return applicationBuilder.sources(SpringbootSchemaApplication.class);
    }
}

