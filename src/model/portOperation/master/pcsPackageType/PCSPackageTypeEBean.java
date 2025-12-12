/*********************************************************************
*
* File Name:				PCSPackageTypeEBean.java
* Date of Creation:		    26-APR-2012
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

package model.portOperation.master.pcsPackageType;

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

import model.portOperation.agent.application.importExportApplication.ImportExportApplicationConventionalDetailEBean;
import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderDetailEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentDetailEBean;
import model.util.IAuditEBean;
import model.vessel.master.berthingPriority.BerthingPriorityEBean;


@Entity
@Table(name="PO_M_PACKAGE_TYPE_PCS") 

public class PCSPackageTypeEBean implements IAuditEBean, Serializable
{
	private static final long serialVersionUID = 1L;
	
	@Id private String package_type_code; // PK
	
	private String man_code;
	private String package_type_desc;
	private String cmb_srl_no; 
	private String del_flag; 
	private String pcs_package_type_code;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	private String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String delFlagDesc;
	
	/*  ***************************************************************************
	 *  Rittwika Starts:mapping for Agent Delivery Order Detail:Package Code LOV 
	 *  ************************************************************************/
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "package_type_code")
		@Transient private AgentDeliveryOrderDetailEBean agDeliveryOrderDtlEBean;
		
	/*  ***************************************************************************
	 *  Rittwika Ends:mapping for Agent Delivery Order Detail:Package Code LOV 
	 *  ************************************************************************/
	
	//Added By Nivedita 25/May/2012
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="package_type_code")
	@Transient
	private CargoChargeAssesmentDetailEBean cargoChargeAssesmentEBean;
	//Added By Nivedita 25/May/2012
	
	// Ayan Start
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="package_type_code")
	@Transient private ImportExportApplicationConventionalDetailEBean conventional;
	
	// Ayan End
		
	public AgentDeliveryOrderDetailEBean getAgDeliveryOrderDtlEBean() {
		return agDeliveryOrderDtlEBean;
	}

	public void setAgDeliveryOrderDtlEBean(AgentDeliveryOrderDetailEBean agDeliveryOrderDtlEBean) {
		this.agDeliveryOrderDtlEBean = agDeliveryOrderDtlEBean;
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

	public String getPackage_type_code() {
		return package_type_code;
	}

	public void setPackage_type_code(String package_type_code) {
		this.package_type_code = package_type_code;
	}

	public String getPackage_type_desc() {
		return package_type_desc;
	}

	public void setPackage_type_desc(String package_type_desc) {
		this.package_type_desc = package_type_desc;
	}

	public String getCmb_srl_no() {
		return cmb_srl_no;
	}

	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
	}

	public String getDel_flag() {
		return del_flag;
	}

	public void setDel_flag(String del_flag) {
		this.del_flag = del_flag;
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
	
	public String getMan_code() {
		return man_code;
	}

	public void setMan_code(String man_code) {
		this.man_code = man_code;
	}

	public String getPcs_package_type_code() {
		return pcs_package_type_code;
	}

	public void setPcs_package_type_code(String pcs_package_type_code) {
		this.pcs_package_type_code = pcs_package_type_code;
	}

	public CargoChargeAssesmentDetailEBean getCargoChargeAssesmentEBean() {
		return cargoChargeAssesmentEBean;
	}

	public void setCargoChargeAssesmentEBean(
			CargoChargeAssesmentDetailEBean cargoChargeAssesmentEBean) {
		this.cargoChargeAssesmentEBean = cargoChargeAssesmentEBean;
	}

	public ImportExportApplicationConventionalDetailEBean getConventional() {
		return conventional;
	}

	public void setConventional(
			ImportExportApplicationConventionalDetailEBean conventional) {
		this.conventional = conventional;
	}
	
}
