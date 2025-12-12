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
		    <td align="left">
		
			    <s:form action="IaEaClosureAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />	
				</s:form>
		
			    <g:QuickLink linkAccessId="cargoOperation.transaction.igmEgmClosure.add" text="Click here to Add new IA/EA Closure" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<%-- <g:Grid tableLabel="IA/EA Closure :"
			detailLinkAccessID="cargoOperation.transaction.igmEgmClosure.show.grid.hyperlink"
	        fieldNames="ia_ea_no,cha_name,cargoNameDesc,filed_quantity,filed_uom_desc,filed_qty_mt,filed_fob_cif,actual_quantity,actual_uom_desc,actual_qty_mt,actual_fob_cif"
			columnNames="IA EA No,Agent,Cargo Name,Assessed Quantity,UOM,Assessed Quantity(MT),Assessed FOB/CIF,Actual Quantity,UOM,Actual Quantity(MT),Actual FOB/CIF"
			columnLengths="10,20,15,7,10,7,7,7,10,7,7"
			hyperLinkdField="ia_ea_no" 
			primaryKeys="ia_ea_no"
			actionName="IaEaClosureAction.action" 
			task="edit" 
			tableHeightInPx="250" 									
			
			rootSearchActionName="IaEaClosureAction.action"
			rootSearchActionTask="filteredShow"	
			/>	 --%>		
<!-- 			deleteLinkAccessID="cargoOperation.transaction.vesselCargoCompletion.show.delete" -->
<!-- 			deleteLink="IaEaClosureAction.action" -->
<!-- 			deleteLinkTask="delete" -->
<!-- 			deleteLinkToolTip="Click to delete this Igm/Egm Closure" -->
<!-- 			deleteLinkConfirmationMsg="Sure To Delete this Igm/Egm Closure?" -->
<!-- 			/> -->
		
		<g:Grid tableLabel="IA/EA Closure :"
			detailLinkAccessID="cargoOperation.transaction.igmEgmClosure.show.grid.hyperlink"
	        fieldNames="vessel_no,vessel_name,arrival_date_s,sailed_dt_s"
			columnNames="Vessel No,Vessel Name,Arrival Date,Sailing Date"
			columnLengths="20,20,20,20"
			hyperLinkdField="vessel_no" 
			primaryKeys="vcn,vessel_no"
			actionName="IaEaClosureAction.action" 
			task="edit" 
			tableHeightInPx="250" 									
			
			rootSearchActionName="IaEaClosureAction.action"
			rootSearchActionTask="filteredShow"	
			/>
			
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
