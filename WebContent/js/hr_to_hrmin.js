function hourmin_fn(p_hour)
{
if(p_hour==null || p_hour==0 ||p_hour==""){return "";}
else
{	var1 = Math.floor(p_hour);

var2 =  Math.floor((p_hour*60)%60);

if (var1 <= 9)
{
var1 = "0"+var1;
}

if (var2 <= 9)
{
var2 = "0"+var2;
}

return var1+":"+var2;
}

}