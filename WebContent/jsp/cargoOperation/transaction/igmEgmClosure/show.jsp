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
		
			    <s:form action="IgmEgmClosureAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />	
				</s:form>
		
			    <g:QuickLink linkAccessId="cargoOperation.transaction.igmEgmClosure.add" text="Click here to Add new Igm/Egm Closure" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Igm/Egm Closure :"
			detailLinkAccessID="cargoOperation.transaction.igmEgmClosure.show.grid.hyperlink"
	        fieldNames="ia_ea_no,cha_name,vesselNameDesc,cargoNameDesc,igm_sb_cust_dclr_no,igm_sb_cust_dclr_date_s,iaEaFlagDesc"
			columnNames="IA EA No.,CHA Name,Vessel Name,Cargo Name,Igm/SB/Custom Declared No,Igm/SB/Custom Declared Date,IA/EA Flag"
			columnLengths="15,20,15,15,10,10,10"
			hyperLinkdField="ia_ea_no" primaryKeys="igm_egm_closure_id"
			actionName="IgmEgmClosureAction.action" task="edit" 
			tableHeightInPx="250" 									
			
			rootSearchActionName="IgmEgmClosureAction.action"
			rootSearchActionTask="filteredShow"	
							
			deleteLinkAccessID="cargoOperation.transaction.vesselCargoCompletion.show.delete"
			deleteLink="IgmEgmClosureAction.action"
			deleteLinkTask="delete"
			deleteLinkToolTip="Click to delete this Igm/Egm Closure"
			deleteLinkConfirmationMsg="Sure To Delete this Igm/Egm Closure?"
			/>
		<!-- conditionalFormatting="delFlagDesc:SEE,Yes,,Green@SEE,No,,Red"	 
		searchPageResultName="show"-->
				
			<!-- searchPageResultName="show"			 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
