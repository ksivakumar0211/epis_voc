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
	<s:form action="CurrencyExchangeRateAction" method="POST">
		<s:hidden name="task" value="currencyExchangeRateSave" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.exchange_sl_no"/>
	<table>
		
	   <tr>	
	   <!-- swapping two fields as per instruction of suvashis da : Priyanka Starts -->
			<td><g:Fieldlabel text="Exchange Date" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.exchange_date_s" />
				<s:textfield name="bean.exchange_date_s" size="20" readonly="true" 
					         cssClass="readOnlyTextBox" />	
			<%
		  String pagename= (String)request.getSession().getAttribute("PAGE");
		if(pagename==null || pagename.equals("add"))
		{
	   %>		         
					         <input type=button class=calB 
				onclick="g_Calendar.show(event,'bean.exchange_date_s',false,'dd-mm-yyyy')">	
	
			<%
		    }
			%>						 
			</td>
			
			<td><g:Fieldlabel text="Exchange Rate" isRequired="true" /></td>
			<td width="300">
				<s:fielderror fieldName="bean.exchange_rate" />
				<s:textfield name="bean.exchange_rate" size="15" maxlength="13"
					         cssClass="rightToLeft" />					 
			</td>
		<!-- swapping two fields as per instruction of suvashis da : Priyanka Ends -->
		</tr>
			
	</table>
	<table width="100%">
		<tr>			
			<td align="right">
					<g:SubmitButton buttonId="vessel.transaction.currencyExchangeRate.save" 
									buttonLabel="Save"/>
			</td>
		</tr>
		
		</table>	
		<%
		  pagename= (String)request.getSession().getAttribute("PAGE");
		if(pagename==null || pagename.equals("add"))
		{
	   %>
		<g:Grid tableLabel="Currency Exchange Rate added by this user after his/her last login"
					detailLinkAccessID="vessel.transaction.currencyExchangeRate.show.grid.hyperlink"
			        fieldNames="exchange_date_s,exchange_rate"
					columnNames="Exchange Date,Exchange Rate "
					columnLengths="10,10,10"
					hyperLinkdField="exchange_date_s" 
					primaryKeys="exchange_sl_no"
					actionName="CurrencyExchangeRateAction.action" 
					task="edit" 
										
			/>
			
			<%
		    }
			%>
			
		<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to Currency Exchange Rate Show Page" 
						     task="show" />	          
			</td>
		</tr>
		</table>
		<g:PopupMessage height="100" width="40" top="70" left="140"/>
		<jsp:include page="/jsp/common/footer.jsp"  />
	</s:form>
</body>
</html>
