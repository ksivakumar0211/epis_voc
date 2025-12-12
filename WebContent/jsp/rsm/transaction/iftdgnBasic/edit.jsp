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
	
	<s:form action="IFTDGNBasicAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="350">
					<s:textfield name="bean.vcn" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="IMO Number" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.imo_number" size="30" maxlength="200" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="IGM Number" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.igm_number" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				<td><g:Fieldlabel text="IGM Date" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.igm_date" size="30" maxlength="200" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Voyage Number" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.voyage_number" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Vessel Country Code" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.vessel_country_code" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			
			
			<tr>
				<td><g:Fieldlabel text="Shipping Agent" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.shipping_agent" size="30" maxlength="200" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			
				<td><g:Fieldlabel text="Shipping Line" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.shipping_line" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
							
				<td><g:Fieldlabel text="CallSign" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.callSign" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			

			
			<!-- R1 End -->
			
		</table>
		<br>
	</s:form>
	
	
		
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to PCS IFTDGN Header Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>