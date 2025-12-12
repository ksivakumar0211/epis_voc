package model.chlp.master.trafficDA;

import java.io.Serializable;

public class Item implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public Item() {
       }
	private String DA_EFFECTIVE_DATE ;
    private String DA_PERCENTAGE ;
    
	public String getDA_EFFECTIVE_DATE() {
		return DA_EFFECTIVE_DATE;
	}
	public void setDA_EFFECTIVE_DATE(String dA_EFFECTIVE_DATE) {
		DA_EFFECTIVE_DATE = dA_EFFECTIVE_DATE;
	}
	public String getDA_PERCENTAGE() {
		return DA_PERCENTAGE;
	}
	public void setDA_PERCENTAGE(String dA_PERCENTAGE) {
		DA_PERCENTAGE = dA_PERCENTAGE;
	}
    
    
}
