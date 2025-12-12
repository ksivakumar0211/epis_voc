
/*********************************************************************
*
* File Name:				DailyTransactionSummaryHdrEBean.java
* Date of Creation:		    16-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.portOperation.application.dailyTransactionSummary;

import java.io.File;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;

@Entity
@IdClass(DailyTransactionSummaryHdrPK.class)
@Table(name="PO_TH_DLYSUM_PCS") 

public class DailyTransactionSummaryHdrEBean implements IAuditEBean, Serializable
{
	
	//Used for Serialization purpose
	private static final long serialVersionUID = 1L;
	
	//Composite PK
	@Id private String dlysum_document_number;//PK
	@Id private String dlysum_amendment_number;//PK
	
	private String record_type;
	private String bank_code;
	
	private String port_code;
	 
	//For Port Name Lookup (starts)
	@Transient private  String port_nm;//It could be any name but for clarity it has the same name as it is in Entity Bean
	@Transient private String pcs_port_cd;
	
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "port_code", insertable = false, updatable = false)
	private PortEBean portEBean;
	
	
	//For Port Name Lookup (ends)
	
	private String port_accnt_no;
	private String credited_amt;
	private String debited_amt;
	private String balance_amt;
	private String cheque_deposite_not_credite;
	
	@Temporal(TemporalType.DATE) private Date date_of_trans;//Date // Mandatory Field	
	
	@Transient private String date_of_trans_s;
	
	@Temporal(TemporalType.DATE) private Date msg_generation_date;//Date // Mandatory Field
	
	@Transient private String msg_generation_date_s;
	
	@Temporal(TemporalType.TIMESTAMP) private Date msg_generation_time;//Date // Mandatory Field
	
	@Transient private String msg_generation_time_s;
	
	private String status_flag;
	private String dlysum_closure;
	private String dlysum_activity;
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP) private Date created_on;//Date
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP) private Date modified_on;//Date
	@Temporal(TemporalType.TIMESTAMP) private Date pcs_client_time;//Date
	@Temporal(TemporalType.TIMESTAMP) private Date msg_trailer_date;//Date
	
	private String zone_id;
	
	
	@Transient private String statusFlagDesc;
	
	@Transient private String xmlPath_msg;
	@Transient private File xmlPath;
	@Transient private String xmlPathContentType;
	@Transient private String xmlPathFileName;
	@Transient private String xmlPath_file;	
	
	
	/* ***************************************************
	 * Mapping for DailyTransactionSummaryDtlEBean Starts Here
	 * ***************************************************/
	
	@OneToMany(mappedBy="dailyTransactionSummaryHdr",cascade=CascadeType.ALL)
	private List<DailyTransactionSummaryDtlEBean> dailyTransactionSummaryDtl;	
	
	
	/* ****************************************************
	 * Mapping for DailyTransactionSummaryDtlEBean Ends Here
	 * ****************************************************/
	public List<DailyTransactionSummaryDtlEBean> getDailyTransactionSummaryDtl() {
		return dailyTransactionSummaryDtl;
	}
	public void setDailyTransactionSummaryDtl(
			List<DailyTransactionSummaryDtlEBean> dailyTransactionSummaryDtl) {
		this.dailyTransactionSummaryDtl = dailyTransactionSummaryDtl;
	}
	
	
	// Getters Setters for fields start
	
	public String getDlysum_document_number() {
		return dlysum_document_number;
	}
	
	public void setDlysum_document_number(String dlysum_document_number) {
		this.dlysum_document_number = dlysum_document_number;
	}
	public String getDlysum_amendment_number() {
		return dlysum_amendment_number;
	}
	public void setDlysum_amendment_number(String dlysum_amendment_number) {
		this.dlysum_amendment_number = dlysum_amendment_number;
	}
	public String getRecord_type() {
		return record_type;
	}
	public void setRecord_type(String record_type) {
		this.record_type = record_type;
	}
	public String getBank_code() {
		return bank_code;
	}
	public void setBank_code(String bank_code) {
		this.bank_code = bank_code;
	}
	public String getPort_code() {
		return port_code;
	}
	public void setPort_code(String port_code) {
		this.port_code = port_code;
	}
	public String getPort_accnt_no() {
		return port_accnt_no;
	}
	public void setPort_accnt_no(String port_accnt_no) {
		this.port_accnt_no = port_accnt_no;
	}
	public String getCredited_amt() {
		return credited_amt;
	}
	public void setCredited_amt(String credited_amt) {
		this.credited_amt = credited_amt;
	}
	public String getDebited_amt() {
		return debited_amt;
	}
	public void setDebited_amt(String debited_amt) {
		this.debited_amt = debited_amt;
	}
	public String getBalance_amt() {
		return balance_amt;
	}
	public void setBalance_amt(String balance_amt) {
		this.balance_amt = balance_amt;
	}
	public String getCheque_deposite_not_credite() {
		return cheque_deposite_not_credite;
	}
	public void setCheque_deposite_not_credite(String cheque_deposite_not_credite) {
		this.cheque_deposite_not_credite = cheque_deposite_not_credite;
	}
	public Date getDate_of_trans() {
		return date_of_trans;
	}
	
	public void setDate_of_trans(Date date_of_trans) {
		this.date_of_trans = date_of_trans;
	}
	public String getDate_of_trans_s() {
		return ModelUtil.dateYYYYToString(this.date_of_trans);
	}
	public void setDate_of_trans_s(String date_of_trans_s) {
		this.date_of_trans=ModelUtil.stringToDateYYYY(date_of_trans_s);
	}
	public Date getMsg_generation_date() {
		return msg_generation_date;
	}
	public void setMsg_generation_date(Date msg_generation_date) {
		this.msg_generation_date = msg_generation_date;
	}
	public String getMsg_generation_date_s() {
		return ModelUtil.dateYYYYToString(this.msg_generation_date);
	}
	public void setMsg_generation_date_s(String msg_generation_date_s) {
		this.msg_generation_date=ModelUtil.stringToDateYYYY(msg_generation_date_s);
	}
	public Date getMsg_generation_time() {
		return msg_generation_time;
	}
	public void setMsg_generation_time(Date msg_generation_time) {
		this.msg_generation_time = msg_generation_time;
	}
	public String getMsg_generation_time_s() {
		return ModelUtil.dateTimeYYYYToString(this.msg_generation_time);
	}
	public void setMsg_generation_time_s(String msg_generation_time_s) {
		this.msg_generation_time=ModelUtil.stringToDateTimeYYYY(msg_generation_time_s);
	}
	public String getStatus_flag() {
		return status_flag;
	}
	public void setStatus_flag(String status_flag) {
		this.status_flag = status_flag;
	}
	public String getDlysum_closure() {
		return dlysum_closure;
	}
	public void setDlysum_closure(String dlysum_closure) {
		this.dlysum_closure = dlysum_closure;
	}
	public String getDlysum_activity() {
		return dlysum_activity;
	}
	public void setDlysum_activity(String dlysum_activity) {
		this.dlysum_activity = dlysum_activity;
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
	public Date getPcs_client_time() {
		return pcs_client_time;
	}
	public void setPcs_client_time(Date pcs_client_time) {
		this.pcs_client_time = pcs_client_time;
	}
	public Date getMsg_trailer_date() {
		return msg_trailer_date;
	}
	public void setMsg_trailer_date(Date msg_trailer_date) {
		this.msg_trailer_date = msg_trailer_date;
	}
	
	public String getZone_id() {
		return zone_id;
	}
	public void setZone_id(String zone_id) {
		this.zone_id = zone_id;
	}
	
	
	public String getStatusFlagDesc() {
		if(this.status_flag != null)
		{
			if(this.status_flag.equals("D"))
				return "Draft";
			else
				if(this.status_flag.equals("S"))
					return "Submit";
				else
					return "...";
		}
		return statusFlagDesc;
	}
	
	public void setStatusFlagDesc(String statusFlagDesc) {
		this.statusFlagDesc = statusFlagDesc;

	}
	
	public String getXmlPath_msg() {
		return xmlPath_msg;
	}
	public void setXmlPath_msg(String xmlPath_msg) {
		this.xmlPath_msg = xmlPath_msg;
	}
	public File getXmlPath() {
		return xmlPath;
	}
	public void setXmlPath(File xmlPath) {
		this.xmlPath = xmlPath;
	}
	public String getXmlPathContentType() {
		return xmlPathContentType;
	}
	public void setXmlPathContentType(String xmlPathContentType) {
		this.xmlPathContentType = xmlPathContentType;
	}
	public String getXmlPathFileName() {
		return xmlPathFileName;
	}
	public void setXmlPathFileName(String xmlPathFileName) {
		this.xmlPathFileName = xmlPathFileName;
	}
	public String getXmlPath_file() {
		return xmlPath_file;
	}
	public void setXmlPath_file(String xmlPath_file) {
		this.xmlPath_file = xmlPath_file;
	}
	
	//Getter Setters for Look Up Mapping Of PortEBean
	public String getPort_nm() {
		if(this.portEBean!=null){		
		return this.portEBean.getPort_nm();
		}
		return port_nm;
	}
	public void setPort_nm(String port_nm) {
		this.port_nm = port_nm;
	}
	public String getPcs_port_cd() {
		if(this.portEBean!=null){
			
			return this.portEBean.getPcs_port_cd();
			}
		return pcs_port_cd;
	}
	public void setPcs_port_cd(String pcs_port_cd) {
		this.pcs_port_cd = pcs_port_cd;
	}
	public PortEBean getPortEBean() {
		return portEBean;
	}
	public void setPortEBean(PortEBean portEBean) {
		this.portEBean = portEBean;
	}
	
	
	//Getters Setters for fields end
	
	
	
}
