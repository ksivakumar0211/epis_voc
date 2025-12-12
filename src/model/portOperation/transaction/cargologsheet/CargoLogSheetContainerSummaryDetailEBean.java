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

@Entity
@IdClass(CargoLogSheetContainerSummaryDetailPK.class)
@Table(name="PO_TD_LOGSHEET_CONT_SUMM_TR")
public class CargoLogSheetContainerSummaryDetailEBean implements IAuditEBean, Serializable
{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String cont_log_srlno; 
	@Id private String log_sheet_no; 
	private String ia_20e; 
	private String ia_20l; 
	private String ia_40e; 
	private String ia_40l; 
	private String ia_gt_40e;
	private String ia_gt_40l;
	private String ia_total;
	private String ia_teus;
	private String ea_20e;
	private String ea_20l; 
	private String ea_40e;
	private String ea_40l;
	private String ea_gt_40e;
	private String ea_gt_40l;
	private String ea_total;
	private String ea_teus;
	private String ra_20e;
	private String ra_20l; 
	private String ra_40e; 
	private String ra_40l; 
	private String ra_gt_40e;
	private String ra_gt_40l; 
	private String ra_total;
	private String ra_teus;
	
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String total_20e;
	@Transient private String total_20l;
	@Transient private String total_40e;
	@Transient private String total_40l;
	@Transient private String total_gt_40e;
	@Transient private String total_gt_40l;
	
	@Transient private String gross_count;
	@Transient private String gross_teus;
	@Transient private String gross_teus_fixed;
	@Transient private String gross_tons;
	
	@Transient private String t20e_teus; 
	@Transient private String t20l_teus; 
	@Transient private String t40e_teus; 
	@Transient private String t40l_teus; 
	@Transient private String tgt_40e_teus; 
	@Transient private String tgt_40l_teus; 
	
	@Transient private String t20e_tons; 
	@Transient private String t20l_tons; 
	@Transient private String t40e_tons; 
	@Transient private String t40l_tons; 
	@Transient private String tgt_40e_tons; 
	@Transient private String tgt_40l_tons; 
	
	@ManyToOne
	@JoinColumns(
				  {
				 	@JoinColumn(name="log_sheet_no",referencedColumnName="log_sheet_no",insertable=false,updatable=false)
				  }
				)
	private CargoLogSheetHdrEBean cargologSheetHeader;
	
