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
	<s:hidden name="__report" value="reports\portOperation\Log_sheet_Entrys_For_Vessel\LogSheetEntrysForVessel.rptdesign" />

	<table width="30%">
			<tr>
				<td><g:Fieldlabel text="Vessel No" isRequired="true" /></td>
				<td>
					<ul class="errorMessage" id="vessel_number" style="display:none;">
                       	<li><span>Vessel Number is required.</span></li>
        			</ul>
					<s:textfield name="vessel_number" size="15"  readonly="true" cssClass="readOnlyTextBox" 
															onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()"/>
					
					<s:hidden name="P_VCN" />
					<s:hidden name="vessel_name" />
					
					<g:Lookup 
						lookupID="lookUp_VCN"
						fieldNames="vessel_number,vessel_name,vcn"
						columnNames="Vessel No,Vessel Name"
						textFieldNames="vessel_number,vessel_name,P_VCN"
						actionName="ManEntryReqcacAction.action" 
						task="lookUpVCN" 
						lookupTitle="Vessel"
						height="300"
						width="400"
					/>
				</td>
			</tr>
		
		</table>
		<table width="30%">
			<tr>
						<td align=center colspan="5">
							<!-- input type="submit"  value="Report" onclick="return validate();"-->
							<s:submit type="submit" value="Report"  onclick="return validate();"/>
					</td>
			</tr>
		</table>	
		
</form>
	<jsp:include page="/jsp/common/footer.jsp"  />
	<script>
	
	function validate()
	{
		var vcn=document.getElementById('P_VCN').value;
		
		if(vcn=='')
		{
			document.getElementById('vessel_number').style.display="block";
			return false;
		}
		
		return true;
	}
	</script>
</body>

</html>