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
		
			    <s:form action="CargoAllocationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <!--g:QuickLink linkAccessId="portOperation.transaction.cargoAllocation.add" text="Click here to add new Cargo Allocation" 
				     task="add" /-->		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Cargo Allocation"
		detailLinkAccessID="portOperation.transaction.cargoAllocation.show.grid.hyperlink"
	    fieldNames="vessel_no,vcn,vessel_name,consignee_name,item_no,cargo,purpose"
		columnNames="Vessel No,VCN,Vessel Name,Consignee,Item No,Cargo,Purpose"
		columnLengths="10,10,20,20,5,20,10"
		hyperLinkdField="vessel_no" 
		primaryKeys="vessel_no,cargo_cd,purpose,ia_ea_no,item_no"
		tableHeightInPx="300"
		actionName="CargoAllocationAction.action" 
		task="add"
		
		rootSearchActionName="CargoAllocationAction.action"
		rootSearchActionTask="filteredShow"	
			
		/>
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
