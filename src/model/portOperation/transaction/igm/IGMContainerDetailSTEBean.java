package model.portOperation.transaction.igm;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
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
@IdClass(IGMContainerDetailPK.class)
@Table(name="PO_TD_CHPOI03_IGM_CONT_PCS_ST")
public class IGMContainerDetailSTEBean implements IAuditEBean,Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Transient private static DateFormat pcsDateFormat = new SimpleDateFormat("ddMMyyyy");
	
	@Id private String chpoi03_document_number;
	@Id private String chpoi03_amendment_number;
	@Id private String chpoi03_cont_srl_no;
	
	private String message_type;
	private String custom_house_code;
	private String imo_code_of_vessel;
	private String vessel_code;
	private String voyage_no;
	private String igm_no;
	
	@Temporal(TemporalType.DATE)
	private Date igm_date;
	@Transient private String igm_date_s;
	
	private String line_no;
	private String sub_line_no;
	private String container_no;
	private String container_seal_no;
	
	private String container_agent_code;
	//@Transient private String container_agent_desc;
	
	private String container_status;
	@Transient private String containerStatusDesc;
	
	private String total_no_of_packages_in_cont;
	private String container_weight;
	private String iso_code;
	
	private String soc_flag;
	@Transient private String socFlagDesc;
	
	private String created_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	
	private String modified_by;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@ManyToOne
	@JoinColumns(
		{
		 @JoinColumn(name="chpoi03_document_number",referencedColumnName="chpoi03_document_number",insertable=false, updatable=false),
		 @JoinColumn(name="chpoi03_amendment_number",referencedColumnName="chpoi03_amendment_number",insertable=false, updatable=false)
		}
	)
	
	private IGMHeaderSTEBean igmManifestHeader;
	
	
	
	public String getContainerStatusDesc() {
		if(this.container_status != null)
		{
			if(this.container_status.equals("NOR"))
				return "Normal";
			else 
				if(this.container_status.equals("REF"))
					return "Reffer";
				else
					return "...";
		}
		return containerStatusDesc;
	}

	public void setContainerStatusDesc(String containerStatusDesc) {
		this.containerStatusDesc = containerStatusDesc;
	}

	public String getSocFlagDesc() {
		if(this.soc_flag != null)
		{
			if(this.soc_flag.equals("N"))
				return "No";
			else 
				if(this.soc_flag.equals("Y"))
					return "Yes";
				else
					return "...";
		}
		return socFlagDesc;
	}

	public void setSocFlagDesc(String socFlagDesc) {
		this.socFlagDesc = socFlagDesc;
	}

	public String getChpoi03_cont_srl_no() {
		return chpoi03_cont_srl_no;
	}

	public void setChpoi03_cont_srl_no(String chpoi03_cont_srl_no) {
		this.chpoi03_cont_srl_no = chpoi03_cont_srl_no;
	}

	public String getChpoi03_document_number() {
		return chpoi03_document_number;
	}

	public void setChpoi03_document_number(String chpoi03_document_number) {
		this.chpoi03_document_number = chpoi03_document_number;
	}

	public String getChpoi03_amendment_number() {
		return chpoi03_amendment_number;
	}

	public void setChpoi03_amendment_number(String chpoi03_amendment_number) {
		this.chpoi03_amendment_number = chpoi03_amendment_number;
	}

	public String getMessage_type() {
		return message_type;
	}

	public void setMessage_type(String message_type) {
		this.message_type = message_type;
	}

	public String getCustom_house_code() {
		return custom_house_code;
	}

	public void setCustom_house_code(String custom_house_code) {
		this.custom_house_code = custom_house_code;
	}

	public String getImo_code_of_vessel() {
		return imo_code_of_vessel;
	}

	public void setImo_code_of_vessel(String imo_code_of_vessel) {
		this.imo_code_of_vessel = imo_code_of_vessel;
	}

	public String getVessel_code() {
		return vessel_code;
	}

	public void setVessel_code(String vessel_code) {
		this.vessel_code = vessel_code;
	}

	public String getVoyage_no() {
		return voyage_no;
	}

	public void setVoyage_no(String voyage_no) {
		this.voyage_no = voyage_no;
	}

	public String getIgm_no() {
		return igm_no;
	}

	public void setIgm_no(String igm_no) {
		this.igm_no = igm_no;
	}

	public Date getIgm_date() {
		return igm_date;
	}

	public void setIgm_date(Date igm_date) {
		this.igm_date = igm_date;
	}

	public String getIgm_date_s() {
		igm_date_s=this.pcsDateFormatString(this.igm_date);
		return igm_date_s;
	}

	public void setIgm_date_s(String igm_date_s) {
		this.igm_date_s = igm_date_s;
		this.igm_date=this.stringPcsDateFormat(igm_date_s);
	}
	
	public String getLine_no() {
		return line_no;
	}

	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}

	public String getSub_line_no() {
		return sub_line_no;
	}

	public void setSub_line_no(String sub_line_no) {
		this.sub_line_no = sub_line_no;
	}

	public String getContainer_no() {
		return container_no;
	}

	public void setContainer_no(String container_no) {
		this.container_no = container_no;
	}

	public String getContainer_seal_no() {
		return container_seal_no;
	}

	public void setContainer_seal_no(String container_seal_no) {
		this.container_seal_no = container_seal_no;
	}

	public String getContainer_agent_code() {
		return container_agent_code;
	}

	public void setContainer_agent_code(String container_agent_code) {
		this.container_agent_code = container_agent_code;
	}

	public String getContainer_status() {
		return container_status;
	}

	public void setContainer_status(String container_status) {
		this.container_status = container_status;
	}

	public String getTotal_no_of_packages_in_cont() {
		return total_no_of_packages_in_cont;
	}

	public void setTotal_no_of_packages_in_cont(String total_no_of_packages_in_cont) {
		this.total_no_of_packages_in_cont = total_no_of_packages_in_cont;
	}

	public String getContainer_weight() {
		return container_weight;
	}

	public void setContainer_weight(String container_weight) {
		this.container_weight = container_weight;
	}

	public String getIso_code() {
		return iso_code;
	}

	public void setIso_code(String iso_code) {
		this.iso_code = iso_code;
	}

	public String getSoc_flag() {
		return soc_flag;
	}

	public void setSoc_flag(String soc_flag) {
		this.soc_flag = soc_flag;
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
	
	public static DateFormat getPcsDateFormat() {
		return pcsDateFormat;
	}

	public static void setPcsDateFormat(DateFormat pcsDateFormat) {
		IGMContainerDetailSTEBean.pcsDateFormat = pcsDateFormat;
	}

	public IGMHeaderSTEBean getIgmManifestHeader() {
		return igmManifestHeader;
	}

	public void setIgmManifestHeader(IGMHeaderSTEBean igmManifestHeader) {
		this.igmManifestHeader = igmManifestHeader;
	}


	private String pcsDateFormatString(Date date) {
		if (date == null)
			return "";
		String s = pcsDateFormat.format(date);
		return s;
	}
	
	private Date stringPcsDateFormat(String date_s) {
		Date date = null;
		try {
			date = pcsDateFormat.parse(date_s);
		} catch (Exception e) {			//'ParseException' has been commented on 22.11.2012 by Prosenjit
		}
		return date;
	}

}
