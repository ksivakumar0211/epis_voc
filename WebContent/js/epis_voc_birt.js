function convertNumberToWords(junkVal) {
	junkVal=Math.floor(junkVal);
	var obStr=new String(junkVal);
	numReversed=obStr.split("");
	actnumber=numReversed.reverse();

	if(Number(junkVal) >=0){
		//do nothing
	}
	else{
		return '';
	}
	if(Number(junkVal)==0){
		return 'Zero';
	}
	if(actnumber.length>9){
		return '';
	}

	var iWords=["Zero", " One", " Two", " Three", " Four", " Five", " Six", " Seven", " Eight", " Nine"];
	var ePlace=['Ten', ' Eleven', ' Twelve', ' Thirteen', ' Fourteen', ' Fifteen', ' Sixteen', ' Seventeen', ' Eighteen', ' Nineteen'];
	var tensPlace=['dummy', ' Ten', ' Twenty', ' Thirty', ' Forty', ' Fifty', ' Sixty', ' Seventy', ' Eighty', ' Ninety' ];

	var iWordsLength=numReversed.length;
	var totalWords="";
	var inWords=new Array();
	var finalWord="";
	j=0;
	for(i=0; i<iWordsLength; i++){
		switch(i)
		{
		case 0:
			if(actnumber[i]==0 || actnumber[i+1]==1 ) {
				inWords[j]='';
			}
			else {
				inWords[j]=iWords[actnumber[i]];
			}
			inWords[j]=inWords[j]+'';
			break;
		case 1:
			tens_complication();
			break;
		case 2:
			if(actnumber[i]==0) {
				inWords[j]='';
			}
			else if(actnumber[i-1]!=0 && actnumber[i-2]!=0) {
				inWords[j]=iWords[actnumber[i]]+' Hundred and';
			}
			else {
				inWords[j]=iWords[actnumber[i]]+' Hundred';
			}
			break;
		case 3:
			if(actnumber[i]==0 || actnumber[i+1]==1) {
				inWords[j]='';
			}
			else {
				inWords[j]=iWords[actnumber[i]];
			}
			if(actnumber[i+1] != 0 || actnumber[i] > 0){
				inWords[j]=inWords[j]+" Thousand";
			}
			break;
		case 4:
			tens_complication();
			break;
		case 5:
			if(actnumber[i]==0 || actnumber[i+1]==1) {
				inWords[j]='';
			}
			else {
				inWords[j]=iWords[actnumber[i]];
			}
			if(actnumber[i+1] != 0 || actnumber[i] > 0){
				inWords[j]=inWords[j]+" Lakh";
			}
			break;
		case 6:
			tens_complication();
			break;
		case 7:
			if(actnumber[i]==0 || actnumber[i+1]==1 ){
				inWords[j]='';
			}
			else {
				inWords[j]=iWords[actnumber[i]];
			}
			inWords[j]=inWords[j]+" Crore";
			break;
		case 8:
			tens_complication();
			break;
		default:
			break;
		}
		j++;
	}

	function tens_complication() {
		if(actnumber[i]==0) {
			inWords[j]='';
		}
		else if(actnumber[i]==1) {
			inWords[j]=' '+ePlace[actnumber[i-1]];
		}
		else {
			inWords[j]=' '+tensPlace[actnumber[i]];
		}
	}
	inWords.reverse();
	for(i=0; i<inWords.length; i++) {
		finalWord+=inWords[i];
	}
	return finalWord;;
}

function convertRupeesPaise(num){
	var str = new String(num).split('.');
	var rtn = 'Rupees ' + convertNumberToWords(str[0]);
	if(str.length==2)rtn += ' And ' +  convertNumberToWords(str[1]) + ' Paise';
	rtn += ' Only';
	return rtn;
}

function convertFinYr(param)
{
	var dt = param;
	var month = (dt).charAt(5) == "-"?dt.split("-")[1]:dt.split("/")[1];
	var yr = (dt).charAt(5) == "-"?dt.split("-")[2]:dt.split("/")[2];
	
	var fiscalYr = '';
	
	if (parseInt(month,10) > 3) {
	 var nextYr1 = (parseInt(yr) + 1).toString();
	 fiscalYr = yr+ "-" + nextYr1.charAt(2) + nextYr1.charAt(3);
	 }
	 else {
	 var nextYr2 = yr;
	 fiscalYr = (parseInt(yr) - 1).toString() + "-" + nextYr2.charAt(2) + nextYr2.charAt(3);
	 }
	
	return fiscalYr;
	
}


function getPrevFinYr(param)
{
	
	var dt = param;
	var month = (dt).charAt(5) == "-"?dt.split("-")[1]:dt.split("/")[1];
	var yr = (dt).charAt(5) == "-"?dt.split("-")[2]:dt.split("/")[2];
	
	var fiscalYr = '';
	
	if (parseInt(month,10) > 3) {
	 var nextYr1 = (parseInt(yr)).toString();
	 fiscalYr = yr-1+ "-" + nextYr1.charAt(2) + nextYr1.charAt(3);
	 }
	 else {
	 var nextYr2 = (parseInt(yr)-1).toString();
	 fiscalYr = (parseInt(yr) - 2).toString() + "-" + nextYr2.charAt(2) + nextYr2.charAt(3);
	 }
	
	return fiscalYr;
	
}

