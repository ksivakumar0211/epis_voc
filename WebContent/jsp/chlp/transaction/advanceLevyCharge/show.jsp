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
		
			    <s:form action="AdvanceLevyChargeAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" /> 
				</s:form>
		
			    <g:QuickLink linkAccessId="chlp.transaction.advanceLevyCharge.add" text="Click here to add new Advance Royalty Charge" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Advance Royalty Charge:"
			detailLinkAccessID="chlp.transaction.advanceLevyCharge.show.grid.hyperlink"
	        fieldNames="tran_no,tran_dt_s,cargoDesc,qty_of_cargo,amt,cfs_no"
			columnNames="Royalty Code,Date of Transaction,Cargo,Quantity of Cargo to be handled (MT),Royalty Amount (INR),CFS Number"
			columnLengths="20,20,18,20,20,20"
			hyperLinkdField="tran_no" primaryKeys="tran_no"
			actionName="AdvanceLevyChargeAction.action" task="edit" 
			tableHeightInPx="450"
			
			
			extraHyperLinks="AdvanceLevyChargeAction.action,billGenerate,Generate Royalty Demand,Are You sure to Generate?,chlp.transaction.advanceLevyCharge.show.grid.hyperlink,Click to Generate"
			extraHyperLinksWidth="25"
			extraHyperLinksColumnConditions="reportGenration,No"
			
			rootSearchActionName="AdvanceLevyChargeAction.action"
			rootSearchActionTask="filteredShow"
						
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
