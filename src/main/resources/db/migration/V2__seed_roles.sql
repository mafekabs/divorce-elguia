INSERT INTO public.roles
(id, "name")
values
    (gen_random_uuid(), 'ROLE_ADMIN'),
    (gen_random_uuid(), 'ROLE_USER'),
    (gen_random_uuid(), 'ROLE_MANAGER'),
    (gen_random_uuid(), 'ROLE_SELLER'),
    (gen_random_uuid(), 'ROLE_CUSTOMER');