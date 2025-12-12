package model.portOperation.transaction.cargoLogSheetFinalizationVsWise;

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
@Table(name="PO_LOGSHEET_VESSEL_VIEW")
public class POLogsheetViewEBean implements Serializable{

private static final long serialVersionUID = 1L;
	
@Id private String vcn;
private String vessel_no, vessel_name, st_agent;

private Date anchorage_date;
@Temporal(TemporalType.DATE)
@Transient private String anchorage_date_s;

public String getVcn() {
	return vcn;
}
public void setVcn(String vcn) {
	this.vcn = vcn;
}
public String getVessel_no() {
	return vessel_no;
}
public void setVessel_no(String vessel_no) {
	this.vessel_no = vessel_no;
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
	return ModelUtil.dateYYYYToString(this.anchorage_date);	
}
public void setAnchorage_date_s(String anchorage_date_s) {
	this.anchorage_date = ModelUtil.stringToDateTimeYYYY(anchorage_date_s);	
}

}
