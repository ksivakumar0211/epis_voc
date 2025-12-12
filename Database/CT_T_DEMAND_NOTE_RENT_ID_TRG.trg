CREATE OR REPLACE TRIGGER EPISVOC."CT_T_DEMAND_NOTE_RENT_ID_TRG" after insert ON EPISVOC.CT_TD_RENT_DEMAND_NOTE for each row
declare
  
begin

insert into DEMAND_NOTE_RENT_ID
values (:new.DEMAND_NOTE_RENT_ID);

end;
/




