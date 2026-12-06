-- Foreign keys re-applied after data import (extracted from gauss-schema.sql tail)
ALTER TABLE heating_fee_bill ADD CONSTRAINT heating_fee_bill_ibfk_1 FOREIGN KEY (family_id) REFERENCES family (id) ON DELETE RESTRICT;
ALTER TABLE job_application ADD CONSTRAINT fk_application_job_post FOREIGN KEY (job_post_id) REFERENCES job_post (id) ON DELETE RESTRICT ON UPDATE CASCADE;
ALTER TABLE land_contract_fee_bill ADD CONSTRAINT land_contract_fee_bill_ibfk_1 FOREIGN KEY (family_id) REFERENCES family (id) ON DELETE RESTRICT;
ALTER TABLE land_irrigation_fee_bill ADD CONSTRAINT land_irrigation_fee_bill_ibfk_1 FOREIGN KEY (family_id) REFERENCES family (id) ON DELETE RESTRICT;
ALTER TABLE medical_fee_bill ADD CONSTRAINT medical_fee_bill_ibfk_1 FOREIGN KEY (family_id) REFERENCES family (id) ON DELETE RESTRICT;
ALTER TABLE party_activity_attendance ADD CONSTRAINT party_activity_attendance_ibfk_1 FOREIGN KEY (activity_id) REFERENCES party_activity (id) ON DELETE CASCADE;
ALTER TABLE party_dues_payment ADD CONSTRAINT party_dues_payment_ibfk_1 FOREIGN KEY (member_id) REFERENCES party_member (id) ON DELETE CASCADE;
ALTER TABLE sanitary_fee_bill ADD CONSTRAINT sanitary_fee_bill_ibfk_1 FOREIGN KEY (family_id) REFERENCES family (id) ON DELETE RESTRICT;
ALTER TABLE water_fee_bill ADD CONSTRAINT water_fee_bill_ibfk_1 FOREIGN KEY (family_id) REFERENCES family (id) ON DELETE RESTRICT;
