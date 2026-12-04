-- public.divorce_phases definition

-- Drop table

-- DROP TABLE public.divorce_phases;

CREATE TABLE public.divorce_phases (
                                       display_order int4 NULL,
                                       is_active bool NULL,
                                       id uuid NOT NULL,
                                       what_happens varchar(5000) NULL,
                                       code varchar(255) NULL,
                                       common_mistakes varchar(255) NULL,
                                       how_long varchar(255) NULL,
                                       sort_order varchar(255) NULL,
                                       summary varchar(255) NULL,
                                       title varchar(255) NULL,
                                       CONSTRAINT divorce_phases_code_key UNIQUE (code),
                                       CONSTRAINT divorce_phases_id_not_null NOT NULL id,
                                       CONSTRAINT divorce_phases_pkey PRIMARY KEY (id)
);


-- public.legal_services definition

-- Drop table

-- DROP TABLE public.legal_services;

CREATE TABLE public.legal_services (
                                       is_active bool NULL,
                                       created_at timestamp(6) NULL,
                                       modified_at timestamp(6) NULL,
                                       id uuid NOT NULL,
                                       code varchar(50) NOT NULL,
                                       "name" varchar(100) NOT NULL,
                                       description varchar(500) NULL,
                                       sort_order varchar(255) NULL,
                                       CONSTRAINT legal_services_code_key UNIQUE (code),
                                       CONSTRAINT legal_services_code_not_null NOT NULL code,
                                       CONSTRAINT legal_services_id_not_null NOT NULL id,
                                       CONSTRAINT legal_services_name_not_null NOT NULL name,
                                       CONSTRAINT legal_services_pkey PRIMARY KEY (id)
);


-- public.offices definition

-- Drop table

-- DROP TABLE public.offices;

CREATE TABLE public.offices (
                                gps_lat float8 NULL,
                                gps_lng float8 NULL,
                                is_active bool NULL,
                                created_at timestamp(6) NULL,
                                modified_at timestamp(6) NULL,
                                verified_at timestamp(6) NULL,
                                id uuid NOT NULL,
                                description varchar(2000) NULL,
                                address_line1 varchar(255) NULL,
                                capacity_notes varchar(255) NULL,
                                city varchar(255) NULL,
                                email_address varchar(255) NULL,
                                language_spoken varchar(255) NULL,
                                "name" varchar(255) NULL,
                                operating_hours varchar(255) NULL,
                                phone varchar(255) NULL,
                                province varchar(255) NULL,
                                town varchar(255) NULL,
                                "type" varchar(255) NULL,
                                verified_by varchar(255) NULL,
                                website varchar(255) NULL,
                                what_they_do varchar(255) NULL,
                                what_they_dont_do varchar(255) NULL,
                                whatsapp varchar(255) NULL,
                                CONSTRAINT offices_id_not_null NOT NULL id,
                                CONSTRAINT offices_pkey PRIMARY KEY (id),
                                CONSTRAINT offices_type_check CHECK (((type)::text = ANY ((ARRAY['LEGAL_AID'::character varying, 'LAW_CLINIC'::character varying, 'FAMILY_ADVOCATE'::character varying, 'MAINTENANCE_COURT'::character varying, 'CCMA'::character varying, 'ADVICE_OFFICE'::character varying, 'PRO_BONO'::character varying, 'PRIVATE_ATTORNEY'::character varying])::text[])))
);


-- public.public_holidays definition

-- Drop table

-- DROP TABLE public.public_holidays;

CREATE TABLE public.public_holidays (
                                        holiday_date date NULL,
                                        "year" int4 NULL,
                                        id uuid NOT NULL,
                                        "name" varchar(255) NULL,
                                        CONSTRAINT public_holidays_id_not_null NOT NULL id,
                                        CONSTRAINT public_holidays_pkey PRIMARY KEY (id)
);


-- public.roles definition

-- Drop table

-- DROP TABLE public.roles;

CREATE TABLE public.roles (
                              id uuid NOT NULL,
                              "name" varchar(20) NOT NULL,
                              CONSTRAINT roles_id_not_null NOT NULL id,
                              CONSTRAINT roles_name_check CHECK (((name)::text = ANY ((ARRAY['ROLE_USER'::character varying, 'ROLE_ADMIN'::character varying, 'ROLE_MANAGER'::character varying, 'ROLE_CUSTOMER'::character varying, 'ROLE_SELLER'::character varying])::text[]))),
	CONSTRAINT roles_name_key UNIQUE (name),
	CONSTRAINT roles_name_not_null NOT NULL name,
	CONSTRAINT roles_pkey PRIMARY KEY (id)
);


