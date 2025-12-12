package model.railwayOperation.master.wagonGroup;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.persistence.CascadeType;
import model.railwayOperation.master.wagonType.WagonTypeEBean;
import model.util.IAuditEBean;

@Entity
@Table(name="RO_M_WAGON_GROUP")
public class WagonGroupEBean implements IAuditEBean, Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id private String wagon_group; // PK
	
	private String wagon_group_desc;
	private String del_flag;
	@Transient
	private String delFlagDesc;
	
	String created_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date created_on;
	String modified_by;
	@Temporal(TemporalType.TIMESTAMP)
	private Date modified_on;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "wagon_group")
	@Transient private WagonTypeEBean type;
	
	public String getWagon_group() {
		return wagon_group;
	}
	public void setWagon_group(String wagon_group) {
		this.wagon_group = wagon_group;
	}
	public String getWagon_group_desc() {
		return wagon_group_desc;
	}
	public void setWagon_group_desc(String wagon_group_desc) {
		this.wagon_group_desc = wagon_group_desc;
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
	public WagonTypeEBean getType() {
		return type;
	}
	public void setType(WagonTypeEBean type) {
		this.type = type;
	}
	
	

}
