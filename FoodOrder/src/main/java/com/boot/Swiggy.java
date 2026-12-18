package com.boot;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
@Component
public class Swiggy implements FoodOrder {
	@Override
	public void code() {
		System.out.println("ordered from Swiggy................");
	}

}
