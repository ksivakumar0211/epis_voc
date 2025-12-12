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
		
			    <s:form action="PvtEquipLicenseAssmtAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>		
			    <g:QuickLink linkAccessId="equipment.transaction.pvtEquipLicenseAssmt.add" text="Click here to add new Pvt. Equip License Assessment" task="add" />		 
		    </td>
	    </tr>
    </table>
	
	<%-- The following block is commented by Achintya on 18102012, as instructed by Subhajit Da (Subhajit Saha)
         Reason: To hide delete button from Show Page Grid.
        
	<g:Grid tableLabel="Private Equipment License Assessment List:"
			detailLinkAccessID="equipment.transaction.pvtEquipLicenseAssmt.show.grid.hyperlink"
		    fieldNames="priv_eq_lice_assm_id,appl_id,agentName,equipTypeDesc,equip_id_no,tot_amount"
		    columnNames="License Assessment Id,Application Id,Agent Name,Equipment Type,Equipment Id No,Total Amount"
		    columnLengths="10,10,20,20,20,10,10"
			hyperLinkdField="priv_eq_lice_assm_id" primaryKeys="priv_eq_lice_assm_id"
			actionName="PvtEquipLicenseAssmtAction.action" task="edit"
			tableHeightInPx="300" 						
			
			rootSearchActionName="PvtEquipLicenseAssmtAction.action"
			rootSearchActionTask="filteredShow"	
			
			deleteLinkAccessID="equipment.transaction.pvtEquipLicenseAssmt.delete"
			deleteLink="PvtEquipLicenseAssmtAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Pvt. Equip License Assessment"
			deleteLinkConfirmationMsg="Sure To Delete?"	
		 />
	 --%>
	 
	 <g:Grid tableLabel="Private Equipment License Assessment List:"
			detailLinkAccessID="equipment.transaction.pvtEquipLicenseAssmt.show.grid.hyperlink"
		    fieldNames="priv_eq_lice_assm_id,appl_id,agentName,equipTypeDesc,equip_id_no,tot_amount"
		    columnNames="CFS No.,Application Id,Agent Name,Equipment Type,Equipment Id No,Total Amount"
		    columnLengths="10,10,20,20,20,10,10"
			hyperLinkdField="priv_eq_lice_assm_id" primaryKeys="priv_eq_lice_assm_id"
			actionName="PvtEquipLicenseAssmtAction.action" task="edit"
			tableHeightInPx="260" 						
			
			rootSearchActionName="PvtEquipLicenseAssmtAction.action"
			rootSearchActionTask="filteredShow"						
	 />
	 
	 <!-- 
	        extraHyperLinks="PvtEquipLicenseAssmtAction.action,billGenerate,Generate Bill,Do you want to Generate Bill?,equipment.transaction.pvtEquipLicenseAssmt.show.grid.hyperlink,Click to Generate Bill"
			extraHyperLinksWidth="7"
			extraHyperLinksColumnConditions="priv_eq_lice_assm_id,1"
	  -->
	 <g:PopupMessage height="100" width="40" top="70" left="140"/>
	
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
