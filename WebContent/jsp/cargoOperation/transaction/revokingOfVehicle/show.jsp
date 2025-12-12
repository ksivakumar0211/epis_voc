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
			
				    <s:form action="RevokingOfVehicleAction">
						<s:hidden name="task" value="editSave" />
						<s:hidden name="pk" value="" />
						<s:hidden name="lpk" value="" />
					</s:form>
			
				    		 
			    </td>
			    <!-- <g:QuickLink linkAccessId="cargoOperation.transaction.revokingOfVehicle.edit" text="Click here to Vehicle Banning Revoke" 
					     task="edit" /> -->
		    </tr>
	    </table>
	    
		<g:Grid tableLabel="Vehicle Banning Revoke:"
				detailLinkAccessID="cargoOperation.transaction.revokingOfVehicle.show.grid.hyperlink"
		        fieldNames="vehicle_no,bandTypeDesc,band_to_revoke_on_s,revoke_remark"
				columnNames="Vehicle No,Banned Type,Revoked On,Revoke Remarks"
				columnLengths="15,20,20,20"
				hyperLinkdField="vehicle_no" primaryKeys="docno"
				actionName="RevokingOfVehicleAction.action" task="edit" 
				tableHeightInPx="200" 		
				
				rootSearchActionName="RevokingOfVehicleAction.action"
				rootSearchActionTask="filteredShow"	
				
		 />
		
		<g:PopupMessage height="100" width="40" top="70" left="100"/> 
		<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