-- public.triage_questions definition

-- Drop table

-- DROP TABLE public.triage_questions;

CREATE TABLE public.triage_questions (
                                         display_order int4 NULL,
                                         is_active bool NULL,
                                         id uuid NOT NULL,
                                         code varchar(255) NULL,
                                         question_text_en varchar(255) NULL,
                                         question_text_sesotho varchar(255) NULL,
                                         question_type varchar(255) NULL,
                                         CONSTRAINT triage_questions_code_key UNIQUE (code),
                                         CONSTRAINT triage_questions_id_not_null NOT NULL id,
                                         CONSTRAINT triage_questions_pkey PRIMARY KEY (id),
                                         CONSTRAINT triage_questions_question_type_check CHECK (((question_type)::text = ANY ((ARRAY['SINGLE_CHOICE'::character varying, 'YES_NO'::character varying, 'DATE'::character varying])::text[])))
);


-- public.triage_rules definition

-- Drop table

-- DROP TABLE public.triage_rules;

CREATE TABLE public.triage_rules (
                                     is_active bool NULL,
                                     priority int4 NULL,
                                     id uuid NOT NULL,
                                     target_service_id uuid NULL,
                                     "condition" varchar(255) NULL,
                                     "name" varchar(255) NULL,
                                     recommend_office_type varchar(255) NULL,
                                     CONSTRAINT triage_rules_id_not_null NOT NULL id,
                                     CONSTRAINT triage_rules_pkey PRIMARY KEY (id)
);


-- public.users definition

-- Drop table

-- DROP TABLE public.users;

CREATE TABLE public.users (
                              created_at timestamp(6) NULL,
                              modified_at timestamp(6) NULL,
                              id uuid NOT NULL,
                              email_address varchar(255) NOT NULL,
                              first_name varchar(255) NULL,
                              id_number varchar(255) NULL,
                              last_name varchar(255) NULL,
                              mobile_number varchar(255) NULL,
                              "password" varchar(255) NULL,
                              preferred_language_type varchar(255) NULL,
                              province varchar(255) NOT NULL,
                              town varchar(255) NOT NULL,
                              user_name varchar(255) NULL,
                              CONSTRAINT users_email_address_key UNIQUE (email_address),
                              CONSTRAINT users_email_address_not_null NOT NULL email_address,
                              CONSTRAINT users_id_not_null NOT NULL id,
                              CONSTRAINT users_pkey PRIMARY KEY (id),
                              CONSTRAINT users_preferred_language_type_check CHECK (((preferred_language_type)::text = ANY ((ARRAY['ENGLISH'::character varying, 'SESOTHO'::character varying, 'AFRIKAANS'::character varying, 'Xhoza'::character varying])::text[]))),
	CONSTRAINT users_province_not_null NOT NULL province,
	CONSTRAINT users_town_not_null NOT NULL town
);


-- public.faqs definition

-- Drop table

-- DROP TABLE public.faqs;

CREATE TABLE public.faqs (
                             is_active bool NULL,
                             id uuid NOT NULL,
                             phase_id uuid NULL,
                             answer varchar(5000) NULL,
                             category varchar(255) NULL,
                             language_type varchar(255) NULL,
                             question varchar(255) NULL,
                             sort_order varchar(255) NULL,
                             CONSTRAINT faqs_id_not_null NOT NULL id,
                             CONSTRAINT faqs_language_type_check CHECK (((language_type)::text = ANY ((ARRAY['ENGLISH'::character varying, 'SESOTHO'::character varying, 'AFRIKAANS'::character varying, 'Xhoza'::character varying])::text[]))),
	CONSTRAINT faqs_pkey PRIMARY KEY (id),
	CONSTRAINT fkg9xi1jkncry34px3o13rwf967 FOREIGN KEY (phase_id) REFERENCES public.divorce_phases(id)
);


-- public.guides definition

-- Drop table

-- DROP TABLE public.guides;

CREATE TABLE public.guides (
                               is_active bool NULL,
                               read_time_minutes int4 NULL,
                               id uuid NOT NULL,
                               phase_id uuid NULL,
                               body varchar(20000) NULL,
                               language_type varchar(255) NULL,
                               slug varchar(255) NULL,
                               title varchar(255) NULL,
                               CONSTRAINT guides_id_not_null NOT NULL id,
                               CONSTRAINT guides_language_type_check CHECK (((language_type)::text = ANY ((ARRAY['ENGLISH'::character varying, 'SESOTHO'::character varying, 'AFRIKAANS'::character varying, 'Xhoza'::character varying])::text[]))),
	CONSTRAINT guides_pkey PRIMARY KEY (id),
	CONSTRAINT guides_slug_key UNIQUE (slug),
	CONSTRAINT fkpqmnrui5h9rn8whp2kbjhglnh FOREIGN KEY (phase_id) REFERENCES public.divorce_phases(id)
);


