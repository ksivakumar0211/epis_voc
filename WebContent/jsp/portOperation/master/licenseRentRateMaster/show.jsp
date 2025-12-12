<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />
    <br>
    
    <table width="100%">
	    <tr>
		    <td align="right">
		
			    <s:form action="LicenseRentRateMasterAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.licenseRentRateMaster.add" 
			    	text="Click here to add new Plot Rent Rate Master" 
				    task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Plot Rent Rate Master :"
			detailLinkAccessID="portOperation.master.licenseRentRateMaster.show.grid.hyperlink"
	        fieldNames="sor_slab_id,low_limit,high_limit,locationDesc,unit_qty,uomQtyDesc,unit_time,uomTimeDesc,zoneDesc,rate,effective_from_s,effective_to_s,activeDeactiveDesc"
			columnNames="Serial No,Low Limit,High Limit,Location,Unit Quantity,UOM Of Quantity,Unit Time,UOM Of Time,Zone,Rate,Effective From,Effective To,Status"
			columnLengths="5,5,5,18,5,10,5,8,6,5,8,8,6"
			hyperLinkdField="sor_slab_id" 
			primaryKeys="sor_slab_id"
			actionName="LicenseRentRateMasterAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			conditionalFormatting="activeDeactiveDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
