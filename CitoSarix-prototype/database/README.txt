# P2 database files

These are unchanged copies of the latest two attachments on the team's P2 wiki, retrieved 2026-12-20:
- https://develop.finki.ukim.mk/projects/CitoSarix/attachment/wiki/RelationalDesign/schema_creation.sql
- https://develop.finki.ukim.mk/projects/CitoSarix/attachment/wiki/RelationalDesign/data_load.sql

WARNING: schema_creation.sql starts with DROP SCHEMA IF EXISTS project CASCADE. data_load.sql starts by truncating existing tables. Never run either on a shared database unless the team explicitly approves a reset. For exploratory work, use a dedicated test database. No automatic schema creation or data loading is configured in Spring Boot.
