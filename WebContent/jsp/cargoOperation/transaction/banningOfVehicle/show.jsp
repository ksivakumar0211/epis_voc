<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>


<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	</head>
	
	<body>
		<jsp:include page="/jsp/common/header.jsp" />
	    <br>
	    
	    <table width="100%">
		    <tr>
			    <td align="right">
			
				    <s:form action="BanningOfVehicleAction">
						<s:hidden name="task" value="addSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    <g:QuickLink linkAccessId="cargoOperation.transaction.banningOfVehicle.add" text="Click here to Add new Vehicle Banned" 
					     task="add" />		 
			    </td>
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Vehicle Banned :"
				detailLinkAccessID="cargoOperation.transaction.banningOfVehicle.show.grid.hyperlink"
		        fieldNames="vehicle_no,bandTypeDesc,banded_from_on_s,band_remark"
			    columnNames="Vehicle No,Banned Type,Banned From,Banned Remark"
			    columnLengths="20,20,20,20"
				hyperLinkdField="vehicle_no" primaryKeys="docno"
			    actionName="BanningOfVehicleAction.action" task="edit"  
				tableHeightInPx="280" 		
				rootSearchActionName="BanningOfVehicleAction.action"
				rootSearchActionTask="filteredShow"
		/>
		<!--  conditionalFormatting="activeFlagDesc:SEE,Yes,,Green@SEE,No,,Red"  -->
		
		<g:PopupMessage height="100" width="40" top="70" left="140"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
