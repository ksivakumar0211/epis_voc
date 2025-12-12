package model.portOperation.master.permitLicenseTollRate;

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

import model.equipment.application.equipmentAllocation.ResourceEquipmentAllocationDOFDPK;


@Entity
@IdClass(TabdetRateViewPK.class)
@Table(name="PO_M_TABDET_PCS_RATE_VW") 
public class TabdetRateViewEBean implements Serializable  {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String field_code;		//PK 
	@Id private String tabtype;
	private String descript;
	
	
	@OneToOne(cascade = CascadeType.ALL)
	//@JoinColumn(name = "field_code")
	@JoinColumns({
		@JoinColumn(name="field_code", referencedColumnName="document_category", insertable=false, updatable=false),
		@JoinColumn(name="tabtype", referencedColumnName="table_type", insertable=false, updatable=false)
			})
	@Transient private PermitLicenseTollRateEBean permitTollRateEBean;
	
	public String getField_code() {
		return field_code;
	}
	public void setField_code(String field_code) {
		this.field_code = field_code;
	}
	public String getTabtype() {
		return tabtype;
	}
	public void setTabtype(String tabtype) {
		this.tabtype = tabtype;
	}
	public String getDescript() {
		return descript;
	}
	public void setDescript(String descript) {
		this.descript = descript;
	}
	public PermitLicenseTollRateEBean getPermitTollRateEBean() {
		return permitTollRateEBean;
	}
	public void setPermitTollRateEBean(
			PermitLicenseTollRateEBean permitTollRateEBean) {
		this.permitTollRateEBean = permitTollRateEBean;
	}
	
	

}
