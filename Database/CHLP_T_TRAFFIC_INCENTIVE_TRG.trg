CREATE OR REPLACE TRIGGER EPISVOC.chlp_t_traffic_incentive_trg before insert ON EPISVOC.CHLP_T_TRAFFIC_INCENTIVE_ST for each row
begin
  :new.TRANSACTION_ID:=PO_TRAFFIC_INCENTIVE_PKG.gn_auto_cnt_gen(1);
end;
/




