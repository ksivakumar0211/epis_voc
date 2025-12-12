CREATE OR REPLACE FUNCTION "RO_RAIL_END_ACT_CARGO_QTY_FN" (
p_asst_bill_no 		 varchar2
)
return number IS
l_val									 number:=0;
BEGIN
	select nvl(sum(b.CHARGEABLE_WT),0) into l_val
	from RO_TH_IN_RAIL_RECEIPT a,RO_TD_IN_RR_WAGONS b,RO_T_RR_WAGON_RECV c,
	RO_TH_RAKE_GENERATION d,RO_T_RAIL_CHARGE_ASS e
	where a.RR_NO = b.RR_NO
	and a.SRL_NO = b.SRL_NO
	and a.RR_NO = c.RR_NO
	--and a.RR_DT = c.RR_DT
	and c.RAKE_NO = d.RAKE_NO
	and d.ASST_BILL_NO = e.ASST_BILL_NO
	and d.ASST_BILL_NO = p_asst_bill_no;

return (l_val);
END EPISVOC.RO_RAIL_END_ACT_CARGO_QTY_FN; 
/

