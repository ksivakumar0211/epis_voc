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
		
			    <s:form action="VesselCargoCompletionAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />	
				</s:form>
		
			    <g:QuickLink linkAccessId="cargoOperation.transaction.vesselCargoCompletion.add" text="Click here to Add new Vessel Cargo Completion" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Vessel Cargo Completion :"
			detailLinkAccessID="cargoOperation.transaction.vesselCargoCompletion.show.grid.hyperlink"
	        fieldNames="vessel_no,vesselNameDesc,import_cargo_commence_date_s,imp_comp_date_s,export_cargo_commence_date_s,exp_comp_date_s"
		    columnNames="Vessel No,Vessel Name,Import Commencement,Import Completion,Export Commencement,Export Completion"
		    columnLengths="10,25,15,15,15,15"
			hyperLinkdField="vessel_no" primaryKeys="vcc_id"
			actionName="VesselCargoCompletionAction.action" task="edit" 
			tableHeightInPx="250" 									
			
			rootSearchActionName="VesselCargoCompletionAction.action"
			rootSearchActionTask="filteredShow"	
							
			deleteLinkAccessID="cargoOperation.transaction.vesselCargoCompletion.show.delete"
			deleteLink="VesselCargoCompletionAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Vessel Cargo Completion"
			deleteLinkConfirmationMsg="Sure To Delete this Vessel Cargo Completion?"
			/>
		<!-- conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"	 
		searchPageResultName="show"-->
				
			<!-- searchPageResultName="show"			 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
