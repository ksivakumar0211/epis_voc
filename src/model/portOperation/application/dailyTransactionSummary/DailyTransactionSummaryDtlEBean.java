/*********************************************************************
*
* File Name:				DailyTransactionSummaryDtlEBean.java
* Date of Creation:		    16-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II; Plot 4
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

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumns;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.agent.master.registration.AgentRegistrationEBean;
//import model.portOperation.master.containerISOCode.ContainerISOCodeEBean;
//import model.portOperation.master.pcsPackageType.PCSPackageTypeEBean;
import model.util.IAuditEBean;
import model.util.ModelUtil;
import model.vessel.master.port.PortEBean;


@Entity
@IdClass(DailyTransactionSummaryDtlPK.class)
@Table(name="PO_TD_DLYSUM_PCS") 

public class DailyTransactionSummaryDtlEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String dlysum_document_number;
	@Id private String dlysum_amendment_number;   
	@Id private String dts_number;			 //Composite PK
	
	private String record_number;
	private String vcn;//Look Up	
	private String imo_no;
	
	private String bill_no;
	
	@Temporal(TemporalType.DATE) private Date bill_date;//Date // Mandatory Field
	
	@Transient private String bill_date_s;
		
	private String transaction_type;
	private String party_code; //Look Up
	
	private String party_name;
	private String total_amt;
	private String mode_of_transaction;
	private String dd_cheque_accnt_no;
	
	@Temporal(TemporalType.DATE) private Date dd_cheque_date;//Date 
	
	@Transient private String dd_cheque_date_s;
	
	private String bank_scroll_no;
	
	@Temporal(TemporalType.DATE) private Date bank_scroll_date;//Date // Mandatory Field
	
	@Transient private String bank_scroll_date_s;
	
	@Temporal(TemporalType.DATE) private Date payment_date;//Date 
	
	@Transient private String payment_date_s;
	
	private String checksum;
	private String created_by;
	private Date created_on;//Date
	private String modified_by;
	private Date modified_on;//Date
	
	@Transient private String transactionTypeDesc;
	
	/* *************************************************************************
	 * Mapping For DailyTransactionSummaryHdrEBean with Composite PK Starts Here
	 * *************************************************************************/
	
	@ManyToOne
	@JoinColumns({
			@JoinColumn(name="dlysum_document_number", referencedColumnName="dlysum_document_number", insertable=false, updatable=false),
			@JoinColumn(name="dlysum_amendment_number", referencedColumnName="dlysum_amendment_number", insertable=false, updatable=false)
				})
    private DailyTransactionSummaryHdrEBean dailyTransactionSummaryHdr;

	
	/* ********************************************************************
	 * Mapping For DailyTransactionSummaryHdrEBean with Composite PK Ends Here
	 * ********************************************************************/
	
	public DailyTransactionSummaryHdrEBean getDailyTransactionSummaryHdr() {
		return dailyTransactionSummaryHdr;
	}
	public void setDailyTransactionSummaryHdr(
			DailyTransactionSummaryHdrEBean dailyTransactionSummaryHdr) {
		this.dailyTransactionSummaryHdr = dailyTransactionSummaryHdr;
	}
	
	
	// Getters Setters for detail fields start
	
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
	public String getDts_number() {
		return dts_number;
	}
	public void setDts_number(String dts_number) {
		this.dts_number = dts_number;
	}
	public String getRecord_number() {
		return record_number;
	}
	public void setRecord_number(String record_number) {
		this.record_number = record_number;
	}
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
		//this.vcn = vesprocalInvEBean.getCalinv_vcn();
	}
	public String getImo_no() {
		return imo_no;
	}
	public void setImo_no(String imo_no) {
		this.imo_no = imo_no;
		//this.imo_no = vesprocalInvEBean.getImo_number();
	}
	public String getBill_no() {
		return bill_no;
	}
	public void setBill_no(String bill_no) {
		this.bill_no = bill_no;
	}
	public Date getBill_date() {
		return bill_date;
	}
	public void setBill_date(Date bill_date) {
		this.bill_date = bill_date;
	}
	public String getBill_date_s() {
		return ModelUtil.dateYYYYToString(this.bill_date);
	}
	public void setBill_date_s(String bill_date_s) {
		this.bill_date=ModelUtil.stringToDateYYYY(bill_date_s);
	}
	public String getTransaction_type() {
		return transaction_type;
	}
	public void setTransaction_type(String transaction_type) {
		this.transaction_type = transaction_type;
	}
	public String getParty_code() {
		return party_code;
	}
	public void setParty_code(String party_code) {
		this.party_code = party_code;
	}
	public String getParty_name() {
		return party_name;
	}
	public void setParty_name(String party_name) {
		this.party_name = party_name;
	}
	public String getTotal_amt() {
		return total_amt;
	}
	public void setTotal_amt(String total_amt) {
		this.total_amt = total_amt;
	}
	public String getMode_of_transaction() {
		return mode_of_transaction;
	}
	public void setMode_of_transaction(String mode_of_transaction) {
		this.mode_of_transaction = mode_of_transaction;
	}
	public String getDd_cheque_accnt_no() {
		return dd_cheque_accnt_no;
	}
	public void setDd_cheque_accnt_no(String dd_cheque_accnt_no) {
		this.dd_cheque_accnt_no = dd_cheque_accnt_no;
	}
	public Date getDd_cheque_date() {
		return dd_cheque_date;
	}
	public void setDd_cheque_date(Date dd_cheque_date) {
		this.dd_cheque_date = dd_cheque_date;
	}
	public String getDd_cheque_date_s() {
		return ModelUtil.dateYYYYToString(this.dd_cheque_date);
	}
	public void setDd_cheque_date_s(String dd_cheque_date_s) {
		this.dd_cheque_date=ModelUtil.stringToDateYYYY(dd_cheque_date_s);
	}
	public String getBank_scroll_no() {
		return bank_scroll_no;
	}
	public void setBank_scroll_no(String bank_scroll_no) {
		this.bank_scroll_no = bank_scroll_no;
	}
	public Date getBank_scroll_date() {
		return bank_scroll_date;
	}
	public void setBank_scroll_date(Date bank_scroll_date) {
		this.bank_scroll_date = bank_scroll_date;
	}
	public String getBank_scroll_date_s() {
		return ModelUtil.dateYYYYToString(this.bank_scroll_date);
	}
	public void setBank_scroll_date_s(String bank_scroll_date_s) {
		this.bank_scroll_date=ModelUtil.stringToDateYYYY(bank_scroll_date_s);
	}
	public Date getPayment_date() {
		return payment_date;
	}
	public void setPayment_date(Date payment_date) {
		this.payment_date = payment_date;
	}
	public String getPayment_date_s() {
		return ModelUtil.dateYYYYToString(this.payment_date);
	}
	public void setPayment_date_s(String payment_date_s) {
		this.payment_date=ModelUtil.stringToDateYYYY(payment_date_s);
	}
	public String getChecksum() {
		return checksum;
	}
	public void setChecksum(String checksum) {
		this.checksum = checksum;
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
	
	//Desc Flag Getter Setters
	public String getTransactionTypeDesc() {
		
		if(this.transaction_type != null)
		{
			if(this.transaction_type.equals("C"))
				return "Credit";
			else
				if(this.transaction_type.equals("D"))
					return "Debit";
				else
					return "...";
		}
		return transactionTypeDesc;
	}
	
	
	//For VCN Lookup (starts)
	@Transient private  String calinv_vcn;//It could be any name but for clarity it has the same name as it is in Entity Bean
	@Transient private String imo_number;
			
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vcn", insertable = false, updatable = false)
	private VesProCalINVEBean vesprocalInvEBean;
	
	//For VCN Lookup (ends)
	
	//Getter Setters for Look Up Mapping Of VesProCalINVEBean Starts
	public String getCalinv_vcn() {
		if(this.vesprocalInvEBean!=null){		
			return this.vesprocalInvEBean.getCalinv_vcn();
			}
		return calinv_vcn;
	}
	public void setCalinv_vcn(String calinv_vcn) {
		this.calinv_vcn = calinv_vcn;
	}
	public String getImo_number() {
		if(this.vesprocalInvEBean!=null){		
			return this.vesprocalInvEBean.getImo_number();
			}
		return imo_number;
	}
	public void setImo_number(String imo_number) {
		this.imo_number = imo_number;
	}
	public VesProCalINVEBean getVesprocalInvEBean() {
		return vesprocalInvEBean;
	}
	public void setVesprocalInvEBean(VesProCalINVEBean vesprocalInvEBean) {
		this.vesprocalInvEBean = vesprocalInvEBean;
	}
	//Getter Setters for Look Up Mapping Of VesProCalINVEBean Ends
	
	//For Agent Name Lookup (starts)
	@Transient private  String agent_nm;//It could be any name but for clarity it has the same name as it is in Entity Bean
	@Transient private String pcs_party_cd;
	
	
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "party_code", insertable = false, updatable = false)
	private AgentRegistrationEBean agentRegEBean;
	
	//For Agent Name Lookup (ends)
	
	//Getter Setters for Look Up Mapping Of AgentRegistrationEBean
	
		public void setTransactionTypeDesc(String transactionTypeDesc) {
			this.transactionTypeDesc = transactionTypeDesc;
		}
		public String getAgent_nm() {
			if(this.agentRegEBean!=null){		
				return this.agentRegEBean.getAgent_nm();
				}
			return agent_nm;
		}
		public void setAgent_nm(String agent_nm) {
			this.agent_nm = agent_nm;
		}
		public String getPcs_party_cd() {
			if(this.agentRegEBean!=null){		
				return this.agentRegEBean.getPcs_party_cd();
				}
			return pcs_party_cd;
		}
		public void setPcs_party_cd(String pcs_party_cd) {
			this.pcs_party_cd = pcs_party_cd;
		}
		public AgentRegistrationEBean getAgentRegEBean() {
			return agentRegEBean;
		}
		public void setAgentRegEBean(AgentRegistrationEBean agentRegEBean) {
			this.agentRegEBean = agentRegEBean;
		}
		//Getter Setters for Look Up Mapping Of AgentRegistrationEBean Ends

	// Getters Setters for fields end
}

