package model.portOperation.transaction.custom;

import java.io.Serializable;


public class CustomCargoDetailPK implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String custom_doc_id;
	private String srl_no;
	
	public CustomCargoDetailPK() {super();}
	
	public CustomCargoDetailPK(String custom_doc_id, String srl_no) {
		super();
		this.custom_doc_id = custom_doc_id;
		this.srl_no = srl_no;
	}
	
	public int hashCode() {
        return (int) custom_doc_id.hashCode() + srl_no.hashCode();
    }
	
	 public boolean equals(Object obj) {
	        
	    	if (obj == null) return false;
	        if (obj == this) return true;
	        if (!(obj instanceof CustomCargoDetailPK)) return false;
	        CustomCargoDetailPK pk = (CustomCargoDetailPK) obj;
	        return pk.custom_doc_id.equals(custom_doc_id) && pk.srl_no.equals(srl_no);
	    }

	public String getCustom_doc_id() {
		return custom_doc_id;
	}

	public void setCustom_doc_id(String custom_doc_id) {
		this.custom_doc_id = custom_doc_id;
	}

	public String getSrl_no() {
		return srl_no;
	}

	public void setSrl_no(String srl_no) {
		this.srl_no = srl_no;
	}

}
