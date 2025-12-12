CREATE OR REPLACE TRIGGER EPISVOC.ct_td_cont_rent_hst_updt after insert ON EPISVOC.CT_TD_PORT_IN_CONT_STATUS for each row
begin
insert into ct_td_port_in_cont_status_hst
values(:new.CHIT_NO,:new.CONTAINER_NO,:new.IN_PORT_STATUS,:new.IN_DATE,:new.OUT_DATE,:new.RENT_ID,:new.RENT_LIFE_FLAG,:new.PARTY_CD,:new.RENT_RATE,
       :new.RENT_AMT,:new.DAY_SERIAL,:new.PROCESS_ID,:new.RUN_SERIAL,:new.FORTHNIGHT,:new.SICAL_LANDING_DATE_TIME,:new.SICAL_PERIOD_FLAG,:new.SLAB,
       :new.SICAL_LINE_CODE,:new.SICAL_LINE_NAME);
end;
/




