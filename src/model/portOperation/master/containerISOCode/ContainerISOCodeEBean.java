package model.portOperation.master.containerISOCode;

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


import model.portOperation.agent.application.importExportApplication.ImportExportApplicationContainerDetailEBean;
import model.portOperation.agent.application.importExportApplication.ImportExportApplicationHeaderEBean;
import model.portOperation.application.agentDeliveryOrder.AgentDeliveryOrderDetailEBean;
import model.portOperation.application.transshipmentPermitApplication.TransshipmentPermitApplicationEBean;
import model.util.IAuditEBean;

@Entity
@Table(name="CT_M_CONTAINER_ISO") 
public class ContainerISOCodeEBean implements IAuditEBean, Serializable 
{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id private String ctr_iso_cd;
	private String pcs_ctr_iso_cd;
	private String ctr_ht; 
	private String cmb_srl_no; 
	private String ctr_width; 
	private String ctr_size; 
	private String ctr_type; 
	private String ctr_desc; 
	private String ctr_cont_exist_cd; 
	private String del_flag; 
	private String created_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on; 
	
	private String modified_by; 
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient private String delFlagDesc;
	
	
	/*  *********************************************************************************
	 *  Rittwika Starts:mapping for Agent Delivery Order Detail:ISO Code of Container LOV 
	 *  *********************************************************************************/
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "ctr_iso_cd")
		@Transient private AgentDeliveryOrderDetailEBean agDeliveryOrderDtlEBean;
		
	/*  *********************************************************************************
	 *  Rittwika Ends:mapping for Agent Delivery Order Detail:ISO Code of Container LOV 
	 *  *********************************************************************************/
		
		public AgentDeliveryOrderDetailEBean getAgDeliveryOrderDtlEBean() {
			return agDeliveryOrderDtlEBean;
		}
		public void setAgDeliveryOrderDtlEBean(AgentDeliveryOrderDetailEBean agDeliveryOrderDtlEBean) {
			this.agDeliveryOrderDtlEBean = agDeliveryOrderDtlEBean;
		}
				
		/*  *********************************************************************************
		 *  mapping for Transshipment Permit Application:ISO Code of Container LOV 
		 *  *********************************************************************************/
		
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name = "ctr_iso_cd")
			@Transient private TransshipmentPermitApplicationEBean transshipmentEBean;
			
		/*  *********************************************************************************
		 *  mapping for Transshipment Permit Application:ISO Code of Container LOV 
		 *  *********************************************************************************/
			
			public TransshipmentPermitApplicationEBean getTransshipmentEBean() {
				return transshipmentEBean;
			}
			public void setTransshipmentEBean(
					TransshipmentPermitApplicationEBean transshipmentEBean) {
				this.transshipmentEBean = transshipmentEBean;
			}
			//Transshipment Ends//
		
	
	
	// Ayan Start
	
			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name = "ctr_iso_cd")
			@Transient private ImportExportApplicationHeaderEBean importExport;
			
			

			@OneToOne(cascade = CascadeType.ALL)
			@JoinColumn(name = "ctr_iso_cd")
			@Transient private ImportExportApplicationContainerDetailEBean importExportContainer;
		
	// Ayan End
	
	
	public String getCtr_ht() {
		return ctr_ht;
	}
	public void setCtr_ht(String ctr_ht) {
		this.ctr_ht = ctr_ht;
	}
	public String getCmb_srl_no() {
		return cmb_srl_no;
	}
	public void setCmb_srl_no(String cmb_srl_no) {
		this.cmb_srl_no = cmb_srl_no;
	}
	public String getCtr_width() {
		return ctr_width;
	}
	public void setCtr_width(String ctr_width) {
		this.ctr_width = ctr_width;
	}
	public String getCtr_size() {
		return ctr_size;
	}
	public void setCtr_size(String ctr_size) {
		this.ctr_size = ctr_size;
	}
	public String getCtr_type() {
		return ctr_type;
	}
	public void setCtr_type(String ctr_type) {
		this.ctr_type = ctr_type;
	}
	public String getCtr_desc() {
		return ctr_desc;
	}
	public void setCtr_desc(String ctr_desc) {
		this.ctr_desc = ctr_desc;
	}
	public String getCtr_cont_exist_cd() {
		return ctr_cont_exist_cd;
	}
	public void setCtr_cont_exist_cd(String ctr_cont_exist_cd) {
		this.ctr_cont_exist_cd = ctr_cont_exist_cd;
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
	public ImportExportApplicationHeaderEBean getImportExport() {
		return importExport;
	}
	public void setImportExport(ImportExportApplicationHeaderEBean importExport) {
		this.importExport = importExport;
	}
	public ImportExportApplicationContainerDetailEBean getImportExportContainer() {
		return importExportContainer;
	}
	public void setImportExportContainer(
			ImportExportApplicationContainerDetailEBean importExportContainer) {
		this.importExportContainer = importExportContainer;
	}
	public String getPcs_ctr_iso_cd() {
		return pcs_ctr_iso_cd;
	}
	public void setPcs_ctr_iso_cd(String pcs_ctr_iso_cd) {
		this.pcs_ctr_iso_cd = pcs_ctr_iso_cd;
	}
	public String getCtr_iso_cd() {
		return ctr_iso_cd;
	}
	public void setCtr_iso_cd(String ctr_iso_cd) {
		this.ctr_iso_cd = ctr_iso_cd;
	}

}

