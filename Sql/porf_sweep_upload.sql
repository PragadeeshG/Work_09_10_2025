create table if not exists porf_sweep_upload(
prof_sweep_import_id Integer not null,
ds_name varchar(255) null,
file_name varchar(255) null,
prof_sweep_imported_by varchar(255) null,
remarks varchar(255) null,
next_action varchar(255) null,
approval_required char null,
auto_approval varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint porf_sweep_upload_pk primary key(prof_sweep_import_id));