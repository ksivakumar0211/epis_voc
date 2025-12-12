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
		
			    <s:form action="DemurrageRateAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />	
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.master.demurrageRate.add" text="Click here to Add new Demurrage Rate" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Demurrage Rate :"
			detailLinkAccessID="portOperation.master.demurrageRate.show.grid.hyperlink"
	        fieldNames="low_limit,high_limit,uomDesc,applicationTypeDesc,zoneDesc,locationDesc,rate,effective_from_s,effective_to_s,actDeactDesc"
			columnNames="Lower Limit,Higher Limit,UOM,Application Type,Zone,Location,Rate,Effective From,Effective To,Active"
			columnLengths="9,9,10,11,10,10,10,8,8,7"
			hyperLinkdField="low_limit" primaryKeys="sor_slab_id"
			actionName="DemurrageRateAction.action" task="edit" 
			tableHeightInPx="300" 									
			conditionalFormatting="actDeactDesc:SEE,Yes,,Green@SEE,No,,Red"		
			
			rootSearchActionName="DemurrageRateAction.action"
			rootSearchActionTask="filteredShow"		
			/>
			
			<!-- searchPageResultName="show"			 -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
