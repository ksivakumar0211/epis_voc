<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">
  	
<!-- As per requirement, indicated in Ticket no. 8000001314(where (file name: POS 14102015.xls in mail dated on 14/10/2015)
  stated particular indent not required,  the data sheet has to be printed for 
  all indents for the selected date & shift. therefore the following report design name
  is modified instead of 'StevedoreDataSheet.rptdesign' dated on  27/10/2015 by dipika -->

		<s:hidden name="__report" value="reports\chlp\CH023\ShoreDataSheet_28102015.rptdesign" />
<!-- dipika   27/10/2016-->		
		
				<table cellpadding="2" cellspacing="2">
									
				<!-- R1 Start -->
				<tr>
					<td><g:Fieldlabel text="Date"  isRequired="true" /></td>
					<td width="300px">
						<input type="hidden" name="p_date" />
					<input type="text" name="p_date_temp"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" />		
						<input type=button class=calB onclick="g_Calendar.show(event,'p_date_temp',false,'dd-mm-yyyy')">		
					</td> 
					
					<td><g:Fieldlabel text="Shift" /></td>
					<td>	
						<s:select name="p_shift" label="Shift"
							list="shiftDesc" listKey="key" listValue="value" headerKey="1"
						/>
					</td>		
				</tr>
				<!-- R1 End -->
				
 <!-- As per requirement, indicated in Ticket no. 8000001314(where(file name: POS 14102015.xls in mail dated on 14/10/2015)
  stated particular indent not required, therefore the following codes are commented dated on  27/10/2015 by dipika -->

				<!-- R2 Start -->
<!-- 				<tr>	
					<td><g:Fieldlabel text="Resource Indent Id" isRequired="true" /></td>
					    <td width="300">
						<s:fielderror fieldName="p_INDENT_CODE" /> 
						<s:textfield name="p_INDENT_CODE" size="20" maxlength="20" readonly="true" cssClass="readOnlyTextBox"/>
						<g:Lookup 
											  lookupID="lookup_ResourceIndent"
									          fieldNames="indent_code"
											  columnNames="Indent Id"
										      textFieldNames="p_INDENT_CODE"
										      actionName="CH023Action.action" 
										      task="lookupResourceIndent" 
											  lookupTitle="Indent Id"
										      height="200"
										      width="200"
										      paramFieldNames="Date,Shift"
										      paramLists="p_date,p_shift"
									/>
					   </td>
<!--dipika 27/10/2015 -->					   
					
					<!--  <td><g:Fieldlabel text="Cargo" isRequired="true" /></td>
					<td>						 
						<s:textfield name="cargoDesc" size="30" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="PCARGO" />
						
						<g:Lookup 
							lookupID="lookup_cargo"
							fieldNames="cargo_cd_desc,cargo_cd"
							columnNames="Cargo Name,Cargo Code"
							textFieldNames="cargoDesc,PCARGO"
							actionName="CH023Action.action" task="lookupCargo" 
							lookupTitle="Cargo"
							height="200"
							width="350"											     
						/>	
					</td>
					</tr>
					<!-- R2 End -->
					
					<!-- R3 Start -->
					<!--<tr>
					<td><g:Fieldlabel text="Agent Name" isRequired="true" /></td>
					<td>						 
						<s:textfield name="agentName" size="35" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="PEMP" />
						<s:hidden name="PAGENT" />
											
						<g:Lookup 
							lookupID="lookup_agent"
							fieldNames="party_cd,man_agent_code,agent_nm"
							columnNames="Agent Party CD,Man Agent CD,Agent Name"
							textFieldNames="PEMP,PAGENT,agentName"
							actionName="CH023Action.action" task="lookupAgent" 
							lookupTitle="Agent"
							height="200"
							width="400"											     
						/>	
					</td>
					<%-- <td><g:Fieldlabel text="Agent Code" isRequired="true" /></td>
					<td>						 
						<s:textfield name="PAGENT" size="30" readonly="true" cssClass="readOnlyTextBox" />
					</td> --%>
				</tr>-->
				<!-- R3 End -->
<!-- Priyanka Commented -->														
<!-- 				<tr>					 -->
<!-- 					<td align=right colspan="4"> -->
<!-- 						<input type="submit" value="Report" onclick="return formValidate();"> -->
<!-- 					</td> -->
<!-- 				</tr> -->
<!-- Priyanka Added -->							
			<tr>					
				<tr>					
					<td align=right colspan="4">
						<input type="submit" value="Report" onclick="return formValidate();">
						&nbsp;&nbsp;&nbsp;<input type="button" onclick="if(formValidate())submitDynamicReport()" value="Download Report"/>
					</td>
				</tr>
			</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>	
	/* This function invokes after closing the Date Picker. */
	function afterDateTimePicker(fld)
	{		
		if(fld == "p_date_temp")
		{
			var pDate = document.forms[0].elements['p_date_temp'].value;
			if(pDate != '')
				document.forms[0].elements['p_date'].value  =  pDate.substring(0,2) + "/"+pDate.substring(3,5) + "/" + pDate.substring(6,10);
		}
	}

	function formValidate()
	{
		var pDate = document.forms[0].elements['p_date_temp'].value;
		
		
/* As per requirement, indicated in Ticket no. 8000001314(where(file name: POS 14102015.xls in mail dated on 14/10/2015)
				  stated particular indent not required, therefore the following codes are commented dated on  27/10/2015 by dipika*/
		 

		  //var p_INDENT_CODE = document.forms[0].elements['p_INDENT_CODE'].value;   //    Dipika 27/10/2015

		
		/*	var pCargo= document.forms[0].elements['cargoDesc'].value;
		var pEmp= document.forms[0].elements['agentName'].value;*/
		/* var pCargo= document.forms[0].elements['PCARGO'].value;
		var pAgent= document.forms[0].elements['PAGENT'].value; */
		
		
		if(pDate == '')
		{
			alert("Date is required.");
			return false;
		} 
		
		/* if(ps == '')
		{
			alert("Shift is required.");
			return false;
		}  */
		

/* As per requirement, indicated in Ticket no. 8000001314(where(file name: POS 14102015.xls in mail dated on 14/10/2015)
		  stated particular indent not required, therefore the following codes are commented dated on  27/10/2015 by dipika*/

		
	/*	if(p_INDENT_CODE == '')
		{
			alert("Resource Indent Id is required.");
			return false;
		} */  // Dipika 27/10/2015
		
		
		
		/* if(pAgent == '')
		{
			alert("Agent Code is required.");
			return false;
		}  */
		
	/*	if(pCargo == '')
		{
			alert("Cargo is required.");
			return false;
		} 
		
		if(pEmp == '')
		{
			alert("Agent Name is required.");
			return false;
		} */
		//return; //Priyanka commented
		return true; //Priyanka added
	}
</script>
</html>
