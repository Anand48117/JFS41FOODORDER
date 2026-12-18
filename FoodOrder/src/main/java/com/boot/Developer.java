package com.boot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component
public class Developer {
	private FoodOrder computer;
	public Developer(@Qualifier("zomato") FoodOrder computer) {
		super();
		this.computer = computer;
	}

	public void startCoding() {
		computer.code();
	}
}
