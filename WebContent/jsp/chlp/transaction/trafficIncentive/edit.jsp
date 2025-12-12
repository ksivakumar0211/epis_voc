<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/jsp/common/header.jsp" />

<s:form action="TrafficIncentiveAction" enctype="multipart/form-data" method="POST">
	<s:hidden name="task" value="editSave" />
	<s:hidden name="pk" value="" />
	<s:hidden name="lpk" value="" />
	
	<!--Table starts-->
	<table>
	<!-- PK -->
	<s:hidden name="bean.transaction_id" />
	<!-- PK -->
	<tr>
	<td width="150"><g:Fieldlabel text="Transaction Date"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.transaction_date_s" />
		<s:textfield name="bean.transaction_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>					 
		<input type=button class=calB 
		onclick="g_Calendar.show(event,'bean.transaction_date_s',false,'dd-mm-yyyy')">
	</td>
	
	<td width="150"><g:Fieldlabel text="Incentive Date"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.incentive_date_s" />
		<s:textfield name="bean.incentive_date_s" size="15" readonly="true" cssClass="readOnlyTextBox"/>					 
		<input type=button class=calB 
		onclick="g_Calendar.show(event,'bean.incentive_date_s',false,'dd-mm-yyyy')">
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Shift"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.shift" /> 
		<s:textfield name="bean.shift" size="20"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Employee"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.emp_no" /> 
		<s:textfield name="bean.emp_name" size="20"/> 
		<s:hidden name="bean.emp_no"></s:hidden>
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Cargo"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.cargo_desc" /> 
		<s:textfield name="bean.cargo_desc" size="20"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Quantity"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.qty" /> 
		<s:textfield name="bean.qty" size="20"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Operation Type" /></td>
	<td width="250">
		<s:select name="bean.operation_type" label="Operation Type"
		list="operationTypeDesc" listKey="key" listValue="value" headerKey="G"
		/>
	</td>
	
	<td width="150"><g:Fieldlabel text="Datum"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.datum" /> 
		<s:textfield name="bean.datum" size="20"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Process Wage"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.process_wage" /> 
		<s:textfield name="bean.process_wage" size="20"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Process Wage Amount(INR)"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.process_wage_pmt" /> 
		<s:textfield name="bean.process_wage_pmt" size="20"/> 
	</td>
	</tr>
	
	<tr>
	<td width="150"><g:Fieldlabel text="Incentive Amount(INR)"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.incentive_amount" /> 
		<s:textfield name="bean.incentive_amount" size="20"/> 
	</td>
	
	<td width="150"><g:Fieldlabel text="Gang Number"/></td>
	<td width="250">
		<s:fielderror fieldName="bean.gang_number" /> 
		<s:textfield name="bean.gang_number" size="20"/> 
	</td>
	</tr>
	</table>
	<!-- Table Ends -->
	
<!--  	<table width=100% >
		<tr>
			<td align=right><g:SubmitButton buttonId="chlp.transaction.trafficIncentive.edit.save" buttonLabel="Save"/></td>
		</tr>
	</table>-->
  <g:PopupMessage height="100" width="40" top="70" left="140"/>  
  
</s:form>

<table width="100%">
	<tr>
		<td align="right">
			<g:QuickLink linkAccessId="chlp.transaction.trafficIncentive.show" text="Back to Traffic Incentive Show" task="show" />
		</td>
	</tr>
</table>
<jsp:include page="/jsp/common/footer.jsp"  />

</body>
</html>