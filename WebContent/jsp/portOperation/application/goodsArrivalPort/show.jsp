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
		
			    <s:form action="GoodsArrivalPortAction">
					<s:hidden name="task" value="addSave" />
					<s:hidden name="pk" value="" />
					<s:hidden name="lpk" value="" />
				</s:form>
		
			    <g:QuickLink linkAccessId="portOperation.application.goodsArrivalPort.add" text="Click here to Add new Goods Arrived At port" 
				     task="add" />		 
		    </td>
	    </tr>
    </table>
    
	<g:Grid tableLabel="Goods Arrived At port:"
			detailLinkAccessID="portOperation.application.goodsArrivalPort.show.grid.hyperlink"
	        fieldNames="poche06_document_number,poche06_amendment_number,statusFlagDesc"
			columnNames="Document number,Amendment number,Active"
			columnLengths="30,30,30"
			hyperLinkdField="poche06_document_number" primaryKeys="poche06_document_number,poche06_amendment_number"
			actionName="GoodsArrivalPortAction.action" task="edit" 
			tableHeightInPx="300" 						
			searchPageResultName="show"
			
			conditionalFormatting="del_flag:SEE,Yes,,Green@SEE,No,,Red"
			
			
			
			
			
	/>
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>
