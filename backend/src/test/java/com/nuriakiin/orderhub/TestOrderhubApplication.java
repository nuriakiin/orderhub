package com.nuriakiin.orderhub;

import org.springframework.boot.SpringApplication;

public class TestOrderhubApplication {

	public static void main(String[] args) {
		SpringApplication.from(OrderhubApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
