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
		
			    <s:form action="EquipmentHireChargesAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="equipment.transaction.equipmentHireCharges.show.grid.hyperlink" text="Click here to add new Equipment Hire Charges" 
				     task="add" />		 
		    </td> 
	    </tr>
    </table>
    <%-- The following block is commented by Achintya on 18102012, as instructed by Subhajit Da (Subhajit Saha)
         Reason: To hide delete button from Show Page Grid.
         
         
	<g:Grid tableLabel="Equipment Hire Charges List:"
			detailLinkAccessID="equipment.transaction.equipmentHireCharges.show.grid.hyperlink"
	        fieldNames="eq_hire_assm_id,resource_indent_id,vessel_name,agentName,cfs_no,grand_amt"
			columnNames="Hire Assessment Id,Resource Indent Id,Vessel Name,Agent,CFS No,Grand Amount"
			columnLengths="20,15,15,15,15,10"
			hyperLinkdField="eq_hire_assm_id" 
			primaryKeys="eq_hire_assm_id"
			actionName="EquipmentHireChargesAction.action" task="edit" 
			tableHeightInPx="300" 	
								
			rootSearchActionName="EquipmentHireChargesAction.action"
			rootSearchActionTask="filteredShow"
			
	        deleteLinkAccessID="equipment.transaction.equipmentHireCharges.delete"
			deleteLink="EquipmentHireChargesAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Equipment Hire Charges"
			deleteLinkConfirmationMsg="Sure To Delete?"		
			
			extraHyperLinks="EquipmentHireChargesAction.action,billGenerate,Generate Bill,Do you want to Generate Bill?,equipment.transaction.equipmentHireCharges.show.grid.hyperlink,Click to Generate Bill"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="dummy,no"			    
	/>
	 --%>
	 
	 <%-- The following block is commented by Achintya on 25102012, as instructed by Subhajit Da (Subhajit Saha)
         Reason: To hide CFS No from Show Page Grid.
         
	 <g:Grid tableLabel="Equipment Hire Charges List:"
			detailLinkAccessID="equipment.transaction.equipmentHireCharges.show.grid.hyperlink"
	        fieldNames="eq_hire_assm_id,resource_indent_id,vessel_name,agentName,cfs_no,grand_amt"
			columnNames="Hire Assessment Id,Resource Indent Id,Vessel Name,Agent,CFS No,Grand Amount"
			columnLengths="20,15,15,15,15,10"
			hyperLinkdField="eq_hire_assm_id" 
			primaryKeys="eq_hire_assm_id"
			actionName="EquipmentHireChargesAction.action" task="edit" 
			tableHeightInPx="290" 	
								
			rootSearchActionName="EquipmentHireChargesAction.action"
			rootSearchActionTask="filteredShow"
			
			extraHyperLinks="EquipmentHireChargesAction.action,billGenerate,Generate Bill,Do you want to Generate Bill?,equipment.transaction.equipmentHireCharges.show.grid.hyperlink,Click to Generate Bill"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="dummy,no"			       
	/>
	--%>
	
	<g:Grid tableLabel="Equipment Hire Charges List:"
			detailLinkAccessID="equipment.transaction.equipmentHireCharges.show.grid.hyperlink"
	        fieldNames="eq_hire_assm_id,cfs_date_s,vessel_no,resource_indent_id,vessel_name,agentName,grand_amt"
			columnNames="CFS No.,CFS Date,Vessel No,Application Id,Vessel Name,Agent,Grand Amount"
			columnLengths="20,15,15,15,10"
			hyperLinkdField="eq_hire_assm_id" 
			primaryKeys="eq_hire_assm_id"
			actionName="EquipmentHireChargesAction.action" task="edit" 
			tableHeightInPx="290" 	
								
			rootSearchActionName="EquipmentHireChargesAction.action"
			rootSearchActionTask="filteredShow"							       
	/>
	
	<!-- 
	     extraHyperLinks="EquipmentHireChargesAction.action,billGenerate,Generate Bill,Do you want to Generate Bill?,equipment.transaction.equipmentHireCharges.show.grid.hyperlink,Click to Generate Bill"
		 extraHyperLinksWidth="7"
		 extraHyperLinksColumnConditions="dummy,no"	
	 -->
	<!--  miscLink="EquipmentHireChargesAction.action" 
					miscLinkTask="billGenerate"
					miscLinkAccessID="equipment.transaction.equipmentHireCharges.show.grid.hyperlink"
					miscLinkToolTip="Click here to Bill Generate" -->
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
