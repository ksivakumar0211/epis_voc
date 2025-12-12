/*********************************************************************
*
* File Name:				DetentionEBean.java
* Date of Creation:		    23-APR-2012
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

package model.vessel.master.detention;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import model.util.IAuditEBean;
import model.vessel.master.service.ServiceEBean;
import model.vessel.transaction.detentionDetails.DetentionDetailsDtlEBean;
import model.vessel.transaction.detentionDetails.DetentionDetailsHdrEBean;


@Entity
@Table(name="VS_M_DETENTION") 

public class DetentionEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String dtn_cd; // PK
	
	private String dtn_detail;
	private String del_flag;
	private String service_cd;
	private String port_conv_flag; 
	
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	/* Added By Sumoy */
	
	private String man_detention_cd;
	private String ipa_detention_cd;
	
	/* Added By Sumoy */
	
	@Transient
	private String delFlagDesc;
	
	@Transient
	private String service_type_cd;
	
	@Transient
	private String service_desc;
	
	
	@NotFound(action=NotFoundAction.IGNORE)
	@OneToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "service_cd", insertable = false, updatable = false)
	private ServiceEBean servEBean;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "dtn_cd")
	@Transient private DetentionDetailsHdrEBean dtnHdrEBean;
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "dtn_cd")
	@Transient private DetentionDetailsDtlEBean dtnDtlEBean;
	
	public String getDtn_cd() {
		return dtn_cd;
	}

	public void setDtn_cd(String dtn_cd) {
		this.dtn_cd = dtn_cd;
	}


	public String getDtn_detail() {
		return dtn_detail;
	}

	public void setDtn_detail(String dtn_detail) {
		this.dtn_detail = dtn_detail;
	}


	public String getService_cd() {
		return service_cd;
	}

	public void setService_cd(String service_cd) {
		this.service_cd = service_cd;
	}


	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
	}

	public String getDelFlagDesc() {
		if(this.del_flag != null)
		{
			if(this.del_flag.equals("N"))
				return "Yes";
			else 
				if(this.del_flag.equals("Y"))
					return "No";
				else
					return "...";
		}
		return delFlagDesc;
	}
	
	public void setDelFlagDesc(String delFlagDesc) {
		this.delFlagDesc = delFlagDesc;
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
	
	public String getService_type_cd() {
		if (this.servEBean != null)
		{
			return this.servEBean.getService_type_cd();
		}
		return service_type_cd;
	}

	public void setService_type_cd(String service_type_cd) {
		this.service_type_cd = service_type_cd;
	}

	public String getService_desc() {
		if (this.servEBean != null)
		{
			return this.servEBean.getService_desc();
		}
		return service_desc;
	}

	public void setService_desc(String service_desc) {
		this.service_desc = service_desc;
	}

	public ServiceEBean getServEBean() {
		return servEBean;
	}

	public void setServEBean(ServiceEBean servEBean) {
		this.servEBean = servEBean;
	}

	public DetentionDetailsDtlEBean getDtnDtlEBean() {
		return dtnDtlEBean;
	}

	public void setDtnDtlEBean(DetentionDetailsDtlEBean dtnDtlEBean) {
		this.dtnDtlEBean = dtnDtlEBean;
	}

	public DetentionDetailsHdrEBean getDtnHdrEBean() {
		return dtnHdrEBean;
	}

	public void setDtnHdrEBean(DetentionDetailsHdrEBean dtnHdrEBean) {
		this.dtnHdrEBean = dtnHdrEBean;
	}

	public String getPort_conv_flag() {
		return port_conv_flag;
	}

	public void setPort_conv_flag(String port_conv_flag) {
		this.port_conv_flag = port_conv_flag;
	}

	/* Added By Sumoy */
	
	public String getMan_detention_cd() {
		return man_detention_cd;
	}

	public void setMan_detention_cd(String man_detention_cd) {
		this.man_detention_cd = man_detention_cd;
	}

	
	
	public String getIpa_detention_cd() {
		return ipa_detention_cd;
	}

	public void setIpa_detention_cd(String ipa_detention_cd) {
		this.ipa_detention_cd = ipa_detention_cd;
	}
	
	/* Added By Sumoy */

	
}
