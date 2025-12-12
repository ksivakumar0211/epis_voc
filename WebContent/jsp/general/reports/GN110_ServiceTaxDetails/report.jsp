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

		<s:hidden name="__report" value="reports\general\GN110_ServiceTaxDetails\Service Tax Details.rptdesign" />
			<table cellpadding="2" cellspacing="2">
				
				<tr>
                    <td width="140"><g:Fieldlabel text="From Date" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="P_from_date" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'P_from_date',false,'dd/mm/yyyy')">
					</td>
            
                    <td width="140"><g:Fieldlabel text="To Date" isRequired="true" /></td>
					<td width="200">
					<s:textfield name="P_to_date" readonly="true" size="15"
						         cssClass="readOnlyTextBox" />					 
					<input type=button class=calB 
					onclick="g_Calendar.show(event,'P_to_date',false,'dd/mm/yyyy')">
					</td>
            
                </tr>
                
                <tr>
                    <td><g:Fieldlabel text="Category"  isRequired="true" /></td>
                    <td>
                          <s:select name="p_Category" label="Category"
                           list="categoryDesc" listKey="key" listValue="value" headerKey="DEBIT"
                        />
                            
                    </td>
               
                    <td><g:Fieldlabel text="Status"  isRequired="true" /></td>
                    <td>
                          <s:select name="p_Status" label="Shift"
                          list="paymentStatusDesc" listKey="key" listValue="value" headerKey="Pending"
                        />
                            
                    </td>
                </tr>
                
                <tr>
                    <td><g:Fieldlabel text="Type&nbsp;of&nbsp;Payment"  isRequired="true" /></td>
                    <td>
                          <s:select name="P_Type_of_payment" label="Shift"
                          list="paymentTypeDesc" listKey="key" listValue="value" headerKey=" "
                        />                           
                    </td>
                    
                    <td><g:Fieldlabel text="Service"  isRequired="true" /></td>
                  <td>
                		<s:select name="P_Service" label="Service" list="serviceDesc" listKey="key" listValue="value" headerKey="%Marine%"  />  
                </td>
                                      
                </tr>
                
				<tr>					
					<td align=center colspan="4">
						<input type="submit" value="Report" onclick="return formValidate();">
					</td>
				</tr>
				
				</table>
				
  	</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>

<script>
	function formValidate()
	{
		var f_date = document.forms[0].elements['P_from_date'].value;
		var t_date = document.forms[0].elements['P_to_date'].value;
      //  var category = document.forms[0].elements['p_Category'].value;
       // var status = document.forms[0].elements['p_Status'].value;
       // var type = document.forms[0].elements['P_Type_of_payment'].value;
        
		if(f_date == '')
		{
			alert("From Date is required.");
			return false;
		}
		
		if(t_date == '')
		{
			alert("To Date is required.");
			return false;
		}
		
		/* if(category == '')
		{
			alert("Category is required.");
			return false;
		}
		
		if(status == '')
		{
			alert("Shift is required.");
			return false;
		} */
/* 		if(type == '')
		{
			alert("Type is required.");
			return false;
		}
		 */
		return;
	}
</script>
</html>