-- public.office_services definition

-- Drop table

-- DROP TABLE public.office_services;

CREATE TABLE public.office_services (
                                        office_id uuid NOT NULL,
                                        service_id uuid NOT NULL,
                                        CONSTRAINT office_services_office_id_not_null NOT NULL office_id,
                                        CONSTRAINT office_services_pkey PRIMARY KEY (office_id, service_id),
                                        CONSTRAINT office_services_service_id_not_null NOT NULL service_id,
                                        CONSTRAINT fk6qgi7skvcvmynng7cgwprhsm4 FOREIGN KEY (service_id) REFERENCES public.legal_services(id),
                                        CONSTRAINT fkkpwh7eosmk1y0quovvchkhdso FOREIGN KEY (office_id) REFERENCES public.offices(id)
);


-- public.phase_checklist_items definition

-- Drop table

-- DROP TABLE public.phase_checklist_items;

CREATE TABLE public.phase_checklist_items (
                                              is_required bool NULL,
                                              id uuid NOT NULL,
                                              phase_id uuid NULL,
                                              description varchar(255) NULL,
                                              sort_order varchar(255) NULL,
                                              title varchar(255) NULL,
                                              CONSTRAINT phase_checklist_items_id_not_null NOT NULL id,
                                              CONSTRAINT phase_checklist_items_pkey PRIMARY KEY (id),
                                              CONSTRAINT fk688uu96f1ssrnxyj4b6h35pr6 FOREIGN KEY (phase_id) REFERENCES public.divorce_phases(id)
);


-- public.seeker_profiles definition

-- Drop table

-- DROP TABLE public.seeker_profiles;

CREATE TABLE public.seeker_profiles (
                                        court_date date NOT NULL,
                                        has_court_date bool NULL,
                                        has_minor_children bool NULL,
                                        id uuid NOT NULL,
                                        user_id uuid NULL,
                                        city varchar(255) NULL,
                                        current_phase varchar(255) NULL,
                                        employment_status varchar(255) NULL,
                                        marriage_type varchar(255) NULL,
                                        monthly_income varchar(255) NULL,
                                        province varchar(255) NULL,
                                        CONSTRAINT seeker_profiles_court_date_not_null NOT NULL court_date,
                                        CONSTRAINT seeker_profiles_employment_status_check CHECK (((employment_status)::text = ANY ((ARRAY['EMPLOYED'::character varying, 'UNEMPLOYED'::character varying, 'SASSA'::character varying, 'SELF_EMPLOYED'::character varying])::text[]))),
	CONSTRAINT seeker_profiles_id_not_null NOT NULL id,
	CONSTRAINT seeker_profiles_marriage_type_check CHECK (((marriage_type)::text = ANY ((ARRAY['IN_COMMUNITY'::character varying, 'OUT_WITH_ACCRUAL'::character varying, 'OUT_WITHOUT_ACCRUAL'::character varying, 'CUSTOMARY'::character varying, 'RELIGIOUS'::character varying, 'UNKNOWN'::character varying])::text[]))),
	CONSTRAINT seeker_profiles_monthly_income_check CHECK (((monthly_income)::text = ANY ((ARRAY['UNDER_5000'::character varying, 'BETWEEN_5000_14500'::character varying, 'OVER_14500'::character varying, 'NO_INCOME'::character varying, 'UNKNOWN'::character varying])::text[]))),
	CONSTRAINT seeker_profiles_pkey PRIMARY KEY (id),
	CONSTRAINT seeker_profiles_user_id_key UNIQUE (user_id),
	CONSTRAINT fkfuaiwjkwnqiwlgfcdh9rqblw7 FOREIGN KEY (user_id) REFERENCES public.users(id)
);


-- public.triage_answer_options definition

-- Drop table

-- DROP TABLE public.triage_answer_options;

