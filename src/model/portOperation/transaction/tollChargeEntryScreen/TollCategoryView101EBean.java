package model.portOperation.transaction.tollChargeEntryScreen;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;




@Entity
@Table(name = "TOLL_CATEGORY_VW101")
public class TollCategoryView101EBean implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	private String toll_category_cd; 
	private String toll_category;
	private String active_flag;
	public String getToll_category_cd() {
		return toll_category_cd;
	}
	public void setToll_category_cd(String toll_category_cd) {
		this.toll_category_cd = toll_category_cd;
	}
	public String getToll_category() {
		return toll_category;
	}
	public void setToll_category(String toll_category) {
		this.toll_category = toll_category;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	
	
}
