CREATE OR REPLACE PROCEDURE "RPT_VS043_PROC" (
P_RECORDSET             OUT         SYS_REFCURSOR,
p_from_date             IN          varchar2    default  null,
p_to_date               IN          varchar2    default  null,
p_zone_id                IN          varchar2    default  null
)
is
begin

-- Priyanka commented as per instruction of suvashis da @ 12.08.2013 : starts --

--  OPEN P_RECORDSET FOR
--   select * from RPT_VS043_TEMP
--    where to_date(BILL_DATE,'dd/mm/rrrr') between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
-- end;

-- Priyanka commented as per instruction of suvashis da @ 12.08.2013 : ends --

-- Priyanka added as per instruction of suvashis da @ 12.08.2013 : starts --

OPEN P_RECORDSET FOR
select x.VESSEL_NO, initcap(x.VS_NAME) VS_NAME, initcap(x.AGENT_CODE) AGENT_CODE, x.CANCEL_FLAG,x.ANC_DATE,
x.BERTH_DATE,x.VAC_DATE, x.SAIL_DATE, x.CFS_NO, x.CFS_DATE, SUM(x.CFS_AMT) CFS_AMT,
(select to_char(min(ginv.TRANSACTION_DT),'dd/mm/rrrr') from GN_TH_INVOICE ginv where ginv.VESSEL_NO = VESSEL_NO
and ginv.AGENT_CUSTOMER_NAME = AGENT_CODE and substr(ginv.REF_ENDORSEMENT_NO,-3) =
 DECODE(substr(CFS_NO,-3),'PDS','PDE','PLT','PLE','BHC','BHE','ANC','ANE','LGT','LGE','PLO','POE','TUG','TGE','WTS','WTE','MSC','MSE')
) ENDR_DATE,
(select sum(ginv.REF_ACTUAL_TOT_AMT) from GN_TH_INVOICE ginv where ginv.VESSEL_NO = VESSEL_NO
and ginv.AGENT_CUSTOMER_NAME = AGENT_CODE and substr(ginv.REF_ENDORSEMENT_NO,-3) =
 DECODE(substr(CFS_NO,-3),'PDS','PDE','PLT','PLE','BHC','BHE','ANC','ANE','LGT','LGE','PLO','POE','TUG','TGE','WTS','WTE','MSC','MSE')
) ENDR_AMT,
(select min(ginv.BILL_NO) from GN_TH_INVOICE ginv where ginv.VESSEL_NO = VESSEL_NO
and ginv.AGENT_CUSTOMER_NAME = AGENT_CODE and substr(ginv.REF_ENDORSEMENT_NO,-3) =
 DECODE(substr(CFS_NO,-3),'PDS','PDE','PLT','PLE','BHC','BHE','ANC','ANE','LGT','LGE','PLO','POE','TUG','TGE','WTS','WTE','MSC','MSE')
) BILL_NO,
(select to_char(min(bill.BILL_DT),'dd/mm/rrrr') from GN_TH_INVOICE ginv, GN_TH_BILL bill where  bill.BILL_NO = ginv.BILL_NO
and ginv.VESSEL_NO = x.VESSEL_NO
and ginv.AGENT_CUSTOMER_NAME = x.AGENT_CODE and substr(ginv.REF_ENDORSEMENT_NO,-3) =
 DECODE(substr(CFS_NO,-3),'PDS','PDE','PLT','PLE','BHC','BHE','ANC','ANE','LGT','LGE','PLO','POE','TUG','TGE','WTS','WTE','MSC','MSE')
) BILL_DATE,
(select sum(ginv.REF_ACTUAL_TOT_AMT) from GN_TH_INVOICE ginv where ginv.VESSEL_NO = VESSEL_NO
and ginv.AGENT_CUSTOMER_NAME = AGENT_CODE and substr(ginv.REF_ENDORSEMENT_NO,-3) =
 DECODE(substr(CFS_NO,-3),'PDS','PDE','PLT','PLE','BHC','BHE','ANC','ANE','LGT','LGE','PLO','POE','TUG','TGE','WTS','WTE','MSC','MSE')
) BILL_AMT,
(select min(ginv.REF_REFUND_NO) from GN_TH_INVOICE ginv where ginv.VESSEL_NO = VESSEL_NO
and ginv.AGENT_CUSTOMER_NAME = AGENT_CODE and substr(ginv.REF_ENDORSEMENT_NO,-3) =
 DECODE(substr(CFS_NO,-3),'PDS','PDE','PLT','PLE','BHC','BHE','ANC','ANE','LGT','LGE','PLO','POE','TUG','TGE','WTS','WTE','MSC','MSE')
) REFUND,
(select to_char(min(ginv.REF_REFUND_DATE),'dd/mm/rrrr') from GN_TH_INVOICE ginv where ginv.VESSEL_NO = VESSEL_NO
and ginv.AGENT_CUSTOMER_NAME = AGENT_CODE and substr(ginv.REF_ENDORSEMENT_NO,-3) =
 DECODE(substr(CFS_NO,-3),'PDS','PDE','PLT','PLE','BHC','BHE','ANC','ANE','LGT','LGE','PLO','POE','TUG','TGE','WTS','WTE','MSC','MSE')
) REFUND_DATE,
(select sum(ginv.REF_REFUND_TOT_AMT) from GN_TH_INVOICE ginv where ginv.VESSEL_NO = VESSEL_NO
and ginv.AGENT_CUSTOMER_NAME = AGENT_CODE and substr(ginv.REF_ENDORSEMENT_NO,-3) =
 DECODE(substr(CFS_NO,-3),'PDS','PDE','PLT','PLE','BHC','BHE','ANC','ANE','LGT','LGE','PLO','POE','TUG','TGE','WTS','WTE','MSC','MSE')
 and ginv.REF_REFUND_NO is not null
) REFUND_AMT
FROM
(
select
  vw.VESSEL_NO  ,
  vw.VESSEL_NAME    VS_NAME     ,
  vw.AGENT_NAME  AGENT_CODE   ,
  (select decode(nu.CANCEL_FLAG,'Y','Y','N') from VS_T_VESSEL_NUMBER nu where nu.VESSEL_NO = vw.VESSEL_NO)  CANCEL_FLAG  ,
  to_char(vw.ANC_DIRECT_BERTH_DT,'dd/mm/rrrr')  ANC_DATE     ,
  to_char(vw.BERTHING_DATE,'dd-mm-rrrr')  BERTH_DATE   ,
  (select to_char(act.ACTUAL_TIME_OUT,'dd/mm/rrrr') from vs_td_berth_actual act where act.VESSEL_NO = vw.VESSEL_NO and act.MOVEMENT_TYPE = 'O'  ) VAC_DATE,
  to_char(vw.SAILED_DT,'dd-mm-rrrr')  SAIL_DATE    ,
  inv.REF_CFS_NO CFS_NO       ,
  to_char(inv.TRANSACTION_DT,'dd/mm/rrrr') CFS_DATE     ,
  nvl(inv.REF_ASSESS_TOT_AMT,0) CFS_AMT
  from vs_vsinfo_vw vw, GN_TH_INVOICE inv
 where vw.VESSEL_NO = inv.VESSEL_NO
 and inv.AGENT_CATEGORY = 'ST'
  and inv.TYPE_OF_TRANSACTION = 'A'
 and nvl(vw.ZONE_ID ,'ZONE/1' ) = p_zone_id
 and nvl(inv.PAYMENT_REALISED_FLAG,'N') = 'N'
 and vw.SAILED_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
 and inv.REF_CFS_NO is not null
) x
 group by VESSEL_NO, VS_NAME, AGENT_CODE, CANCEL_FLAG,ANC_DATE,BERTH_DATE,VAC_DATE,SAIL_DATE,CFS_NO,CFS_DATE
 order by  x.VESSEL_NO, x.AGENT_CODE, BILL_NO;
 end; 
/

