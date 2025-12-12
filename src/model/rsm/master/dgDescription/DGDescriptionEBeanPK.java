package model.rsm.master.dgDescription;

import java.io.Serializable;

public class DGDescriptionEBeanPK implements Serializable {
	
	private String imdg_code_or_page_no;
	public String getImdg_code_or_page_no() {
		return imdg_code_or_page_no;
	}

	public void setImdg_code_or_page_no(String imdg_code_or_page_no) {
		this.imdg_code_or_page_no = imdg_code_or_page_no;
	}

	public String getImdg_un_no() {
		return imdg_un_no;
	}

	public void setImdg_un_no(String imdg_un_no) {
		this.imdg_un_no = imdg_un_no;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	private String imdg_un_no;

	private static final long serialVersionUID = 1L;

	public DGDescriptionEBeanPK() {
		super();
	}
	
	public DGDescriptionEBeanPK(String imdg_code_or_page_no, String  imdg_un_no) {
		this.imdg_code_or_page_no = imdg_code_or_page_no;
		this.imdg_un_no = imdg_un_no;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		if ( ! (o instanceof DGDescriptionEBeanPK)) {
			return false;
		}
		DGDescriptionEBeanPK other = (DGDescriptionEBeanPK) o;
		return (this.imdg_code_or_page_no == other.imdg_code_or_page_no)
			&& (this.imdg_un_no == other.imdg_un_no);
	}

	

}
