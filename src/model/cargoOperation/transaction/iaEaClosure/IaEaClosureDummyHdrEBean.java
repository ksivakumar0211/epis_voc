package model.cargoOperation.transaction.iaEaClosure;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;


public class IaEaClosureDummyHdrEBean  implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String vesselNo;
	private String vesselName;
	private String vcn;
	private String stAgent;
	
	@Temporal(TemporalType.DATE)
	private Date anchorageDate;
	@Transient String anchorageDate_s; 
	
	// Detail Mapping Starts //
	
	private List<IaEaClosureEBean> iaEabean;
	
	// Detail Mapping Ends //
	
	
	public String getVesselNo() {
		return vesselNo;
	}
	public void setVesselNo(String vesselNo) {
		this.vesselNo = vesselNo;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public List<IaEaClosureEBean> getIaEabean() {
		return iaEabean;
	}
	public void setIaEabean(List<IaEaClosureEBean> iaEabean) {
		this.iaEabean = iaEabean;
	}
	public String getStAgent() {
		return stAgent;
	}
	public void setStAgent(String stAgent) {
		this.stAgent = stAgent;
	}
	public String getVcn() {
		return vcn;
	}
	public Date getAnchorageDate() {
		return anchorageDate;
	}
	public void setAnchorageDate(Date anchorageDate) {
		this.anchorageDate = anchorageDate;
	}
	public String getAnchorageDate_s() {
		anchorageDate_s = ModelUtil.dateYYYYToString(this.anchorageDate);
		return anchorageDate_s;
	}
	public void setAnchorageDate_s(String anchorageDate_s) {
		this.anchorageDate_s = anchorageDate_s;
		this.anchorageDate = ModelUtil.stringToDateYYYY(anchorageDate_s);
	}
	
}
