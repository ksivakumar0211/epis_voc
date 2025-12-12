package controller.util;

import java.io.Serializable;

public class KeyValue implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private String text,value;
	
	public KeyValue(String text, String value) {
		super();
		this.text = text;
		this.value = value;
	}
	
	public KeyValue(Object[] array) {
		this((String)array[0], (String)array[1]);
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}
	
	

}
