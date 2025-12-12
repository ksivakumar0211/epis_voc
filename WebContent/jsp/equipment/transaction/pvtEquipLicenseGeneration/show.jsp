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
		
			    <s:form action="PvtEquipLicenseGenerationAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>		
			    <g:QuickLink linkAccessId="equipment.transaction.pvtEquipLicenseGeneration.add" text="Click here to add new Pvt. Equip License Generation" task="add" />		 
		    </td>
	    </tr>
    </table>
	
	<g:Grid tableLabel="Pvt. Equip License Generation List:"
			detailLinkAccessID="equipment.transaction.pvtEquipLicenseGeneration.show.grid.hyperlink"
		    fieldNames="license_id,priv_eq_lice_assm_id,agentName,equipTypeDesc,equip_id_no,amount"
		    columnNames="License Id,License Assessment Id,Agent Name,Equipment Type,Equipment Id No,Total Amount"
		    columnLengths="10,10,20,20,20,10,10"
			hyperLinkdField="license_id" primaryKeys="license_id"
			actionName="PvtEquipLicenseGenerationAction.action" task="edit"
			tableHeightInPx="300" 						
			
			rootSearchActionName="PvtEquipLicenseGenerationAction.action"
			rootSearchActionTask="filteredShow"
			
			deleteLinkAccessID="equipment.transaction.pvtEquipLicenseGeneration.delete"
			deleteLink="PvtEquipLicenseGenerationAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Private Equipment License Generation"
			deleteLinkConfirmationMsg="Sure To Delete?"	
			
			extraHyperLinks="PvtEquipLicenseGenerationAction.action,licesnseGeneration1,licesnse Generation1,Do you want to generate private license1?,equipment.transaction.pvtEquipLicenseGeneration.show.grid.hyperlink.license1,Click here to generate private license1||PvtEquipLicenseGenerationAction.action,licesnseGeneration2,licesnse Generation2,Do you want to generate private license2?,equipment.transaction.pvtEquipLicenseGeneration.show.grid.hyperlink.license2,Click here to generate private license2"
			extraHyperLinksWidth="16"
			extraHyperLinksColumnConditions="dummy,no||dummy,no"
			
			        
		 />
		 <!-- miscLink="PvtEquipLicenseGenerationAction.action" 
					miscLinkTask="licesnseGeneration"
					miscLinkAccessID="equipment.transaction.pvtEquipLicenseGeneration.show.grid.hyperlink"
					miscLinkToolTip="Click here to generate private license1"
					
						
					 -->
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
