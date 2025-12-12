package model.cargoOperation.transaction.depositAccount;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;

@Entity
@Table(name="PO_IA_EA_CLOSURE_VS_VIEW") 

public class DepositAccountViewEBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id private String vessel_no;
	private String vcn;
	private String vessel_name;
	private String st_agent;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date anchorage_date;
	@Transient
	private String anchorage_date_s;
	
	/* Added By Soumita */
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="vessel_no",insertable=false, updatable=false)
	@Transient private DepositAccountEBean depositAccountEBean;
	
	public String getVessel_no() {
		return vessel_no;
	}
	public void setVessel_no(String vessel_no) {
		this.vessel_no = vessel_no;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getVessel_name() {
		return vessel_name;
	}
	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}
	public String getSt_agent() {
		return st_agent;
	}
	public void setSt_agent(String st_agent) {
		this.st_agent = st_agent;
	}
	public Date getAnchorage_date() {
		return anchorage_date;
	}
	public void setAnchorage_date(Date anchorage_date) {
		this.anchorage_date = anchorage_date;
	}
	public String getAnchorage_date_s() {
		anchorage_date_s=ModelUtil.dateTimeYYYYToString(this.anchorage_date);
		return anchorage_date_s;
	}
	public void setAnchorage_date_s(String anchorage_date_s) {
		this.anchorage_date_s = anchorage_date_s;
		this.anchorage_date=ModelUtil.stringToDateTimeYYYY(this.anchorage_date_s);
	}
	
	/* Added By Soumita */
	public DepositAccountEBean getDepositAccountEBean() {
		return depositAccountEBean;
	}
	public void setDepositAccountEBean(DepositAccountEBean depositAccountEBean) {
		this.depositAccountEBean = depositAccountEBean;
	}
	

}
