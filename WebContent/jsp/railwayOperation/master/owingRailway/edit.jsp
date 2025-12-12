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
		<s:form action="OwingRailwayAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />	
			
				<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;width: 99%'>	
			
			<table>
				<!-- Hidden Filed (PK) - Start -->
				<!--s:hidden name="bean.or_cd" /-->
				<!-- Hidden Filed (PK) - End -->
				
				<!-- R1 Start -->
				<tr>				
					<td width="150"><g:Fieldlabel text="Owning&nbsp;Railway&nbsp;Code" isRequired="true" /></td>
					<td width="300px">
					    <!-- s:fielderror fieldName="bean.man_or_cd" /--> 
					    <!-- s:textfield name="bean.man_or_cd" size="10" maxlength="10" /-->
					    <s:fielderror fieldName="bean.or_cd" /> 
					    <s:textfield name="bean.or_cd" size="10" readonly="true" cssClass="readOnlyTextBox" />
					</td>
					</tr>
					
			</table>
					<!-- R1 End -->
					<!-- R2 Start -->
					<table>
					<tr>	
					<td width="150"><g:Fieldlabel text="Owning&nbsp;Railway&nbsp;Description" isRequired="true" /></td>
					<td width="300px">
					    <s:fielderror fieldName="bean.or_desc" /> 
					    <s:textfield name="bean.or_desc" size="35" maxlength="50" />
					</td>		
				</tr>
				</table>
				<!-- R2 End -->
				</div>
					<table width="90%">
				
				<tr >
					<td align="center">
						<%-- <g:SubmitButton buttonId="railwayOperation.master.owingRailwayOperation.add.save" classStyle ="button_example" buttonLabel="Save" /> --%>
						<!-- Access key modified on 13.09.2013,according to the Access allocation (nirmalendu da)-->
						<g:SubmitButton buttonId="railwayOperation.master.owingRailwayOperation.edit.save" classStyle ="button_example" buttonLabel="Save" />
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Owning Railway Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>