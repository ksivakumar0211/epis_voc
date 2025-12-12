/*********************************************************************
*
* File Name:				SurveyReportIAEAViewEBean.java
* Date of Creation:		    17-AUG-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent a view in a database.  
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

package model.portOperation.transaction.surveyReport;

import java.io.Serializable;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.JoinColumn;
import javax.persistence.JoinColumns;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;


@Entity
@IdClass(SurveyReportIAEAViewPK.class)
@Table(name = "PO_TH_IA_EA_VW184")
public class SurveyReportIAEAViewEBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String vcn, ia_ea_no; /* Composite PK. */	
		
	private String item_no;
	private String application_type;
	private String agent_name;
	private String party_cd;
	private String cargo_cd;
	private String description_of_goods;
	private String cargo_type_desc;
	private String cargo_type_cd;
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumns(
				{
					@JoinColumn(name = "vcn"),
					@JoinColumn(name = "ia_ea_no")
				}
			)	
	@Transient private SurveyReportEBean surveyReportEBean;
	
	
	
	public String getVcn() {
		return vcn;
	}
	public void setVcn(String vcn) {
		this.vcn = vcn;
	}
	public String getIa_ea_no() {
		return ia_ea_no;
	}
	public void setIa_ea_no(String ia_ea_no) {
		this.ia_ea_no = ia_ea_no;
	}
	public String getItem_no() {
		return item_no;
	}
	public void setItem_no(String item_no) {
		this.item_no = item_no;
	}
	public String getApplication_type() {
		return application_type;
	}
	public void setApplication_type(String application_type) {
		this.application_type = application_type;
	}
	public String getAgent_name() {
		return agent_name;
	}
	public void setAgent_name(String agent_name) {
		this.agent_name = agent_name;
	}
	public String getParty_cd() {
		return party_cd;
	}
	public void setParty_cd(String party_cd) {
		this.party_cd = party_cd;
	}
	public String getCargo_cd() {
		return cargo_cd;
	}
	public void setCargo_cd(String cargo_cd) {
		this.cargo_cd = cargo_cd;
	}
	public String getDescription_of_goods() {
		return description_of_goods;
	}
	public void setDescription_of_goods(String description_of_goods) {
		this.description_of_goods = description_of_goods;
	}
	public String getCargo_type_desc() {
		return cargo_type_desc;
	}
	public void setCargo_type_desc(String cargo_type_desc) {
		this.cargo_type_desc = cargo_type_desc;
	}
	public String getCargo_type_cd() {
		return cargo_type_cd;
	}
	public void setCargo_type_cd(String cargo_type_cd) {
		this.cargo_type_cd = cargo_type_cd;
	}
	public SurveyReportEBean getSurveyReportEBean() {
		return surveyReportEBean;
	}
	public void setSurveyReportEBean(SurveyReportEBean surveyReportEBean) {
		this.surveyReportEBean = surveyReportEBean;
	}
}
