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
	<s:form action="VesselAssessmentDetailLevyAction"  method="POST">
	
		<s:hidden name="task" value="done" />
		<s:hidden name="pk" value="" />
		<s:hidden name="lpk" value="" />
		<s:hidden name="bean.voyagestatus" />			
		<s:hidden name="bean.bill_asst_no" />	
		<s:hidden name="bean.asst_sl_no"  />	
		<s:hidden name="bean.serv_req_amendment_no" />
		<s:hidden name="detailDODBean.bill_asst_no"  />	
		<s:hidden name="detailDODBean.asst_sl_no"  />
		<s:hidden name="detailDODBean.levy_sl_no"  />
	    <s:hidden name="detailDODBean.serv_req_amendment_no" />
		
		
		<div align="center" >
		<div align="left" style="width:99%;" id="tabberidx" class="tabber" > 
			<div class="tabbertab" style="height:320px;overflow:auto;" >
			<%
	    String set=(String)request.getSession().getAttribute("RESHOW");
       if(set.equals("_DISABLED"))
	    {
	  %>
				<H2>Vessel Assessment Detail</H2>
		
		<%
	    }
       else if(set.equals("_ENABLED"))
       {
		%>
		    
		       <H2>Vessel Re-Assessment Detail</H2>
		<%
		}
		%>
			
			<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
			<table>
			
		         <tr>
					<td> <g:Fieldlabel text="CFS No" isRequired="false" /></td>
					<td width="275">
						<s:fielderror fieldName="bean.serv_req_id" /> 
						<s:textfield name="bean.serv_req_id" size="20" readonly="true" cssClass="readOnlyTextBox"/> 
				    </td>
				    
				    <td> <g:Fieldlabel text="Service Details" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.service_desc" /> 
						<s:textfield name="bean.service_desc" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
						<s:hidden name="bean.service_cd"/>
						<s:hidden name="bean.servicekey"/>
						
				    </td>
																					
															
				</tr>
				<tr>
				
				<td width="125"> <g:Fieldlabel text="Port convenience" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.port_conv_flag" /> 
						<s:checkbox name="bean.port_conv_flag" disabled="true"  />
						<s:hidden name="bean.port_conv_flagDesc" />
				    </td>
				      <td> <g:Fieldlabel text="Rate Code/Rate Details/Rate" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.rate_Details" /> 
						<s:textfield name="bean.rate_cd" size="5" readonly="true" cssClass="readOnlyTextBox"/>
						<s:textfield name="bean.rate_Details" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
						<s:textfield name="bean.rate" size="10" readonly="true" cssClass="rightToLeftReadOnlyTextBox" />
						<!-- <div id="rs"><g:Fieldlabel text="(Rs)" /></div>
		                <div id="usd"><g:Fieldlabel text="(USD)" /></div>  -->
						
				    </td>
					
				</tr>
		</table>
		</div>
		<p>
				<!-- Berth Hire :Starts  -->
		<div id="BHC" style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
		<table>
			<tr>   
					    <td width="125"> <g:Fieldlabel text="Duration" isRequired="false" /></td>
						<td width="285">
							<s:fielderror fieldName="bean.berth_hire_hour" /> 
							<s:textfield name="bean.berth_hire_hour" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
							<g:Fieldlabel text="(Hour(s))" />
					    </td>
					     <td width="100"><div id="labeldiv"> <g:Fieldlabel text="Berth" isRequired="false" /></div></td>
						<td width="650"><div id="textdiv"> 
							<s:fielderror fieldName="bean.loc_cd_to" /> 
							<s:textfield name="bean.loc_cd_to" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
						</div>	
					    </td>
					    
			</tr> 
		</table>
		</div>
		<!-- Berth Hire :Ends  -->
		<!-- Pilotage :Starts  -->
		<div id="PLT" style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
		<table>
			<tr>   
						    <td width="125"> <g:Fieldlabel text="Cold Move" isRequired="false" /></td>
							<td width="1010">
								<s:fielderror fieldName="bean.coldmoveflag" /> 
								<s:checkbox name="bean.coldmoveflag" disabled="true"  />
						    </td>
						    
			</tr> 
		</table>
		</div>
		<!-- Pilotage :Ends  -->
		<!-- Port Dues :Starts  -->
		<div id="PDS" style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
		<table>
		<tr>   
					    <td id="firstTd" width="125"><div id="label"> <g:Fieldlabel text="Trip" isRequired="false" /> </div></td>
						<td id="secondTd" width="275"><div id="text" >
							<s:fielderror fieldName="bean.port_dues_trip" /> 
							<s:textfield name="bean.port_dues_trip" size="5" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
						</div>
					    </td>
					    
					    <td id="thirdTd" width="180"> <g:Fieldlabel text="Berth Type" isRequired="false" /></td>
						<td id="fourthTd" width="360">
							<s:fielderror fieldName="bean.berthtype" /> 
							<s:textfield name="bean.berthtype" size="20" readonly="true" cssClass="readOnlyTextBox" /> 
							
					    </td>
					      
					    
			</tr> 
		</table>
		</div>
		<!-- Port Dues :Ends  -->
		<p>
		<!-- Exemption Detail :Starts  -->
		<div id="exemp" style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
				<table>
						<tr>
						    <td width="125"> <g:Fieldlabel text="Exemption Detail" isRequired="false" /></td>
							<td width="1010">
								<s:fielderror fieldName="bean.exempdetail" /> 
								<s:textfield name="bean.exempdetail" size="100" readonly="true" cssClass="readOnlyTextBox" /> 
						    </td>
						</tr>
				</table>
		</div>
		<p>
		<!-- Exemption Detail :Ends  -->
		<div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>
		
		<table>		
				<tr>
				
				 <td> <g:Fieldlabel text="Basic Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.basic_amt" /> 
						<s:textfield name="bean.basic_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				  </tr>  
				  <tr>
				    <td>
					    <div id="pilotageshift" > <g:Fieldlabel text="Cold Move Charge" isRequired="false" /></div>
					    <div id="Berthhire" ><g:Fieldlabel text="Tanker Charges" isRequired="false" /></div>
					    <div id="Others" ><g:Fieldlabel text="Additional Charge" isRequired="false" /></div>
				   </td>
					<td>
						<s:fielderror fieldName="bean.levy_amt" /> 
						<s:textfield name="bean.levy_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
				 <tr>
				      <td> <g:Fieldlabel text="Dredging Levy Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.dredging_levy" /> 
						<s:textfield name="bean.dredging_levy" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr> 
				 <tr>
				      <td> <g:Fieldlabel text="Ousting Priority Charge" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.ousting_prio_chrg" /> 
						<s:textfield name="bean.ousting_prio_chrg" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
				 <tr>   
				      <td> 
					    <div id="Others" ><g:Fieldlabel text="Exemption Amount" isRequired="false" /></div> 
					    <div id="berthhire" ><g:Fieldlabel text="Less Wharf Crane Charge" isRequired="false" /></div> 
				    </td>
					<td>
						<s:fielderror fieldName="bean.exmp_amt" /> 
						<s:textfield name="bean.exmp_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				 </tr> 
				 <tr>
				      <td> <g:Fieldlabel text="Cancellation Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.cancel_amt" /> 
						<s:textfield name="bean.cancel_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
			  	  <tr>   
				      <td> <g:Fieldlabel text="Bill Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.bill_amt" /> 
						<s:textfield name="bean.bill_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
											
				</tr> 
				<tr>   
				    <td><div id="label1" > <g:Fieldlabel text="Trade Notice Exemption Amount/Code" isRequired="false" /></div> </td>
					<td><div id="text1" >
						<s:fielderror fieldName="bean.trade_notice_exmp_amt" /> 
						<s:textfield name="bean.trade_notice_exmp_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
						<s:textfield name="bean.trade_notice_exmp_cd" size="10" readonly="true" cssClass="readOnlyTextBox" />
						<s:hidden name="bean.exmpRate" />
						<s:hidden name="bean.exmpDetail" />
					</div>							
				    </td>
				</tr>
				<tr>
				    <td> <g:Fieldlabel text="Service Tax" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.service_tax" /> 
						<s:textfield name="bean.service_tax" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr> 
				<tr>
				    <td> <g:Fieldlabel text="Education Cess" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.edu_cess" /> 
						<s:textfield name="bean.edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
				<tr>
				    <td> <g:Fieldlabel text="H Education Cess" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.h_edu_cess" /> 
						<s:textfield name="bean.h_edu_cess" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr> 
				<tr>
				    <td> <g:Fieldlabel text="TDS" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.tds" /> 
						<s:textfield name="bean.tds" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
		    	<%
				    set=(String)request.getSession().getAttribute("RESHOW");
			       if(set.equals("_ENABLED"))
				    {
	            %>	
			   <tr>
				      <td> <g:Fieldlabel text="Paid Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.bill_paid_amt" /> 
						<s:textfield name="bean.bill_paid_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>    
				<tr>    
				      <td> <g:Fieldlabel text="Due Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.bill_due_amt" /> 
						<s:textfield name="bean.bill_due_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>   
				<%
				    }else 
				    	if(set.equals("_DISABLED"))
				    {
				%>
				<tr>   
				      <td> <g:Fieldlabel text="Total" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.gross_amt" /> 
						<s:textfield name="bean.gross_amt" size="20" readonly="true" cssClass="rightToLeftReadOnlyTextBox" /> 
				    </td>
				</tr>
				
				<%    	
				    }
				%>
		 </table>
		 </div>
		 <br>
		 <div style='border-width: 1px; border-style: solid; border-color: #33CCFF;'>	
		 <table>	
				<tr>
				 <td> <g:Fieldlabel text="Service Booking Terms & Condition" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.terms_condt_details" /> 
						<s:textfield name="bean.terms_condt_details" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="bean.terms_condt_cd"/>
						
				    </td>
				
				      <td> <g:Fieldlabel text="Remarks" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="bean.dtl_remarks" /> 
						<s:textarea name="bean.dtl_remarks" cols="20" rows="3" readonly="true" cssClass="readOnlyTextBox" /> 
				    </td>
						   						 
						
				</tr>
			</table>	
			</div>		
	      
	      </div>
		<div class="tabbertab" style="height:320px;overflow:auto;" >
			
				<%
	    set=(String)request.getSession().getAttribute("RESHOW");
       if(set.equals("_DISABLED"))
	    {
	  %>
				<H2>Vessel Assessment Levy Detail</H2>
		
		<%
	    }
       else if(set.equals("_ENABLED"))
       {
		%>
		    
		      <H2>Vessel Re-Assessment Levy Detail</H2>
		<%
		}
		%>
			
			
			<table>
			 <tr>
			 <td>   <g:Fieldlabel text="Levy Details" isRequired="false" /></td>
					<td width="300">
						<s:fielderror fieldName="detailDODBean.levy_detail" /> 
						<s:textarea name="detailDODBean.levy_detail"  cols="20" rows="3" readonly="true" cssClass="readOnlyTextBox"/> 
						<s:hidden name="detailDODBean.levy_cd" />
				    </td>
				    
				    <td> <g:Fieldlabel text="Amount" isRequired="false" /></td>
					<td>
						<s:fielderror fieldName="detailDODBean.levy_amt" /> 
						<s:textfield name="detailDODBean.levy_amt" readonly="true" cssClass="rightToLeftReadOnlyTextBox"/> 
						
						
				    </td>
			 
			 </tr>
			</table> 
			
	<%
				    set=(String)request.getSession().getAttribute("RESHOW");
			       if(set.equals("_ENABLED"))
				    {
	 %>	
	    		
						 <%
					String value =(String)request.getSession().getAttribute("_OK_ENABLED_DISABLED");
					if(value==null || value.equals("disable"))
					{
						//dont showing ok Button// disabled
					}
					else
					if(value.equals("enable"))
					{
					%>
						
							<table width="100%">
										 <tr>
										 	<td align="right">
										 		<g:MultiEntryButton task="okClickForLevy" buttonId="vessel.transaction.vesselReassessment.DOD.vesselReassessmentdetailTab.ok" buttonLabel="OK" gridID="LEVY_DOD_GRID" />
											</td>
										 </tr>
										 
							
						</table>
					<%
					}
				   %>	
						<g:Grid tableLabel="Vessel Re-Assessment Levy Details:"
								detailLinkAccessID="vessel.transaction.vesselReassessment.show.vesselReassessmentdetailLevyTab.grid.hyperlink"
						        fieldNames="levy_cd,levy_detail,levy_amt"
								columnNames="Levy Code,Levy Detail,Amount"
								columnLengths="10,10,10"
								hyperLinkdField="levy_cd" 
								primaryKeys="levy_sl_no,bill_asst_no,asst_sl_no"
								actionName="VesselAssessmentDetailLevyAction.action" 
								task="onGridClickLevy" 
								tableHeightInPx="200"
								gridID="LEVY_DOD_GRID"
								tableHeightInPx="160"
								
							/>
			
	 <%
	     }
	    else  if(set.equals("_DISABLED"))
	    {
	 %>	
			
			
				 <%
					String value =(String)request.getSession().getAttribute("_OK_ENABLED_DISABLED");
					if(value==null || value.equals("disable"))
					{
						//dont showing ok Button// disabled
					}
					else
					if(value.equals("enable"))
					{
					%>
						
							<table width="100%">
										 <tr>
										 	<td align="right">
										 		<g:MultiEntryButton task="okClickForLevy" buttonId="vessel.transaction.vesselassessment.DOD.vesselassessmentdetailTab.ok" buttonLabel="OK" gridID="LEVY_DOD_GRID" />
											</td>
										 </tr>
										 
							
						</table>
					<%
					}
				   %>	
						<g:Grid tableLabel="Vessel Assessment Levy Details:"
								detailLinkAccessID="vessel.transaction.vesselassessment.show.vesselassessmentdetailLevyTab.grid.hyperlink"
						        fieldNames="levy_cd,levy_detail,levy_amt"
								columnNames="Levy Code,Levy Detail,Amount"
								columnLengths="10,10,10"
								hyperLinkdField="levy_cd" 
								primaryKeys="levy_sl_no,bill_asst_no,asst_sl_no"
								actionName="VesselAssessmentDetailLevyAction.action" 
								task="onGridClickLevy" 
								tableHeightInPx="200"
								gridID="LEVY_DOD_GRID"
								tableHeightInPx="160"
								
							/>
			
	<%
	    }
	%>
			</div>
		
		</div>
	</div>
		
	
	<%
				    set=(String)request.getSession().getAttribute("RESHOW");
			       if(set.equals("_ENABLED"))
				    {
	 %>	
	<table width="100%">
	    	<tr align="right">
				<td align="right">
					<g:SubmitButton buttonId="vessel.transaction.vesselReassessmentdetail.done.edit.done" buttonLabel="Done" />
				</td>
			</tr>
		<tr align="right">
			<td align="right">	          
				<g:QuickLink  text="Back to Vessel Re-Assessment Show" 
			                 task="reshow" />	          
			</td>
		</tr>
	</table>
	<%
	    }
       else if(set.equals("_DISABLED"))
       {
	%>
		<table width="100%">
	    	<tr align="right">
				<td align="right">
					<g:SubmitButton buttonId="vessel.transaction.vesselassessmentdetail.done.edit.done" buttonLabel="Done" />
				</td>
			</tr>
		<tr align="right">
			<td align="right">	          
				<g:QuickLink  text="Back to Vessel Assessment Show" 
			                 task="show" />	          
			</td>
		</tr>
	</table>
		
		<%
       }
		%>
	
	</s:form>
		
	<jsp:include page="/jsp/common/footer.jsp" />
	<script>
	enableDivAccordService();
	//rateInrORUsd();
	showExempDetail();
	tradeExempAmtFieldEnable();

    levyamount();
    exemptiomamount();
    
    berthEnableDisable();
    
    function berthEnableDisable()
    {
    	var berth = document.forms[0].elements['bean.loc_cd_to'].value;
    	var label=document.getElementById("labeldiv");
		var textfield=document.getElementById("textdiv");	
		
		if(berth==null ||berth=="")
			{
				label.style.display='none';
				textfield.style.display='none';
			}
		else
			{
				label.style.display='inline-block';
				textfield.style.display='inline-block';
			}
		
    }

    function levyamount()
    {
    	var othersid=document.getElementById("Others");
		var pltshiftid=document.getElementById("pilotageshift");	
		var bhcid=document.getElementById("Berthhire");
    	
    	var service= document.forms[0].elements['bean.serv_req_id'].value;
		service=service.substring(11);
		 if(service=="BHC")
			{
				bhcid.style.display='inline-block';
				othersid.style.display='none';
				pltshiftid.style.display='none';
			}
		else 
			if(service==="PLT" || service=="SFT")		
			{
				bhcid.style.display='inline-block';
				othersid.style.display='none';
				pltshiftid.style.display='none';
		   }
		else
			{
				othersid.style.display='inline-block';
				bhcid.style.display='none';
				pltshiftid.style.display='none';
			}

    }

    function exemptiomamount()
    {
    	var othersid=document.getElementById("Others");
		var bhcid=document.getElementById("berthhire");
    	
    	var service= document.forms[0].elements['bean.serv_req_id'].value;
		service=service.substring(11);
		 if(service=="BHC")
			{
				bhcid.style.display='inline-block';
				othersid.style.display='none';
				
			}
		
		else
			{
				othersid.style.display='inline-block';
				bhcid.style.display='none';
				
			}

    }
	 
	function tradeExempAmtFieldEnable()
	{
		var val =document.forms[0].elements['bean.bill_amt'].value;
		var labelid=document.getElementById("label1");
		var textid=document.getElementById("text1");
		if(val==null || val=="")
			{
			   labelid.style.display='none';
			   textid.style.display='none';
			}
		else
			{
			   labelid.style.display='inline-block';
			   textid.style.display='inline-block';
            }
	}
	
	function showExempDetail()
	{
		var divId =document.getElementById("exemp");
		var exempAmt= document.forms[0].elements['bean.exmp_amt'].value;
		if(exempAmt==null ||exempAmt=="" || exempAmt =="0.00")
			{
			   divId.style.display='none';
			}
		else{
			   divId.style.display='inline-block';
		    }
		 
	}
	function enableDivAccordService()
	{
		var pdsid=document.getElementById("PDS");
		var pltid=document.getElementById("PLT");	
		var bhcid=document.getElementById("BHC");
		var service= document.forms[0].elements['bean.serv_req_id'].value;
		service=service.substring(11);
		
		if(service==null ||service=="")
			{
				pdsid.style.display='none';
				pltid.style.display='none';
				bhcid.style.display='none';
			}
			 else 
				 if(service=="PDS") 
					{
						
					    pdsid.style.display='inline-block';
						pltid.style.display='none';
						bhcid.style.display='none';
					    var val =document.forms[0].elements['bean.voyagestatus'].value;
						var labelid=document.getElementById("label");
						var textid=document.getElementById("text");
						if(val=="Coastal")
							{
							   labelid.style.display='inline-block';
							   textid.style.display='inline-block';  
							}
						else{
							   labelid.style.display='none';
							   textid.style.display='none';
							   var myTD1=document.getElementById('firstTd');
							   var myTD2=document.getElementById('secondTd');
							   myTD1.parentNode.removeChild(myTD1);
							   myTD2.parentNode.removeChild(myTD2);
							   var tdwidth1=125;
							   var tdwidth2=950;
							   document.getElementById("thirdTd").setAttribute('width', tdwidth1);
							   document.getElementById("fourthTd").setAttribute('width', tdwidth2);
						    }
						
				    }
				else 
					if(service=="PLT")
					{
						pdsid.style.display='none';
						pltid.style.display='inline-block';
						bhcid.style.display='none';
					}
					else 
						if(service=="BHC")
						{
							pdsid.style.display='none';
							pltid.style.display='none';
							bhcid.style.display='inline-block';
						}
						else{
								pdsid.style.display='none';
								pltid.style.display='none';
								bhcid.style.display='none';
							
						    }
	}
/*	function rateInrORUsd()
	{
		var status= document.forms[0].elements['bean.voyagestatus'].value;
		var id1=document.getElementById("rs");
		var id2=document.getElementById("usd");	
		if(status=="Foreign")
			{
			  id2.style.display='inline-block';
			  id1.style.display='none';
			}
		else if(status=="Coastal")
			{
			  id1.style.display='inline-block';
			  id2.style.display='none';
			}
		else
			{
			  id1.style.display='inline-block';
			  id2.style.display='none';
			}
		
	}*/
	
	</script>
</body>
</html>