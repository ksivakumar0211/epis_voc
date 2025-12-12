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
		
			    <s:form action="CargoCongestionAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
				
				<g:QuickLink linkAccessId="portOperation.transaction.cargoCongestion.add" text="Click here to add new Cargo Congestion" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Cargo Congestion:"
			detailLinkAccessID="portOperation.transaction.cargoCongestion.show.grid.hyperlink"
	        fieldNames="ia_ea_no,item_no,store_order_id,occupency_id,congestion_date_s"
			columnNames="IA EA Number,Item Number,Store Order Id,Occupency Id,Congestion Date"
			columnLengths="10,10,10,10,10"
			hyperLinkdField="ia_ea_no" 
			primaryKeys="congestion_id"
			actionName="CargoCongestionAction.action" 
			task="edit" 
			tableHeightInPx="300" 						
			rootSearchActionName="CargoCongestionAction.action"
			rootSearchActionTask="filteredShow"	 
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
