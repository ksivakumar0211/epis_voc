package model.vessel.report.incomeCodeWiseTransactionDetail;

import java.io.Serializable;

public class GLCodeDescHolderPojo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String gl_code;
	private String gl_code_desc;
	
	public String getGl_code() {
		return gl_code;
	}
	public void setGl_code(String gl_code) {
		this.gl_code = gl_code;
	}
	public String getGl_code_desc() {
		return gl_code_desc;
	}
	public void setGl_code_desc(String gl_code_desc) {
		this.gl_code_desc = gl_code_desc;
	}
}
