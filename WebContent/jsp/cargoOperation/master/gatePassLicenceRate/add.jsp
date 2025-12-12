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
		<s:form action="GatePassLicenceRateAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="addSave" />
			<s:hidden name="pk" value="" />		
			<s:hidden name="lpk" value="" />
			
				
			<table>
			<!-- R Start -->
				<tr>				
					<td width="200"><g:Fieldlabel text="Rate ID" isRequired="true" /></td>
					<td width="300px">
					<s:fielderror fieldName="bean.rate_id" /> 
					 <s:textfield name="bean.rate_id" size="15" maxlength="10" />
					</td>
			   </tr>

			<!-- R End -->
			<!-- R1 Start -->
				<tr>				
					<td width="200"><g:Fieldlabel text="Pass description" isRequired="true" /></td>
					<td width="300px">
					<s:fielderror fieldName="bean.pass_description" /> 
					 <!-- <s:textfield name="bean.pass_description" size="100" maxlength="500" /> -->
					 <s:textarea name="bean.pass_description" cols="75" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
											readonly="false" /> 
					</td>
			   </tr>

			<!-- R1 End -->
			<!-- R2 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="Pass Period" isRequired="true" /></td>
						<td width="300px">
					    	<s:fielderror fieldName="bean.pass_period" /> 
						<s:select name="bean.pass_period" label="Pass Period"
								list="passPeriodDesc" listKey="key" listValue="value" headerKey="E"
						/>
						</tr>
			<!-- R2 End -->
			<!-- R3 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="Pass Head Count" isRequired="true" /></td>
						<td width="300px">
					    	<s:fielderror fieldName="bean.pass_head_count" /> 
						<s:select name="bean.pass_head_count" label="Pass Head Count"
								list="passHeadCountDesc" listKey="key" listValue="value" headerKey="E"
						/>
						</tr>
			<!-- R3 End -->
			<!-- R4 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="In/Out" isRequired="true" /></td>
						<td width="300px">
					    	<s:fielderror fieldName="bean.in_out" /> 
						<s:select name="bean.in_out" label="Pass Head Count"
								list="inOutDesc" listKey="key" listValue="value" headerKey="I"
						/>
						</tr>
			<!-- R4 End -->
			<!-- R5 Start -->
					
					<tr>	
						<td width="150"><g:Fieldlabel text="Category" isRequired="true" /></td>
						<td width="300px">
					    	<s:fielderror fieldName="bean.category_cd" /> 
						<s:select name="bean.category_cd" label="Pass Head Count"
								list="categoryCdDesc" listKey="key" listValue="value" headerKey="I"
						/>
						</tr>
			<!-- R5 End -->
			<!-- R6 Start -->
				<tr>				
					<td width="200"><g:Fieldlabel text="Pass Rate" isRequired="true" /></td>
					<td width="300px">
					<s:fielderror fieldName="bean.pass_rate" /> 
					 <s:textfield name="bean.pass_rate" size="20" maxlength="15" cssClass="rightToLeft"/>
					</td>
			   </tr>

			<!-- R6 End -->
			<!-- R7 Start -->
				<tr>				
					<td width="200"><g:Fieldlabel text="GL Code" isRequired="true" /></td>
					<td width="300px">
					<s:fielderror fieldName="bean.gl_code" /> 
					 <s:textfield name="bean.gl_code" size="20" maxlength="15" cssClass="rightToLeft"/>
					</td>
			   </tr>

			<!-- R7 End -->
			</table>
				
				
				<table width=100%>
				
				<tr>
					<td align="center" >
						<g:SubmitButton buttonId="cargoOperation.master.gatePassLicenceRate.add.save" classStyle="button_example" buttonLabel="Save" />
					</td>
				</tr>
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Gate Pass and Licence Rate master Show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<g:Grid tableLabel="Gate Pass and Licence Rate added by this user after his/her last login"
		    fieldNames="rate_id,pass_description,pass_period,pass_head_count,pass_rate,gl_code"
			columnNames="Rate ID,Pass description,Pass Period,Pass Head Count,Pass Rate,GL Code"
			columnLengths="10,40,10,10,10,10"
			hyperLinkdField="rate_id" primaryKeys="rate_id"
			actionName="GatePassLicenceRateAction.action" task="edit" 
			
		/>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>