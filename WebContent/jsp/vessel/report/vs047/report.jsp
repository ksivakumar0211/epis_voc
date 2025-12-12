<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@taglib uri="/struts-tags" prefix="s"%>
<%@taglib uri="/WEB-INF/tlds/gentaglib.tld" prefix="g"%>

<%@page import="controller.util.ControllerUtil"%>
<%@page import="model.util.SessionInfo"%>

<%
SessionInfo sesInfo = ControllerUtil.getSessionInfo(request);
String zoneFiltr=sesInfo.getUserInfo().getSelectedZoneID();
%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<jsp:include page="/jsp/common/header.jsp" />

	<g:PopupMessage height="100" width="40" top="70" left="140" />

	<form action="<%=request.getContextPath()%>/jsp/common/reportIndex.jsp" method="POST">

		<s:hidden name="__report" value="reports\vessel\vs047\rpt_VS047.rptdesign" />
		
		<%-- <s:hidden name="vesselName" />  --%>
		
		
<!-- 		<div align="center"> -->
<!-- 			<div align="left" style="width: 100%;" id="tabberidx" class="tabber"> -->
<!-- 				<div class="tabbertab" style="height: 150px; overflow: auto;"> -->
<!-- 					<H2>Performance Information Statement 'A'</H2> -->
    
            <div style='border-width: 1px; border-style: dotted; border-color: #33CCFF;width:99%;'>
             <p>
            <table>
            <tr>
                       <td>
                                 <input type="radio" name="dtradio" id="dtradio" value="date"  onclick="disableEnable();" checked="checked"  /> 
                       </td><td><g:Fieldlabel text=" " isRequired="false" />
           
                       <td>
                             <div  id ="date" style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:55px;background-color: #F5FBFB;'>
									<table cellpadding="2" cellspacing="2">
									
										<tr>
										  
												<td width="140"><g:Fieldlabel text="From Date" isRequired="true" /></td>
												<td width="400">
													<ul class="errorMessage" id="frmDate" style="display: none;">
														<li><span>From Date is required.</span></li>
													</ul> 
													
													<s:textfield name="p_from_date" readonly="true" size="15"
														         cssClass="readOnlyTextBox" />					 
													<input type=button class=calB 
													onclick="g_Calendar.show(event,'p_from_date',false,'dd-mm-yyyy')">
												</td>
												
												<td width="140"><g:Fieldlabel text="To Date" isRequired="true" /></td>
												<td width="328">
													<ul class="errorMessage" id="toDate" style="display: none;">
														<li><span>To Date is required.</span></li>
													</ul> 
													<ul class="errorMessage" id="frmDateValue" style="display:none;">
									                   <li><span>To Date should be greater than From Date.</span></li>
									       		    </ul>
									       		  
													<s:textfield name="p_to_date" readonly="true" size="15"
														         cssClass="readOnlyTextBox" />					 
													<input type=button class=calB 
													onclick="g_Calendar.show(event,'p_to_date',false,'dd-mm-yyyy')">
													<input type="hidden" name="p_zone" value="<%=zoneFiltr%>"  />
												</td>
																		
										</tr>
								
										
						        </table>
						    </div>
				</td>
						
			</tr>			
		</table>				
		<p>		
		<table>
		 <tr> 
		  <td><input name="dtradio" id="dtradio" type="radio" value="vessel" onclick="disableEnable();"/> </td><td><g:Fieldlabel text=" " isRequired="false" />
		  <td>
		 <div id ="vessellookup" style='border-width: 1px; border-style: solid; overflow:auto; border-color: #33CCFF;width:99%;height:55px;background-color: #F5FBFB;'>
						<table>			
						               <tr>
											<td width="140"><g:Fieldlabel text="Vessel No" isRequired="true" />
											</td>
											<td width="400">
												<ul class="errorMessage" id="vesselNoMessage"
													style="display: none;">
													<li><span>Vessel No is required.</span>
													</li>
												</ul> 
												<s:textfield name="vesselNo" size="15" readonly="true" cssClass="readOnlyTextBox" />
												
												<g:Lookup 
														lookupID="lookupVslNo"
														fieldNames="vessel_no,vessel_name"
														columnNames="Vessel No,Vessel Name"
														textFieldNames="vesselNo,vesselName"
														actionName="PerformanceInformationStatementAction.action" 
														task="lookupVesselNo" 
														lookupTitle="Vessel No"
														height="350"
														width="500"
																							     
												/>
											</td>
											
											<td width="140"><g:Fieldlabel text="Vessel Name" isRequired="false" />
											</td >
											<td width="330">
												<s:textfield name="vesselName" size="35" readonly="true" cssClass="readOnlyTextBox" 
												onMouseover="showTextToolTip(this.value, 120)" onMouseout="hideTextToolTip()" />
											</td>
									  </tr>
						</table>
		</div>
		</td>
		</tr>
		</table>
		<p>	
		</div>			
		<table align="center" cellpadding="2" cellspacing="2">				
						<tr>
							<td></td>
						</tr>
						<tr  >
							<td colspan="4"><input type="submit" value="Report" onclick="return validate();"> 
									
							</td>
						</tr>
		</table>

	</form>
	<jsp:include page="/jsp/common/footer.jsp" />
</body>

<script>
    disableEnable();
    function disableEnable()
    {
       	dateCheck = document.getElementsByName('dtradio')[0].checked;
       	//alert(dateCheck);
    	
    	if(dateCheck==true)
    		{
    		 document.getElementById('vesselNo').value ="All";
    		 document.getElementById('vesselName').value ="All";
   		     document.getElementById("vessellookup").style.pointerEvents = "none";
   		     document.getElementById("date").style.pointerEvents = "visible";
   		     
   	  		     
    		}
    	else if (dateCheck==false)
    		{
    		 document.getElementById('vesselNo').value ="All";
    		 document.getElementById('vesselName').value ="All";
  		     document.getElementById("vessellookup").style.pointerEvents = "visible";
  		     document.getElementById("date").style.pointerEvents = "none";
  		     document.getElementById('p_from_date').value="";
		 	 document.getElementById('p_to_date').value="";
		 	 document.getElementById('frmDate').style.display = "none";
		 	 document.getElementById('toDate').style.display = "none";
  		   		     
    		}
    	
    }
    
	function validate() 
	{
		var vesselNo = document.getElementById('vesselNo').value;
		var frm_dt = document.getElementById('p_from_date').value;
		var to_dt = document.getElementById('p_to_date').value;
		dateCheck = document.getElementsByName('dtradio')[0].checked;
		
		
		   if(dateCheck==false)
			    {
					document.getElementById('frmDate').style.display = "none";
					document.getElementById('toDate').style.display = "none"; 
					return true;
				}
			else if(dateCheck==true){
				
				   if(frm_dt==''){document.getElementById('frmDate').style.display = "block"; }
				   else {document.getElementById('frmDate').style.display = "none";return true;}
				   
				   if(to_dt==''){document.getElementById('toDate').style.display = "block";}
				   else {document.getElementById('toDate').style.display = "none";return true;}
					
				}
		   return false;	
	}
</script>
</html>
