package model.portOperation.transaction.gatePass;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;


@Entity
@Table(name="GATE_PASS_ISSUE_CHECKPOST_VW")
public class CheckpostViewEBean  implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Id private String gate_pass_category_cd;
	private String gate_pass_category;
	private String active_flag;
	@Transient
	private String activeFlagDesc;
	
	public String getActiveFlagDesc() {
		if(this.active_flag != null)
		{
			if(this.active_flag.equals("Y"))
				return "Yes";	
			else 
				if(this.active_flag.equals("N"))
					return "No";
				else
					return "...";
		}
		return activeFlagDesc;
	}
	public void setActiveFlagDesc(String activeFlagDesc) {
		this.activeFlagDesc = activeFlagDesc;
	}
	public String getGate_pass_category_cd() {
		return gate_pass_category_cd;
	}
	public void setGate_pass_category_cd(String gate_pass_category_cd) {
		this.gate_pass_category_cd = gate_pass_category_cd;
	}
	public String getGate_pass_category() {
		return gate_pass_category;
	}
	public void setGate_pass_category(String gate_pass_category) {
		this.gate_pass_category = gate_pass_category;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	

}
