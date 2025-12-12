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
	
	<s:form action="IFTDGNConsignmentAction" enctype="multipart/form-data" method="POST">
	
		<s:hidden name="task" value="editSave" />
		<s:hidden name="pk" value="" /><s:hidden name="lpk" value="" />		
		
		<table>			
			<!-- R1 Start -->
			<tr>
				<td><g:Fieldlabel text="VCN" isRequired="true" /></td>
				<td width="350">
					<s:textfield name="bean.vcn" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="CA Code" isRequired="true" /></td>
				<td width="350">
					<s:textfield name="bean.ca_code" size="30" maxlength="200" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="IGM Number" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.igm_number" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				<td><g:Fieldlabel text="UN No" isRequired="true" /></td>
				<td width="350">
					<s:textfield name="bean.un_imdg_number" size="30" maxlength="200" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="IGM Line Number" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.igm_line_number" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				<td><g:Fieldlabel text="IGM Sub Line Number" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.igm_subline_number" size="30" maxlength="200" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
				
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="IMO Class IMDG" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.imo_class" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="(MLO) Class" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.mlo_class" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="EMS" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.ems" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="MFAG" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.mfag" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Container Number" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.container_number" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Container Classification" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.container_classification" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Container ISO Code" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.container_iso_code" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Shippers Own Container Flag" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.shippers_own_container_flag" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Cargo ETA" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.cargo_eta" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Cargo Type" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.cargo_type" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Cargo Description" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.cargo_description" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Final Port of Discharge" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.final_port_of_discharge" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="RSD Cert Number" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.rsd_cert_number" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="RSD Cert Date" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.rsd_cert_date" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Number of Packages" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.number_of_packages" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Package Type" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.package_type" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Weight of Consignment" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.weight_of_consignment" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Weight of Dangerous Substance" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.weight_of_dangerous_substance" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
			
			<tr>
				<td><g:Fieldlabel text="Total No of Cylinders in Vessel" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.toal_no_of_cylinders_in_vessel" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox"/> 
				</td>
			
				<td><g:Fieldlabel text="Total Quantity of cylinders in Vesel" isRequired="false" /></td>
				<td width="350">
					<s:textfield name="bean.toal_qty_of_cylinders_in_vesel" size="30" maxlength="30" readonly="true"  cssClass="readOnlyTextBox" /> 
				</td>
			</tr>
		
			
			<!-- R1 End -->
			
		</table>
		<br>
	</s:form>
	
	
		
	<table width="100%">
		<tr>
			<td align="right">	          
				<g:QuickLink text="Back to PCS IFTDGN Consignments Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
	
	<jsp:include page="/jsp/common/footer.jsp"  />
</body>
</html>