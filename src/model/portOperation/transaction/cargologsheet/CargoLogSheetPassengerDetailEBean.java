package model.portOperation.transaction.cargologsheet;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import model.util.IAuditEBean;
import model.util.ModelUtil;

@Entity
@IdClass(CargoLogSheetPassengerDetailPK.class)
@Table(name="PO_TD_LOGSHEET_PSNGR_TR")
public class CargoLogSheetPassengerDetailEBean implements IAuditEBean, Serializable
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String pssenger_srlno; 
	@Id private String log_sheet_no;
	
	private String boarding_disembark_flg; 
	@Transient private String boarding_disembark_flg_desc;
	
	private String tickit_id; 
	private String passenger_name;
	private String identification_doc; 
	private String identification_doc_id;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date boarding_disembark_time; 
	@Transient private String boarding_disembark_time_s;
	
	private String luggage_qty; 
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;

	private String no_of_psngr_embark;
	private String no_of_psngr_disembark;
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="log_sheet_no",referencedColumnName="log_sheet_no",insertable=false,updatable=false)
				  }
				)
	private CargoLogSheetHdrEBean cargologSheetHeader;
	
	public String getPssenger_srlno() {
		return pssenger_srlno;
	}

	public void setPssenger_srlno(String pssenger_srlno) {
		this.pssenger_srlno = pssenger_srlno;
	}

	public String getLog_sheet_no() {
		return log_sheet_no;
	}

	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}

	public String getBoarding_disembark_flg() {
		return boarding_disembark_flg;
	}

	public void setBoarding_disembark_flg(String boarding_disembark_flg) {
		this.boarding_disembark_flg = boarding_disembark_flg;
	}

	public String getTickit_id() {
		return tickit_id;
	}

	public void setTickit_id(String tickit_id) {
		this.tickit_id = tickit_id;
	}

	public String getPassenger_name() {
		return passenger_name;
	}

	public void setPassenger_name(String passenger_name) {
		this.passenger_name = passenger_name;
	}

	public String getIdentification_doc() {
		return identification_doc;
	}

	public void setIdentification_doc(String identification_doc) {
		this.identification_doc = identification_doc;
	}

	public String getIdentification_doc_id() {
		return identification_doc_id;
	}

	public void setIdentification_doc_id(String identification_doc_id) {
		this.identification_doc_id = identification_doc_id;
	}

	public Date getBoarding_disembark_time() {
		return boarding_disembark_time;
	}

	public void setBoarding_disembark_time(Date boarding_disembark_time) {
		this.boarding_disembark_time = boarding_disembark_time;
	}

	public String getBoarding_disembark_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.boarding_disembark_time);	
	}

	public void setBoarding_disembark_time_s(String boarding_disembark_time_s) {
		this.boarding_disembark_time_s = boarding_disembark_time_s;
		this.boarding_disembark_time=ModelUtil.stringToDateTimeYYYY(boarding_disembark_time_s);	
	}
	
	public String getLuggage_qty() {
		return luggage_qty;
	}

	public void setLuggage_qty(String luggage_qty) {
		this.luggage_qty = luggage_qty;
	}

	public String getCreated_by() {
		return created_by;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public Date getCreated_on() {
		return created_on;
	}

	public void setCreated_on(Date created_on) {
		this.created_on = created_on;
	}

	public String getModified_by() {
		return modified_by;
	}

	public void setModified_by(String modified_by) {
		this.modified_by = modified_by;
	}

	public Date getModified_on() {
		return modified_on;
	}

	public void setModified_on(Date modified_on) {
		this.modified_on = modified_on;
	}

	public CargoLogSheetHdrEBean getCargologSheetHeader() {
		return cargologSheetHeader;
	}

	public void setCargologSheetHeader(CargoLogSheetHdrEBean cargologSheetHeader) {
		this.cargologSheetHeader = cargologSheetHeader;
	}

	public String getBoarding_disembark_flg_desc() {
		if (this.boarding_disembark_flg != null) {
			if (this.boarding_disembark_flg.equals("B"))
				return "Board";
			if (this.boarding_disembark_flg.equals("D"))
				return "Dismark";
		}
		return boarding_disembark_flg_desc;
	}

	public void setBoarding_disembark_flg_desc(String boarding_disembark_flg_desc) {
		this.boarding_disembark_flg_desc = boarding_disembark_flg_desc;
	}

	public String getNo_of_psngr_embark() {
		return no_of_psngr_embark;
	}

	public void setNo_of_psngr_embark(String no_of_psngr_embark) {
		this.no_of_psngr_embark = no_of_psngr_embark;
	}

	public String getNo_of_psngr_disembark() {
		return no_of_psngr_disembark;
	}

	public void setNo_of_psngr_disembark(String no_of_psngr_disembark) {
		this.no_of_psngr_disembark = no_of_psngr_disembark;
	}
}
