package Basic;

import java.awt.Component;
import java.awt.Rectangle;
import java.awt.event.PaintEvent;

public class Child extends PaintEvent {
	public Child(Component source, int id, Rectangle updateRect) {
		super(source, id, updateRect);
		// TODO Auto-generated constructor stub
	}

	public void nokia() {
		System.out.println("iam nokia from child");
		
	}
	
	public void royalEnfield() {
		System.out.println("iam royalEnfield from child");
		
	}
	public void house() {
		System.out.println("iam House from child");
		
	}
	public static void main(String[]args) {
		Child p=new Child();
	}
	
	}