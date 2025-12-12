package model.portOperation.application.goodsArrivalPort;

import java.io.Serializable;

public class GoodsArrivalPortContainerDtlPK implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	public GoodsArrivalPortContainerDtlPK(String poche06_good_cont_no,
			String poche06_document_number, String poche06_amendment_number) {
		super();
		this.poche06_good_cont_no = poche06_good_cont_no;
		this.poche06_document_number = poche06_document_number;
		this.poche06_amendment_number = poche06_amendment_number;
	}

	public GoodsArrivalPortContainerDtlPK() {
		super();
		// TODO Auto-generated constructor stub
	}

	private String poche06_good_cont_no,poche06_document_number,poche06_amendment_number;
	
	
	public String getPoche06_good_cont_no() {
		return poche06_good_cont_no;
	}

	public void setPoche06_good_cont_no(String poche06_good_cont_no) {
		this.poche06_good_cont_no = poche06_good_cont_no;
	}

	public String getPoche06_document_number() {
		return poche06_document_number;
	}

	public void setPoche06_document_number(String poche06_document_number) {
		this.poche06_document_number = poche06_document_number;
	}

	public String getPoche06_amendment_number() {
		return poche06_amendment_number;
	}

	public void setPoche06_amendment_number(String poche06_amendment_number) {
		this.poche06_amendment_number = poche06_amendment_number;
	}

	public int hashCode() {
		  return (int) poche06_good_cont_no.hashCode() + poche06_document_number.hashCode() + poche06_amendment_number.hashCode();
	}
	
	public boolean equals(Object obj) {
		if (obj == null)
		return false;
  if (obj == this)
  	return true;
  if (!(obj instanceof GoodsArrivalPortContainerDtlPK))
  	return false;
  
  GoodsArrivalPortContainerDtlPK pk = (GoodsArrivalPortContainerDtlPK) obj;
  return pk.poche06_good_cont_no.equals(poche06_good_cont_no) && pk.poche06_document_number.equals(poche06_document_number) && pk.poche06_amendment_number.equals(poche06_amendment_number);
	}

}
