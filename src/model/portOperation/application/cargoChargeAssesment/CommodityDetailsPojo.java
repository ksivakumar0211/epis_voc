package model.portOperation.application.cargoChargeAssesment;

import java.io.Serializable;

public class CommodityDetailsPojo implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public CommodityDetailsPojo(){
		
	}
	private String RecordNumber;
	private String CommodityCode;
	private String CommodityDesc;
	
	public String getRecordNumber() {
		return RecordNumber;
	}
	public void setRecordNumber(String recordNumber) {
		RecordNumber = recordNumber;
	}
	public String getCommodityCode() {
		return CommodityCode;
	}
	public void setCommodityCode(String commodityCode) {
		CommodityCode = commodityCode;
	}
	public String getCommodityDesc() {
		return CommodityDesc;
	}
	public void setCommodityDesc(String commodityDesc) {
		CommodityDesc = commodityDesc;
	}
	
}
