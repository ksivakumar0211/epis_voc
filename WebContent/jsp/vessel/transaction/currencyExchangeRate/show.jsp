<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>
<%
request.getSession().setAttribute("PAGE","edit");
%>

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
		
			    <s:form action="CurrencyExchangeRateAction">
			    <s:hidden name="task" value="addSave" />
				<s:hidden name="pk" value="" />
				<s:hidden name="lpk" value="" />
				</s:form>
				<g:QuickLink text="Click here to add new Currency Exchange Rate" 
				     		 task="add" />
				     					 
		    </td>
	    </tr>
    </table>
			<g:Grid tableLabel="Currency Exchange Rate:"
					detailLinkAccessID="vessel.transaction.currencyExchangeRate.show.grid.hyperlink"
			        fieldNames="exchange_date_s,exchange_rate"
					columnNames="Exchange Date,Exchange Rate "
					columnLengths="10,10,10"
					hyperLinkdField="exchange_date_s" 
					primaryKeys="exchange_sl_no"
					actionName="CurrencyExchangeRateAction.action" 
					task="edit" 
					tableHeightInPx="300" 						
					rootSearchActionName="CurrencyExchangeRateAction.action"
			        rootSearchActionTask="filteredShow"
											
			/>
<!-- //searchPageResultName="show" -->
	<g:PopupMessage height="100" width="40" top="70" left="140"/> 
	<jsp:include page="/jsp/common/footer.jsp"  />	
</body>

</html>