<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%
String param1=request.getSession().getAttribute("PARAM1").toString();
//String param2=request.getSession().getAttribute("PARAM2").toString();
System.out.println(param1);
//System.out.println(param2);
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">

</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />
  	
  	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<!-- Commented by Soumita on 17-04-2013 as instructed by Suman Da  -->
		<%-- <s:hidden name="__report" value="Reports\portOperation\shiftwiseCollectionDetails\ShiftwiseCollectionSummary.rptdesign" /> --%>
		<!-- Soumita : Commenting Ends -->
		
		<!-- Added By Soumita on 17-04-2013 as instructed by Suman Da -->
		<s:hidden name="__report" value="Reports\portOperation\shiftwiseCollectionSummary\Shiftwise_collection_Summary.rptdesign" />
		<!-- Soumita : Adding Ends -->
		
				<table cellpadding="2" cellspacing="2">
				
				<!-- Commented by Soumita on 17-04-2013 as instructed by Suman Da  -->
				<%-- <tr>
					<td><g:Fieldlabel text="Date"  isRequired="true" /></td>
					<td width="90%">
						<input type="text" name="P_date"
								value="" readonly="readonly" class="readOnlyTextBox" size="11" /> 								
						
						<input type=button class=calB onclick="g_Calendar.show(event,'P_date',false,'dd-mm-yyyy')">						
					</td>
					
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="Shift"  isRequired="true" /></td>
					<td width="300">
							<s:select name="P_shift" label="Shift"
							list="shiftDesc" listKey="key" listValue="value" headerKey="1"
						/>
							
					</td>
				</tr>
				
				<tr>
					<td><g:Fieldlabel text="Location"  isRequired="true" /></td>
					<td width="300">
							<s:select name="P_location" label="Shift"
							list="locDesc" listKey="key" listValue="value" headerKey="GG"
						/>
							
					</td>
				</tr> --%>
				<!-- Soumita : Commenting Ends -->
				<tr>
		    		<td>
		    			<br>
		    			<input type="hidden" name="P_USER_ID" value="<%=param1 %>" />
						<%-- <input type="hidden" name="rpt_path" value="<%=param2 %>" /> --%>
		    		</td>
	    	    </tr>
				<!-- Added By Soumita on 17-04-2013 as instructed by Suman Da -->
				<tr>
                    <td><g:Fieldlabel text="Date"  isRequired="true" /></td>
                    <td width="90%">
                        <input type="text" name="p_date"
                                value="" readonly="readonly" class="readOnlyTextBox" size="11" />                                 
                        
                        <input type=button class=calB onclick="g_Calendar.show(event,'p_date',false,'dd-mm-yyyy')">                        
                    </td>
                    
                </tr>
                
                <tr>
                    <td><g:Fieldlabel text="Shift"  isRequired="true" /></td>
                    <td width="300">
                            <s:select name="P_SHIFT_CODE" label="Shift"
                            list="shiftDesc" listKey="key" listValue="value" headerKey="1"
                        />
                            
                    </td>
                </tr>
                
                <tr>
                    <td><g:Fieldlabel text="Location"  isRequired="true" /></td>
                    <td width="300">
                            <s:select name="P_LOCATION" label="Shift"
                            list="locDesc" listKey="key" listValue="value" headerKey="GG"
                        />
                            
                    </td>
                </tr>
                <!-- Soumita : Adding Ends -->
                
				<tr>					
					<td align=right colspan="4">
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
		// Commented by Soumita on 17-04-2013 as instructed by Suman Da 
		/* var messageDate = document.forms[0].elements['P_date'].value;
		var shift = document.forms[0].elements['P_shift'].value; */
		// Soumita : Commenting Ends
		
		// Added By Soumita on 17-04-2013 as instructed by Suman Da
		var messageDate = document.forms[0].elements['p_date'].value;
        var shift = document.forms[0].elements['P_SHIFT_CODE'].value;
        // Soumita : Adding Ends
        
		if(messageDate == '')
		{
			alert("Date is required.");
			return false;
		}
		
		if(shift == '')
		{
			alert("Shift is required.");
			return false;
		}
		return;
	}
</script>
</html>
