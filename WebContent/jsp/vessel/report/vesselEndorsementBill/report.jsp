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

	<g:PopupMessage height="100" width="40" top="70" left="140"/>
  	
  <form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">
 	
<!--form target="_blank" action="/birtweb/frameset"  method="GET"-->
		<s:hidden name="__report" value="reports\vessel\vesselEndorsementBill\vesselEndorsementBill.rptdesign" />
	
		<div align="center" >
			<div align="left" style="width:100%;" id="tabberidx" class="tabber">
				<div class="tabbertab" style="height:100px">
				<H2>Endorsement Detail</H2>
				<table cellpadding="2" cellspacing="2">
				<tr>
					<td width="250"><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
					<td width="200">
						<s:textfield name="vessel_no" size="35" maxlength="40"/> 
					</td>
					
					<td width="250"><g:Fieldlabel text="Agent" isRequired="true" /></td>
					<td width="200">
						<s:textfield name="agent" size="35" maxlength="60"/> 
					</td>
					
				</tr>
				<tr>
					<td align=right colspan="5">
						
						<s:submit type="submit" value="Report"  onclick="validate();"/>
				</td>
				</tr>
				</table>
				</div>
			</div>
		</div>		
  	</form>
  	<jsp:include page="/jsp/common/footer.jsp"  />
	<script type="text/javascript">
	function validate()
	{
		var vessel_no = document.forms[0].elements['vessel_no'].value;
		var agent = document.forms[0].elements['agent'].value;
				
		if(vessel_no == '')
		{
			alert("Vessel No is required.");
			return false;
		} 

		if(agent == '')
		{
			alert("Agent is required.");
			return false;
		} 
	}
	</script>
</body>
</html>
