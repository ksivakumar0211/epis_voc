<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
   "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<script src="<%=request.getContextPath()%>/js/lookup.js"></script>
<script src="<%=request.getContextPath()%>/js/common.js"></script>
<%
	String v_them = "";
	model.util.SessionInfo sesInfo = controller.util.ControllerUtil.getSessionInfo(request);
	model.systemAdministration.master.user.UserEBean usrInfo =sesInfo.getUserInfo();
	
	v_them=usrInfo.getTheme();
	
	if(v_them==null || v_them.length()<=0)
		v_them="them_1";
%>

<link href="<%=request.getContextPath()%>/css/<%=v_them%>/common.css"
	rel="stylesheet" type="text/css">
<link href="<%=request.getContextPath()%>/css/basic.css"
	rel="stylesheet" type="text/css">	
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
	</head>
	<body>		
		
		<s:form action="AdvanceLevyChargeAction" enctype="multipart/form-data" method="POST">
			<br>
			<table>			
				<!-- This Hidden field is essentially required for Page Control Only -->
				<s:hidden name="advanceLevyChargeViewEBean.decissionVariable" />
				
				<!-- R1 Start -->
				<tr>
					<td>
						<div id='magicDiv_stevedoreOrShore_div_N1' style='display:none'>
							<g:Fieldlabel text="Stevedore Royalty (INR)"  />
						</div>
						<div id='magicDiv_stevedoreOrShore_div_S1' style='display:none'>
							<g:Fieldlabel text="Shore Royalty (INR)" />
						</div>
					</td>
						
					<td>
						<div id='magicDiv_stevedoreOrShore_div_N2' style='display:none'>
							<s:fielderror fieldName="advanceLevyChargeViewEBean.rate_amt_stv" /> 
							<s:textfield name="advanceLevyChargeViewEBean.rate_amt_stv" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						</div>						
						<div id='magicDiv_stevedoreOrShore_div_S2' style='display:none'>
							<s:fielderror fieldName="advanceLevyChargeViewEBean.rate_amt_shr" /> 
							<s:textfield name="advanceLevyChargeViewEBean.rate_amt_shr" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						</div>
					</td>		
					<td><g:Fieldlabel text="&nbsp;PMT" /></td>	
				</tr>
				<!-- R1 End -->
				
				<!-- R2 Start -->
				<tr>
					<td>
						<div id='magicDiv_stevedoreOrShore_div_N3' style='display:none'>
							<g:Fieldlabel text="Stevedore Pension Fund (INR)" />
						</div>
						<div id='magicDiv_stevedoreOrShore_div_S3' style='display:none'>
							<g:Fieldlabel text="Shore Pension Fund (INR)" />
						</div>
					</td>
					<td>
						<div id='magicDiv_stevedoreOrShore_div_N4' style='display:none'>
							<s:fielderror fieldName="advanceLevyChargeViewEBean.pension_amt_stv" /> 
							<s:textfield name="advanceLevyChargeViewEBean.pension_amt_stv" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						</div>						
						<div id='magicDiv_stevedoreOrShore_div_S4' style='display:none'>
							<s:fielderror fieldName="advanceLevyChargeViewEBean.pension_amt_shr" /> 
							<s:textfield name="advanceLevyChargeViewEBean.pension_amt_shr" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						</div>
					</td>		
					<td><g:Fieldlabel text="&nbsp;PMT" /></td>	
				</tr>
				<!-- R2 End -->
				
				<!-- R3 Start -->
				<tr>
					<td>
						<div id='magicDiv_stevedoreOrShore_div_N5' style='display:none'>
							<g:Fieldlabel text="Stevedore Time Rate (INR)" />
						</div>
						<div id='magicDiv_stevedoreOrShore_div_S5' style='display:none'>
							<g:Fieldlabel text="Shore Time Rate (INR)" />
						</div>
					</td>
					<td>
						<div id='magicDiv_stevedoreOrShore_div_N6' style='display:none'>
							<s:fielderror fieldName="advanceLevyChargeViewEBean.time_rate_stv" /> 
							<s:textfield name="advanceLevyChargeViewEBean.time_rate_stv" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						</div>						
						<div id='magicDiv_stevedoreOrShore_div_S6' style='display:none'>
							<s:fielderror fieldName="advanceLevyChargeViewEBean.time_rate_shr" /> 
							<s:textfield name="advanceLevyChargeViewEBean.time_rate_shr" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						</div>
					</td>			
					<td><g:Fieldlabel text="&nbsp;PMT" /></td>
				</tr>
				<!-- R3 End -->
				
				<tr>
					<td>						
					</td>
				</tr>
				
				<tr>
					<td>						
					</td>
				</tr>
				
				<tr>
					<td colspan="3" align="right">
						<input type="button" name="Close" alt="Close this Window" value="Close" onclick="closeLookUp();">
					</td>
				</tr>
			</table>
			
		</s:form>
		
	</body>
	
	<script>		
		magicDiv("advanceLevyChargeViewEBean.decissionVariable",false,"Z","stevedoreOrShore_div");	
	
		function closeLookUp()
		{
			parent.lookupClose();
			return;
		}
	</script>
</html>