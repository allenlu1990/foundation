package com.demandplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * 启动程序
 *
 * @author ruoyi
 */
@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@EnableAsync
public class DemandPlatformApplication {
    public static void main(String[] args) {
        System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(DemandPlatformApplication.class, args);
        System.out.println("   ___              __               \n" +
                "  / _ \\___ ___ ____/ /_ __  ___ ____ \n" +
                " / , _/ -_) _ `/ _  / // / / _ `/ _ \\\n" +
                "/_/|_|\\__/\\_,_/\\_,_/\\_, /  \\_, /\\___/\n" +
                "                   /___/  /___/      ");
    }
}
