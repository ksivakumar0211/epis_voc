package model.containerOperations.transaction.containerDemandNote;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.ModelUtil;



@Entity
@Table(name = "CT_T_PORT_IN_CONT_STATUS")
public class PortInContStatusEBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String chit_no;
	private String container_no;
	private String rent_id;
	private String rent_life_flag;
	private String party_cd;
	
	@Temporal(TemporalType.DATE)
	Date in_date;
	@Transient String in_date_s;
	@Temporal(TemporalType.DATE)
	Date out_date;
	@Transient String out_date_s;
	
	@Transient String agNm;
	
	public String getChit_no() {
		return chit_no;
	}
	public void setChit_no(String chit_no) {
		this.chit_no = chit_no;
	}
	public String getContainer_no() {
		return container_no;
	}
	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}
	public String getRent_id() {
		return rent_id;
	}
	public void setRent_id(String rent_id) {
		this.rent_id = rent_id;
	}
	public String getRent_life_flag() {
		return rent_life_flag;
	}
	public void setRent_life_flag(String rent_life_flag) {
		this.rent_life_flag = rent_life_flag;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public Date getIn_date() {
		return in_date;
	}
	public void setIn_date(Date in_date) {
		this.in_date = in_date;
	}
	public String getIn_date_s() {
		in_date_s=ModelUtil.dateTimeYYYYToString(this.in_date);
		return in_date_s;
	}
	public void setIn_date_s(String in_date_s) {
		this.in_date_s = in_date_s;
		this.in_date=ModelUtil.stringToDateTimeYYYY(in_date_s);
	}
	public Date getOut_date() {
		return out_date;
	}
	public void setOut_date(Date out_date) {
		this.out_date = out_date;
	}
	public String getOut_date_s() {
		out_date_s=ModelUtil.dateTimeYYYYToString(this.out_date);
		return out_date_s;
	}
	public void setOut_date_s(String out_date_s) {
		this.out_date_s = out_date_s;
		this.out_date=ModelUtil.stringToDateTimeYYYY(out_date_s);
	}
	public String getAgNm() {
		return agNm;
	}
	public void setAgNm(String agNm) {
		this.agNm = agNm;
	}

}
