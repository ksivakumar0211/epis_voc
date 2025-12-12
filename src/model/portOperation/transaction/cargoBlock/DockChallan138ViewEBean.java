package model.portOperation.transaction.cargoBlock;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="DOCK_CHALLAN_VW138")
public class DockChallan138ViewEBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id
	private String dock_challan_no;
	private String cargo_receive_no;
	private String vechile_no;
	public String getDock_challan_no() {
		return dock_challan_no;
	}
	public void setDock_challan_no(String dock_challan_no) {
		this.dock_challan_no = dock_challan_no;
	}
	public String getCargo_receive_no() {
		return cargo_receive_no;
	}
	public void setCargo_receive_no(String cargo_receive_no) {
		this.cargo_receive_no = cargo_receive_no;
	}
	public String getVechile_no() {
		return vechile_no;
	}
	public void setVechile_no(String vechile_no) {
		this.vechile_no = vechile_no;
	}
	

}
