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
		
			    <s:form action="CHLPCommodityWiseDatumAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="chlp.master.datum.add.save" text="Click here to add new Commoditywise Datum"
				     task="add" />		 
		    </td>
	    </tr>
    </table>
	<g:Grid tableLabel="Commoditywise Datum:"
			detailLinkAccessID="chlp.master.datum.show.grid.hyperlink"
	        fieldNames="cargo_cd_desc,name_of_commodity,datum,actDeactFlagDesc"
			columnNames="Type Of Cargo,Commodity,Datum,Active"
			columnLengths="15,15,15,15"
			hyperLinkdField="name_of_commodity" primaryKeys="commodity_id"
			actionName="CHLPCommodityWiseDatumAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"	
			
			conditionalFormatting="actDeactFlagDesc:SEE,Yes,,Green@SEE,No,,Red"
			
	/>
	
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
	</body>

</html>