CREATE TABLE public.triage_answer_options (
                                              id uuid NOT NULL,
                                              question_id uuid NULL,
                                              "label" varchar(255) NULL,
                                              next_question_code varchar(255) NULL,
                                              sort_order varchar(255) NULL,
                                              value varchar(255) NULL,
                                              CONSTRAINT triage_answer_options_id_not_null NOT NULL id,
                                              CONSTRAINT triage_answer_options_pkey PRIMARY KEY (id),
                                              CONSTRAINT fknw89ki9mu8bigqxpnouk59jv0 FOREIGN KEY (question_id) REFERENCES public.triage_questions(id)
);


-- public.triage_sessions definition

-- Drop table

-- DROP TABLE public.triage_sessions;

CREATE TABLE public.triage_sessions (
                                        has_children bool NULL,
                                        completed_at timestamp(6) NULL,
                                        created_at timestamp(6) NULL,
                                        id uuid NOT NULL,
                                        result_office_id uuid NULL,
                                        seeker_id uuid NULL,
                                        current_phase varchar(255) NULL,
                                        income_bracket varchar(255) NULL,
                                        marriage_type varchar(255) NULL,
                                        problem_type varchar(255) NULL,
                                        result_eligibility varchar(255) NULL,
                                        session_id varchar(255) NULL,
                                        urgency varchar(255) NULL,
                                        CONSTRAINT triage_sessions_id_not_null NOT NULL id,
                                        CONSTRAINT triage_sessions_income_bracket_check CHECK (((income_bracket)::text = ANY ((ARRAY['UNDER_5000'::character varying, 'BETWEEN_5000_14500'::character varying, 'OVER_14500'::character varying, 'NO_INCOME'::character varying, 'UNKNOWN'::character varying])::text[]))),
	CONSTRAINT triage_sessions_marriage_type_check CHECK (((marriage_type)::text = ANY ((ARRAY['IN_COMMUNITY'::character varying, 'OUT_WITH_ACCRUAL'::character varying, 'OUT_WITHOUT_ACCRUAL'::character varying, 'CUSTOMARY'::character varying, 'RELIGIOUS'::character varying, 'UNKNOWN'::character varying])::text[]))),
	CONSTRAINT triage_sessions_pkey PRIMARY KEY (id),
	CONSTRAINT triage_sessions_result_eligibility_check CHECK (((result_eligibility)::text = ANY ((ARRAY['LIKELY_QUALIFIES'::character varying, 'MAYBE'::character varying, 'DOES_NOT_QUALIFY'::character varying, 'REFER_TO_OTHER'::character varying])::text[]))),
	CONSTRAINT triage_sessions_session_id_key UNIQUE (session_id),
	CONSTRAINT triage_sessions_urgency_check CHECK (((urgency)::text = ANY ((ARRAY['COURT_THIS_WEEK'::character varying, 'THIS_MONTH'::character varying, 'ADVICE_ONLY'::character varying])::text[]))),
	CONSTRAINT fk961s06iexkbox0pe53f8rvhu6 FOREIGN KEY (result_office_id) REFERENCES public.offices(id)
);


-- public.user_roles definition

-- Drop table

-- DROP TABLE public.user_roles;

CREATE TABLE public.user_roles (
                                   role_id uuid NOT NULL,
                                   user_id uuid NOT NULL,
                                   CONSTRAINT user_roles_pkey PRIMARY KEY (role_id, user_id),
                                   CONSTRAINT user_roles_role_id_not_null NOT NULL role_id,
                                   CONSTRAINT user_roles_user_id_not_null NOT NULL user_id,
                                   CONSTRAINT fkh8ciramu9cc9q3qcqiv4ue8a6 FOREIGN KEY (role_id) REFERENCES public.roles(id),
                                   CONSTRAINT fkhfh9dx7w3ubf1co1vdev94g3f FOREIGN KEY (user_id) REFERENCES public.users(id)
);


-- public.appointments definition

-- Drop table

-- DROP TABLE public.appointments;

CREATE TABLE public.appointments (
                                     date_time timestamp(6) NULL,
                                     id uuid NOT NULL,
                                     office_id uuid NULL,
                                     seeker_id uuid NULL,
                                     notes varchar(255) NULL,
                                     status varchar(255) NULL,
                                     CONSTRAINT appointments_id_not_null NOT NULL id,
                                     CONSTRAINT appointments_pkey PRIMARY KEY (id),
                                     CONSTRAINT appointments_status_check CHECK (((status)::text = ANY ((ARRAY['REQUESTED'::character varying, 'CONFIRMED'::character varying, 'COMPLETED'::character varying, 'MISSED'::character varying])::text[]))),
	CONSTRAINT fkcbmdjv8wb4xwns145n4g802c1 FOREIGN KEY (office_id) REFERENCES public.offices(id),
	CONSTRAINT fkoxf18gm5502yfcelib1mu2ike FOREIGN KEY (seeker_id) REFERENCES public.seeker_profiles(id)
);


