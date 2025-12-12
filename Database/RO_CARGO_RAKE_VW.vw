CREATE OR REPLACE FORCE VIEW EPISVOC.RO_CARGO_RAKE_VW
(CARGO, RR_RECV_DT, CARGO_QTY, NO_OF_RAKES)
AS 
select cargo,RR_RECV_DT,sum(nvl(TOTAL_CHARGEABLE_WT,0)) cargo_qty,sum(nvl(no_of_rakes,0)) no_of_rakes from
(
select m.CARGO_CD_DESC cargo,m.RR_RECV_DT,m.TOTAL_CHARGEABLE_WT,
case
when z.NO_OF_WAGON <= 21 then 0.5
else 1
end no_of_rakes
from RO_TH_RAKE_GENERATION x,
(select rake_no,sum(NO_OF_WAGON) NO_OF_WAGON from 
RO_TH_RAKE_GENERATION group by rake_no) z,
(select distinct a.rake_no,A.RR_RECV_DT,c.CARGO_CD_DESC,a.TOTAL_CHARGEABLE_WT
from RO_TH_IN_RAIL_RECEIPT a,RO_TD_IN_RR_WAGONS b,VS_M_CARGOMST c
where a.RR_NO = b.RR_NO
and a.SRL_NO = b.SRL_NO
and b.CARGO_CD = c.CARGO_CD
and b.CARGO_CONT_FLAG = 'C'
) m
where x.rake_no = z.rake_no
and x.rake_no = m.rake_no
)
group by cargo,RR_RECV_DT
/



