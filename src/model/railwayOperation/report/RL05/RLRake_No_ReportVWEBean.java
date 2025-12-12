package model.railwayOperation.report.RL05;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name="RL_RAKE_NO_RPTVW")
public class RLRake_No_ReportVWEBean implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id private String rake_no;

	public String getRake_no() {
		return rake_no;
	}

	public void setRake_no(String rake_no) {
		this.rake_no = rake_no;
	}
	
}
