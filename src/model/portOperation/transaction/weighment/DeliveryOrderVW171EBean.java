package model.portOperation.transaction.weighment;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="DELIVERY_ORDER_VW171")
public class DeliveryOrderVW171EBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id private String do_doc_number; 
	
	private String vechile_no;
	
	public String getDo_doc_number() {
		return do_doc_number;
	}
	public void setDo_doc_number(String do_doc_number) {
		this.do_doc_number = do_doc_number;
	}
	public String getVechile_no() {
		return vechile_no;
	}
	public void setVechile_no(String vechile_no) {
		this.vechile_no = vechile_no;
	} 
	

}
