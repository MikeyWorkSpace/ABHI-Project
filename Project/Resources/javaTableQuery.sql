select * from dbo.certificate_master where generated_by_job_id = '801d3e93-5320-407a-9820-afe56fd6e84c' order by created_at desc;

select * from dbo.certificate_master order by created_at desc;

select * from dbo.insured_person_details;

select * from dbo.cover order by created_at desc;
select * from [dbo].[premium_certificate];

select * from [dbo].[combi_merge_tracker];

select * from [dbo].[pdf_generation_job] where job_id = '801d3e93-5320-407a-9820-afe56fd6e84c';