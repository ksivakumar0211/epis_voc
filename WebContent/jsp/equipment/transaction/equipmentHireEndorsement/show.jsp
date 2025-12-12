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
		
			    <s:form action="EquipmentHireEndorsementAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="equipment.transaction.equipmentHireEndorsement.show.grid.hyperlink" text="Click here to add new Endorsement - Equipment Hire" 
				     task="add" />		 
		    </td> 
	    </tr>
    </table>
    
    <%-- The following block is commented by Achintya on 18102012, as instructed by Subhajit Da (Subhajit Saha)
         Reason: To hide delete button from Show Page Grid.
        
	<g:Grid tableLabel="Endorsement - Equipment Hire List:"
			detailLinkAccessID="equipment.transaction.equipmentHireCharges.show.grid.hyperlink"
	        fieldNames="endorse_no,endorse_date_s,agentName,authorized_by"
			columnNames="Endorsement No.,Endorsement Date,Agent,Authorised By"
			columnLengths="20,15,15,15,15,10"
			hyperLinkdField="endorse_no" primaryKeys="endorse_no"
			actionName="EquipmentHireEndorsementAction.action" task="edit" 
			tableHeightInPx="300" 	
								
			rootSearchActionName="EquipmentHireEndorsementAction.action"
			rootSearchActionTask="filteredShow"	
			
	        deleteLinkAccessID="equipment.transaction.equipmentHireEndorsement.delete"
			deleteLink="EquipmentHireEndorsementAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Endorsement - Equipment Hire"
			deleteLinkConfirmationMsg="Sure To Delete?"	
			
			        miscLink="EquipmentHireEndorsementAction.action" 
					miscLinkTask="hireRefundOrder"
					miscLinkAccessID="equipment.transaction.equipmentHireCharges.show.grid.hyperlink"
					miscLinkToolTip="Click here to Hire Refund Order"	
			
	/>
	 --%>
	 
	 <g:Grid tableLabel="Endorsement - Equipment Hire List:"
			detailLinkAccessID="equipment.transaction.equipmentHireEndorsement.show.grid.hyperlink"
	        fieldNames="endorse_no,endorse_date_s,agentName,vessel_no,authorized_by"
			columnNames="Endorsement No.,Endorsement Date,Agent,Vessel No,Authorised By"
			columnLengths="10,10,30,15,15,10,10"
			hyperLinkdField="endorse_no" primaryKeys="endorse_no"
			actionName="EquipmentHireEndorsementAction.action" task="edit" 
			tableHeightInPx="300" 	
								
			rootSearchActionName="EquipmentHireEndorsementAction.action"
			rootSearchActionTask="filteredShow"	
			
	/>
	
	<!-- 
	    extraHyperLinks="EquipmentHireEndorsementAction.action,billGenerate,Generate Bill,Do you want to Generate Bill?,equipment.transaction.equipmentHireEndorsement.show.grid.hyperlink,Click to Generate Bill"
		extraHyperLinksWidth="7"
		extraHyperLinksColumnConditions="dummy,no"	
	 -->
	
	<!--        miscLink="EquipmentHireEndorsementAction.action" 
			miscLinkTask="hireRefundOrder"
			miscLinkAccessID="equipment.transaction.equipmentHireCharges.show.grid.hyperlink"
			miscLinkToolTip="Click here to Hire Refund Order"  -->
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
