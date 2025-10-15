//package com.atguigu.mybatisplus;
//
//import org.mybatis.spring.annotation.MapperScan;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//
//// 扫描mapper包，路径必须和你实际的Mapper接口包一致
//@MapperScan("com.atguigu.mybatisplus.mapper")
//@SpringBootApplication
//public class MybatisPlusDemoApplication {
//    public static void main(String[] args) {
//        SpringApplication.run(MybatisPlusDemoApplication.class, args);
//    }
//}
package com.atguigu.mybatisplus;

import org.mybatis.spring.annotation.MapperScan; // <-- 1. Import this
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.atguigu.mybatisplus.mapper") // <-- 2. Add this line
public class MybatisPlusDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(MybatisPlusDemoApplication.class, args);
    }

}