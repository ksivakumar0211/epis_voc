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
		
			    <s:form action="CargoAdmissionAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.transaction.cargoAdmission.add" text="Click here to add new CargoAdmission" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="CargoAdmission"
		detailLinkAccessID="portOperation.transaction.cargoAdmission.show.grid.hyperlink"
	    fieldNames="ea_appl_no,ea_date,admission_qty,admission_date,uom,uom_desc,sb_no,sb_dt,status_flag"
		columnNames="EA Application No,EA Date,Admission Quantity,Admission Date,UOM,UOM Description,SB No,SB Date,Active"
		columnLengths="10,10,10,10,10,10,10,10,5"
		hyperLinkdField="ea_appl_no" 
		primaryKeys="cargo_admision_doc_no"
		tableHeightInPx="300"
		actionName="CargoAdmissionAction.action" task="edit"
		
		rootSearchActionName="CargoAdmissionAction.action"
		rootSearchActionTask="filteredShow"	
			
		deleteLinkAccessID="portOperation.transaction.cargoAdmission.delete"
		deleteLink="CargoAdmissionAction.action"
		deleteLinkTask="delete"
		deleteLinkToolTip="Click to delete this Record"
		deleteLinkConfirmationMsg="Are you sure to delete?" />
		
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
