package model.containerOperations.master.vesselMapping;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import model.util.IAuditEBean;


@Entity
@IdClass(VesselMappingPK.class)
@Table(name="CT_M_TO_POS_VESSEL_MAPPING")
public class VesselMappingEBean implements IAuditEBean,Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String terminal_operator, to_voyage_no; /* Composite PK. */
	
	private String to_voyage_name;
	private String pos_voyage_no;
	
	private String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;	
	private String modified_by;	
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	private String del_flag;
	@Transient private String delFlagDesc;
	
	public String getTerminal_operator() {
		return terminal_operator;
	}
	public void setTerminal_operator(String terminal_operator) {
		this.terminal_operator = terminal_operator;
	}
	public String getTo_voyage_no() {
		return to_voyage_no;
	}
	public void setTo_voyage_no(String to_voyage_no) {
		this.to_voyage_no = to_voyage_no;
	}
	public String getTo_voyage_name() {
		return to_voyage_name;
	}
	public void setTo_voyage_name(String to_voyage_name) {
		this.to_voyage_name = to_voyage_name;
	}
	public String getPos_voyage_no() {
		return pos_voyage_no;
	}
	public void setPos_voyage_no(String pos_voyage_no) {
		this.pos_voyage_no = pos_voyage_no;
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
}// End of EBean Class.

