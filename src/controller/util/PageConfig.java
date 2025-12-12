package controller.util;

import java.io.Serializable;

import javax.servlet.http.HttpServletRequest;

public class PageConfig implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String sortColumn;
	private String sortDirection;
	private String offset;
	private String limit;
	
	
	public PageConfig(String[] params){
		
		for(int i=0;i<params.length;i+=2){
			if(params[i].equals("SortCol"))this.sortColumn=params[i+1];
			if(params[i].equals("SortDir"))this.sortDirection=params[i+1];
		}
		
		if(this.sortColumn==null)this.sortColumn="0";
		if(this.sortDirection==null)this.sortDirection="desc";
		if(this.offset==null)this.offset="0";
		if(this.limit==null)this.limit="10";
		
		this.sortColumn = ""+(Integer.parseInt(this.sortColumn)+1);
	}
	
	public PageConfig(HttpServletRequest request){
		
		this(
	    		request.getParameter("SortCol"), 
	    		request.getParameter("SortDir"),  
	    		request.getParameter("Page"), 
	    		request.getParameter("Rows")
	    	);
	}
	
	public PageConfig(String sortColumn, String sortDirection, String offset,
			String limit) {

		this.sortColumn = sortColumn;
		this.sortDirection = sortDirection;
		this.offset = offset;
		this.limit = limit;
		
		//if(this.sortColumn==null)this.sortColumn="0";
		//if(this.sortDirection==null)this.sortDirection="desc";
		if(this.offset==null)this.offset="0";
		if(this.limit==null)this.limit="10";
		
		if(this.sortColumn!=null)
		this.sortColumn = ""+(Integer.parseInt(this.sortColumn)+1);
	}
	
	public String getSortColumn() {
		return sortColumn;
	}
	public void setSortColumn(String sortColumn) {
		this.sortColumn = sortColumn;
	}
	public String getSortDirection() {
		return sortDirection;
	}
	public void setSortDirection(String sortDirection) {
		this.sortDirection = sortDirection;
	}
	public String getOffset() {
		return offset;
	}
	public void setOffset(String offset) {
		this.offset = offset;
	}
	public String getLimit() {
		return limit;
	}
	public void setLimit(String limit) {
		this.limit = limit;
	}
	
	
	
}
