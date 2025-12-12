package model.portOperation.transaction.cargoLogSheetFinalizationVsWise;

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

import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.util.ModelUtil;

@Entity
@Table(name="PO_LOGSHEET_SHOW_VIEW")
public class POLogsheetShowViewEBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id private String vcn;
	private String vessel_no, vessel_name, steamer_agent,finalize_flag ;
	
	
	private Date anchorage_date;
	@Temporal(TemporalType.DATE)
	@Transient private String anchorage_date_s;
	
	private Date sailed_date;
	@Temporal(TemporalType.DATE)
	@Transient private String sailed_date_s;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "vcn")
	@Transient private CargoLogSheetHdrEBean cargoLogSheet;
	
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
	public String getSteamer_agent() {
		return steamer_agent;
	}
	public void setSteamer_agent(String steamer_agent) {
		this.steamer_agent = steamer_agent;
	}
	public String getFinalize_flag() {
		return finalize_flag;
	}
	public void setFinalize_flag(String finalize_flag) {
		this.finalize_flag = finalize_flag;
	} 
	public Date getAnchorage_date() {
		return anchorage_date;
	}
	public void setAnchorage_date(Date anchorage_date) {
		this.anchorage_date = anchorage_date;
	}
	public String getAnchorage_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.anchorage_date);	
	}
	public void setAnchorage_date_s(String anchorage_date_s) {
		this.anchorage_date = ModelUtil.stringToDateTimeYYYY(anchorage_date_s);	
	}

	public Date getSailed_date() {
		return sailed_date;
	}
	public void setSailed_date(Date sailed_date) {
		this.sailed_date = sailed_date;
	}
	public String getSailed_date_s() {
		return ModelUtil.dateTimeYYYYToString(this.sailed_date);	
		
	}
	public void setSailed_date_s(String sailed_date_s) {
		this.sailed_date = ModelUtil.stringToDateTimeYYYY(sailed_date_s);	
	}
	public CargoLogSheetHdrEBean getCargoLogSheet() {
		return cargoLogSheet;
	}
	public void setCargoLogSheet(CargoLogSheetHdrEBean cargoLogSheet) {
		this.cargoLogSheet = cargoLogSheet;
	}
	
	
}
