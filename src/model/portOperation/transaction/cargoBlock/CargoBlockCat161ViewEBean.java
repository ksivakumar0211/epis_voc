package model.portOperation.transaction.cargoBlock;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="PO_CARGO_BLOCK_CAT_VW161")
public class CargoBlockCat161ViewEBean implements Serializable{
	
	private static final long serialVersionUID = 1L;
	@Id
	private String block_cd;
	private String block_category;
	private String active_flag;
	public String getBlock_cd() {
		return block_cd;
	}
	public void setBlock_cd(String block_cd) {
		this.block_cd = block_cd;
	}
	public String getBlock_category() {
		return block_category;
	}
	public void setBlock_category(String block_category) {
		this.block_category = block_category;
	}
	public String getActive_flag() {
		return active_flag;
	}
	public void setActive_flag(String active_flag) {
		this.active_flag = active_flag;
	}
	

}
