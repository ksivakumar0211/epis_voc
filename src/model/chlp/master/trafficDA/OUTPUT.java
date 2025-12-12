package model.chlp.master.trafficDA;

import java.io.Serializable;



public class OUTPUT implements Serializable{
	private static final long serialVersionUID = 1L;

	public OUTPUT() {
    }
	
	private Item item;

	public Item getItem() {
		return item;
	}

	public void setItem(Item item) {
		this.item = item;
	}
	
	
}