	public String getCont_log_srlno() {
		return cont_log_srlno;
	}
	public void setCont_log_srlno(String cont_log_srlno) {
		this.cont_log_srlno = cont_log_srlno;
	}
	public String getLog_sheet_no() {
		return log_sheet_no;
	}
	public void setLog_sheet_no(String log_sheet_no) {
		this.log_sheet_no = log_sheet_no;
	}
	public String getIa_20e() {
		return ia_20e;
	}
	public void setIa_20e(String ia_20e) {
		this.ia_20e = ia_20e;
	}
	public String getIa_20l() {
		return ia_20l;
	}
	public void setIa_20l(String ia_20l) {
		this.ia_20l = ia_20l;
	}
	public String getIa_40e() {
		return ia_40e;
	}
	public void setIa_40e(String ia_40e) {
		this.ia_40e = ia_40e;
	}
	public String getIa_40l() {
		return ia_40l;
	}
	public void setIa_40l(String ia_40l) {
		this.ia_40l = ia_40l;
	}
	public String getIa_gt_40e() {
		return ia_gt_40e;
	}
	public void setIa_gt_40e(String ia_gt_40e) {
		this.ia_gt_40e = ia_gt_40e;
	}
	public String getIa_gt_40l() {
		return ia_gt_40l;
	}
	public void setIa_gt_40l(String ia_gt_40l) {
		this.ia_gt_40l = ia_gt_40l;
	}
	public String getIa_total() {
		return ia_total;
	}
	public void setIa_total(String ia_total) {
		this.ia_total = ia_total;
	}
	public String getIa_teus() {
		return ia_teus;
	}
	public void setIa_teus(String ia_teus) {
		this.ia_teus = ia_teus;
	}
	public String getEa_20e() {
		return ea_20e;
	}
	public void setEa_20e(String ea_20e) {
		this.ea_20e = ea_20e;
	}
	public String getEa_20l() {
		return ea_20l;
	}
	public void setEa_20l(String ea_20l) {
		this.ea_20l = ea_20l;
	}
	public String getEa_40e() {
		return ea_40e;
	}
	public void setEa_40e(String ea_40e) {
		this.ea_40e = ea_40e;
	}
	public String getEa_40l() {
		return ea_40l;
	}
	public void setEa_40l(String ea_40l) {
		this.ea_40l = ea_40l;
	}
	public String getEa_gt_40e() {
		return ea_gt_40e;
	}
	public void setEa_gt_40e(String ea_gt_40e) {
		this.ea_gt_40e = ea_gt_40e;
	}
	public String getEa_gt_40l() {
		return ea_gt_40l;
	}
	public void setEa_gt_40l(String ea_gt_40l) {
		this.ea_gt_40l = ea_gt_40l;
	}
	public String getEa_total() {
		return ea_total;
	}
	public void setEa_total(String ea_total) {
		this.ea_total = ea_total;
	}
	public String getEa_teus() {
		return ea_teus;
	}
	public void setEa_teus(String ea_teus) {
		this.ea_teus = ea_teus;
	}
	public String getRa_20e() {
		return ra_20e;
	}
	public void setRa_20e(String ra_20e) {
		this.ra_20e = ra_20e;
	}
	public String getRa_20l() {
		return ra_20l;
	}
	public void setRa_20l(String ra_20l) {
		this.ra_20l = ra_20l;
	}
	public String getRa_40e() {
		return ra_40e;
	}
	public void setRa_40e(String ra_40e) {
		this.ra_40e = ra_40e;
	}
	public String getRa_40l() {
		return ra_40l;
	}
	public void setRa_40l(String ra_40l) {
		this.ra_40l = ra_40l;
	}
	public String getRa_gt_40e() {
		return ra_gt_40e;
	}
	public void setRa_gt_40e(String ra_gt_40e) {
		this.ra_gt_40e = ra_gt_40e;
	}
	public String getRa_gt_40l() {
		return ra_gt_40l;
	}
	public void setRa_gt_40l(String ra_gt_40l) {
		this.ra_gt_40l = ra_gt_40l;
	}
	public String getRa_total() {
		return ra_total;
	}
	public void setRa_total(String ra_total) {
		this.ra_total = ra_total;
	}
	public String getRa_teus() {
		return ra_teus;
	}
	public void setRa_teus(String ra_teus) {
		this.ra_teus = ra_teus;
	}
	public CargoLogSheetHdrEBean getCargologSheetHeader() {
		return cargologSheetHeader;
	}
	public void setCargologSheetHeader(CargoLogSheetHdrEBean cargologSheetHeader) {
		this.cargologSheetHeader = cargologSheetHeader;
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
	public String getTotal_20e() {
		return total_20e;
	}
	public void setTotal_20e(String total_20e) {
		this.total_20e = total_20e;
	}
	public String getTotal_20l() {
		return total_20l;
	}
	public void setTotal_20l(String total_20l) {
		this.total_20l = total_20l;
	}
	public String getTotal_40e() {
		return total_40e;
	}
	public void setTotal_40e(String total_40e) {
		this.total_40e = total_40e;
	}
	public String getTotal_40l() {
		return total_40l;
	}
	public void setTotal_40l(String total_40l) {
		this.total_40l = total_40l;
	}
	public String getTotal_gt_40e() {
		return total_gt_40e;
	}
	public void setTotal_gt_40e(String total_gt_40e) {
		this.total_gt_40e = total_gt_40e;
	}
	public String getTotal_gt_40l() {
		return total_gt_40l;
	}
	public void setTotal_gt_40l(String total_gt_40l) {
		this.total_gt_40l = total_gt_40l;
	}
	public String getGross_count() {
		return gross_count;
	}
	public void setGross_count(String gross_count) {
		this.gross_count = gross_count;
	}
	public String getGross_teus() {
		return gross_teus;
	}
	public void setGross_teus(String gross_teus) {
		this.gross_teus = gross_teus;
	}
	public String getGross_teus_fixed() {
		return gross_teus_fixed;
	}
	public void setGross_teus_fixed(String gross_teus_fixed) {
		this.gross_teus_fixed = gross_teus_fixed;
	}
	public String getGross_tons() {
		return gross_tons;
	}
	public void setGross_tons(String gross_tons) {
		this.gross_tons = gross_tons;
	}
	public String getT20e_teus() {
		return t20e_teus;
	}
	public void setT20e_teus(String t20e_teus) {
		this.t20e_teus = t20e_teus;
	}
	public String getT20l_teus() {
		return t20l_teus;
	}
	public void setT20l_teus(String t20l_teus) {
		this.t20l_teus = t20l_teus;
	}
	public String getT40e_teus() {
		return t40e_teus;
	}
	public void setT40e_teus(String t40e_teus) {
		this.t40e_teus = t40e_teus;
	}
	public String getT40l_teus() {
		return t40l_teus;
	}
	public void setT40l_teus(String t40l_teus) {
		this.t40l_teus = t40l_teus;
	}
	public String getTgt_40e_teus() {
		return tgt_40e_teus;
	}
	public void setTgt_40e_teus(String tgt_40e_teus) {
		this.tgt_40e_teus = tgt_40e_teus;
	}
	public String getTgt_40l_teus() {
		return tgt_40l_teus;
	}
	public void setTgt_40l_teus(String tgt_40l_teus) {
		this.tgt_40l_teus = tgt_40l_teus;
	}
	public String getT20e_tons() {
		return t20e_tons;
	}
	public void setT20e_tons(String t20e_tons) {
		this.t20e_tons = t20e_tons;
	}
	public String getT20l_tons() {
		return t20l_tons;
	}
	public void setT20l_tons(String t20l_tons) {
		this.t20l_tons = t20l_tons;
	}
	public String getT40e_tons() {
		return t40e_tons;
	}
	public void setT40e_tons(String t40e_tons) {
		this.t40e_tons = t40e_tons;
	}
	public String getT40l_tons() {
		return t40l_tons;
	}
	public void setT40l_tons(String t40l_tons) {
		this.t40l_tons = t40l_tons;
	}
	public String getTgt_40e_tons() {
		return tgt_40e_tons;
	}
	public void setTgt_40e_tons(String tgt_40e_tons) {
		this.tgt_40e_tons = tgt_40e_tons;
	}
	public String getTgt_40l_tons() {
		return tgt_40l_tons;
	}
	public void setTgt_40l_tons(String tgt_40l_tons) {
		this.tgt_40l_tons = tgt_40l_tons;
	}
}
