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
		
			    <s:form action="CommodityWiseTrafficDatumAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="chlp.master.commodityWiseTrafficDatum.add" text="Click here to add new Commoditywise Datum"
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    <!-- show page modified on 13.06.2013 by prosenjit,as instructed by Subhabrata da. -->
	<g:Grid tableLabel="Commodity Wise Traffic Datum:"
			detailLinkAccessID="chlp.master.commodityWiseTrafficDatum.show.grid.hyperlink"
	        fieldNames="cargoDesc,datum,slab1,slab2,slab3,operationTypeDesc,actDeactFlagDesc"
			columnNames="Type Of Cargo,Datum,Slab 1,Slab 2,Slab 3,Operation Type,Active"
			columnLengths="20,10,12,12,12,12,10"
			hyperLinkdField="cargoDesc" primaryKeys="commodity_id"
			actionName="CommodityWiseTrafficDatumAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"	
			
			conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
