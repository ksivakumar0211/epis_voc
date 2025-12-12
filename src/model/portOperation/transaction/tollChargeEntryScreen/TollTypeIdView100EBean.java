package model.portOperation.transaction.tollChargeEntryScreen;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;




@Entity
@Table(name = "TOLL_TYPE_ID_VW100")
public class TollTypeIdView100EBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String permit_type_id;
	private String permit_type_desc;
	public String getPermit_type_id() {
		return permit_type_id;
	}
	public void setPermit_type_id(String permit_type_id) {
		this.permit_type_id = permit_type_id;
	}
	public String getPermit_type_desc() {
		return permit_type_desc;
	}
	public void setPermit_type_desc(String permit_type_desc) {
		this.permit_type_desc = permit_type_desc;
	}
	
	
	
	

}
