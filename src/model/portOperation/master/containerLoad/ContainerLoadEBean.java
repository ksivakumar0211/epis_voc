package model.portOperation.master.containerLoad;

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
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentContDODEBean;
import model.portOperation.transaction.cargologsheet.CargoLogSheetContainerDetailEBean;
import model.util.IAuditEBean;

@Entity
@Table(name="CT_M_CONTAINER_LOAD")
public class ContainerLoadEBean  implements IAuditEBean, Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 4305757517606612386L;
	
	@Id private String ctr_load_cd; // PK
	
	private String ctr_load_desc;
	private String man_code;
	
	private String cmb_srl_no;
	private String del_flag;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@Transient
	private String delFlagDesc;
	
	// Added by Ayan
	private String pcs_ctr_load_cd;
	// Ayan Start
	
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "ctr_load_cd")
		@Transient private ImportExportApplicationHeaderEBean importExport;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "ctr_load_cd")
		@Transient private ImportExportApplicationContainerDetailEBean importExportContainer;
		
		@OneToOne(cascade = CascadeType.ALL)
		@JoinColumn(name = "ctr_load_cd")
		@Transient private CargoLogSheetContainerDetailEBean container;
	
	// Ayan End
	
	//Added by Nivedita 
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "ctr_load_cd")
	@Transient private CargoChargeAssesmentContDODEBean cargoChargeAssesmentContDODEBean;
	//Added by Nivedita 
	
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

	public String getCtr_load_cd() {
		return ctr_load_cd;
	}

	public void setCtr_load_cd(String ctr_load_cd) {
		this.ctr_load_cd = ctr_load_cd;
	}

	public String getCtr_load_desc() {
		return ctr_load_desc;
	}

	public void setCtr_load_desc(String ctr_load_desc) {
		this.ctr_load_desc = ctr_load_desc;
	}

	public String getMan_code() {
		return man_code;
	}

	public void setMan_code(String man_code) {
		this.man_code = man_code;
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

	public String getPcs_ctr_load_cd() {
		return pcs_ctr_load_cd;
	}

	public void setPcs_ctr_load_cd(String pcs_ctr_load_cd) {
		this.pcs_ctr_load_cd = pcs_ctr_load_cd;
	}

	public CargoChargeAssesmentContDODEBean getCargoChargeAssesmentContDODEBean() {
		return cargoChargeAssesmentContDODEBean;
	}

	public void setCargoChargeAssesmentContDODEBean(
			CargoChargeAssesmentContDODEBean cargoChargeAssesmentContDODEBean) {
		this.cargoChargeAssesmentContDODEBean = cargoChargeAssesmentContDODEBean;
	}

	public CargoLogSheetContainerDetailEBean getContainer() {
		return container;
	}

	public void setContainer(CargoLogSheetContainerDetailEBean container) {
		this.container = container;
	}

}