-- public.divorce_cases definition

-- Drop table

-- DROP TABLE public.divorce_cases;

CREATE TABLE public.divorce_cases (
                                      is_plaintiff bool NULL,
                                      summons_service_date date NOT NULL,
                                      created_at timestamp(6) NULL,
                                      id uuid NOT NULL,
                                      office_id uuid NULL,
                                      seeker_id uuid NULL,
                                      case_number varchar(255) NULL,
                                      court_name varchar(255) NULL,
                                      status varchar(255) NULL,
                                      CONSTRAINT divorce_cases_id_not_null NOT NULL id,
                                      CONSTRAINT divorce_cases_pkey PRIMARY KEY (id),
                                      CONSTRAINT divorce_cases_status_check CHECK (((status)::text = ANY ((ARRAY['ACTIVE'::character varying, 'SETTLED'::character varying, 'FINALISED'::character varying, 'ABANDONED'::character varying])::text[]))),
	CONSTRAINT divorce_cases_summons_service_date_not_null NOT NULL summons_service_date,
	CONSTRAINT fkc2ibvwti4t542vtwmcwg3m15u FOREIGN KEY (seeker_id) REFERENCES public.seeker_profiles(id),
	CONSTRAINT fkcc4uw3d8owtuuuskssg2f4pyl FOREIGN KEY (office_id) REFERENCES public.offices(id)
);


-- public.feedback definition

-- Drop table

-- DROP TABLE public.feedback;

CREATE TABLE public.feedback (
                                 rating int4 NULL,
                                 was_helpful bool NULL,
                                 id uuid NOT NULL,
                                 triage_session_id uuid NULL,
                                 "comment" varchar(255) NULL,
                                 CONSTRAINT feedback_id_not_null NOT NULL id,
                                 CONSTRAINT feedback_pkey PRIMARY KEY (id),
                                 CONSTRAINT fkp8p9hi5bnyybulfsdloywx89e FOREIGN KEY (triage_session_id) REFERENCES public.triage_sessions(id)
);


-- public.referrals definition

-- Drop table

-- DROP TABLE public.referrals;

CREATE TABLE public.referrals (
                                  from_office_id uuid NULL,
                                  id uuid NOT NULL,
                                  to_office_id uuid NULL,
                                  triage_session_id uuid NULL,
                                  reason varchar(255) NULL,
                                  referral_code varchar(255) NULL,
                                  status varchar(255) NULL,
                                  CONSTRAINT referrals_id_not_null NOT NULL id,
                                  CONSTRAINT referrals_pkey PRIMARY KEY (id),
                                  CONSTRAINT referrals_referral_code_key UNIQUE (referral_code),
                                  CONSTRAINT referrals_status_check CHECK (((status)::text = ANY ((ARRAY['PENDING'::character varying, 'ACCEPTED'::character varying, 'REJECTED'::character varying])::text[]))),
	CONSTRAINT fkb4fdqc6g32a4nx3yiv559y34v FOREIGN KEY (from_office_id) REFERENCES public.offices(id),
	CONSTRAINT fkhvhfuhcn9ji16bsyd4q1m1nlm FOREIGN KEY (triage_session_id) REFERENCES public.triage_sessions(id),
	CONSTRAINT fki1xpc2jaiubbecv0ym1gelcs3 FOREIGN KEY (to_office_id) REFERENCES public.offices(id)
);


-- public.deadlines definition

-- Drop table

-- DROP TABLE public.deadlines;

CREATE TABLE public.deadlines (
                                  due_date date NULL,
                                  is_completed bool NULL,
                                  reminder_sent bool NULL,
                                  complete_at timestamp(6) NULL,
                                  case_id uuid NULL,
                                  id uuid NOT NULL,
                                  "type" varchar(255) NULL,
                                  CONSTRAINT deadlines_id_not_null NOT NULL id,
                                  CONSTRAINT deadlines_pkey PRIMARY KEY (id),
                                  CONSTRAINT deadlines_type_check CHECK (((type)::text = ANY ((ARRAY['NOTICE_TO_DEFEND'::character varying, 'PLEA'::character varying, 'DISCOVERY'::character varying, 'TRIAL_DATE'::character varying, 'MAINTENANCE_HEARING'::character varying])::text[]))),
	CONSTRAINT fkchpyt5o9v13usomsgidvh36wr FOREIGN KEY (case_id) REFERENCES public.divorce_cases(id)
);