function convertFinYrFull(param)
{
	var dt = param;
	var month = (dt).charAt(5) == "-"?dt.split("-")[1]:dt.split("/")[1];
	var yr = (dt).charAt(5) == "-"?dt.split("-")[2]:dt.split("/")[2];
	
	var fiscalYr = '';
	
	if (parseInt(month,10) > 3) {
	 var nextYr1 = (parseInt(yr) + 1).toString();
	 fiscalYr = yr+ "-" + nextYr1;
	 }
	 else {
	 var nextYr2 = yr;
	 fiscalYr = (parseInt(yr) - 1).toString() + "-" + nextYr2;
	 }
	
	return fiscalYr;
	
}

function getPrevFinYrFull(param)
{
	
	var dt = param;
	var month = (dt).charAt(5) == "-"?dt.split("-")[1]:dt.split("/")[1];
	var yr = (dt).charAt(5) == "-"?dt.split("-")[2]:dt.split("/")[2];
	
	var fiscalYr = '';
	
	if (parseInt(month,10) > 3) {
	 var nextYr1 = (parseInt(yr)).toString();
	 fiscalYr = yr-1+ "-" + nextYr1;
	 }
	 else {
	 var nextYr2 = (parseInt(yr)-1).toString();
	 fiscalYr = (parseInt(yr) - 2).toString() + "-" + nextYr2;
	 }
	
	return fiscalYr;
	
}

function getMonthDesc(param)
{
	
	var dt = param;
	var month = (dt).charAt(5) == "-"?dt.split("-")[1]:dt.split("/")[1];
	//var yr = (dt).charAt(5) == "-"?dt.split("-")[2]:dt.split("/")[2];
	
	var fiscalYr = '';
	
	if (month == "01") 
		fiscalYr = "January";
	else if (month == "02") 
		fiscalYr = "February";
	else if (month == "03") 
		fiscalYr = "March";
	else if (month == "04")
		fiscalYr = "April";
	else if (month == "05") 
		fiscalYr = "May";
	else if (month == "06") 
		fiscalYr = "June";
	else if (month == "07") 
		fiscalYr = "July";
	else if (month == "08") 
		fiscalYr = "August";
	else if (month == "09")
		fiscalYr = "September";
	else if (month == "10") 
		fiscalYr = "October";
	else if (month == "11") 
		fiscalYr = "November";
	else if (month == "12") 
		fiscalYr = "December";
	return fiscalYr;
	
}

function getPreviousMonthDesc(param)
{
	
	var dt = param;
	var currentMonth = (dt).charAt(5) == "-"?dt.split("-")[1]:dt.split("/")[1];
	//var yr = (dt).charAt(5) == "-"?dt.split("-")[2]:dt.split("/")[2];
	var month="";
	if(currentMonth=="01")
	{
		month="12";
	}
	else
	{
		month=parseInt(currentMonth)-1;
	}
	if(month.length==1)
	{
		month="0"+month;
	}
	
	var fiscalYr = '';
	
	if (month == "01") 
		fiscalYr = "January";
	else if (month == "02") 
		fiscalYr = "February";
	else if (month == "03") 
		fiscalYr = "March";
	else if (month == "04")
		fiscalYr = "April";
	else if (month == "05") 
		fiscalYr = "May";
	else if (month == "06") 
		fiscalYr = "June";
	else if (month == "07") 
		fiscalYr = "July";
	else if (month == "08") 
		fiscalYr = "August";
	else if (month == "09")
		fiscalYr = "September";
	else if (month == "10") 
		fiscalYr = "October";
	else if (month == "11") 
		fiscalYr = "November";
	else if (month == "12") 
		fiscalYr = "December";
	return fiscalYr;
	
}


function getTwoPreviousMonthDesc(param)
{
	
	var dt = param;
	var currentMonth = (dt).charAt(5) == "-"?dt.split("-")[1]:dt.split("/")[1];
	//var yr = (dt).charAt(5) == "-"?dt.split("-")[2]:dt.split("/")[2];
	var month="";
	if(currentMonth=="02")
	{
		month="12";
	}
	
	else if(currentMonth=="01")
	{
		month="11";
	}
	
	else
	{
		month=parseInt(currentMonth)-2;
	}
	if(month.length==1)
	{
		month="0"+month;
	}
	
	var fiscalYr = '';
	
	if (month == "01") 
		fiscalYr = "January";
	else if (month == "02") 
		fiscalYr = "February";
	else if (month == "03") 
		fiscalYr = "March";
	else if (month == "04")
		fiscalYr = "April";
	else if (month == "05") 
		fiscalYr = "May";
	else if (month == "06") 
		fiscalYr = "June";
	else if (month == "07") 
		fiscalYr = "July";
	else if (month == "08") 
		fiscalYr = "August";
	else if (month == "09")
		fiscalYr = "September";
	else if (month == "10") 
		fiscalYr = "October";
	else if (month == "11") 
		fiscalYr = "November";
	else if (month == "12") 
		fiscalYr = "December";
	return fiscalYr;
	
}









