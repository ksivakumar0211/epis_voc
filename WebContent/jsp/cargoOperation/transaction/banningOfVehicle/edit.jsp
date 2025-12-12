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
		<s:form action="BanningOfVehicleAction" enctype="multipart/form-data" method="POST">
		
			<s:hidden name="task" value="editSave" />
			<s:hidden name="pk" value="" />	
			<s:hidden name="lpk" value="" />
			<s:hidden name="bean.zone_id" />
						
			<table>
			<!-- R2 Start -->
			<tr>
			<td><g:Fieldlabel text="Vehicle No" isRequired="true" /></td>
				<td>
					<s:fielderror fieldName="bean.vehicle_no" /> 
					<s:textfield name="bean.vehicle_no" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			<!-- R2 End -->
			<!-- R2 Start -->
					
			<tr>	
				<td><g:Fieldlabel text="Banned Type" isRequired="true" /></td>
				<td>
			    	<s:fielderror fieldName="bean.band_type" /> 
				<s:textfield name="bean.bandTypeDesc" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			<!-- R2 End -->
			<!-- R Start -->
			<tr>	
				<td><g:Fieldlabel text="Banned From On" isRequired="true" /></td>
				<td>
					<s:textfield name="bean.banded_from_on_s" size="20" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
		   </tr>

			<!-- R End -->
			<!-- R1 Start -->
			<tr>				
				<td width="200"><g:Fieldlabel text="Banned Remark" isRequired="false" /></td>
				<td width="300px">
				 <s:fielderror fieldName="bean.band_remark" /> 
				 <s:textarea name="bean.band_remark" cols="75" rows="1" onkeypress="imposeTextAreaMaxLength(event, this, 250);" 
										readonly="true" cssClass="readOnlyTextBox"/> 
				</td>
		   </tr>

			<!-- R1 End -->
			<!-- R Start -->
			<tr>			
				<td><g:Fieldlabel text="Agent Code" isRequired="false" /></td>
					<td>
					<s:textfield name="bean.agentNm" size="50" readonly="true" cssClass="readOnlyTextBox"/>
				</td>
			</tr>
			<!-- R End -->
			<!-- R2 Start -->
			<tr>
				<td><g:Fieldlabel text="No.of Times" isRequired="false" /></td>
					<td>
					<s:textfield name="bean.no_of_times" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/>
				</td>
			</tr>
			<!-- R2 End -->
			</table>
			
			<br>
		</s:form>
		
		<table width="100%">
			<tr>
				<td align="right">	          
					<g:QuickLink text="Back to Vehicle Banning show" 
				                 task="show" />	          
				</td>
			</tr>
		</table>
		
		<jsp:include page="/jsp/common/footer.jsp"  />
	
	</body>
</html>