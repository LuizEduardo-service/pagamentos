
INSERT INTO TBL_DEPARTAMENTO (id, descricao) VALUES (1, 'NEGOCIAÇÃO');

INSERT INTO TBL_USERS  (

    matricula,
    nome,
    email,
    filial,
    perfil,
    departamento_id,
    senha,
    gestor_id,
    created_at,
    updated_at
) VALUES (

    '2903896595',
    'Luiz Eduardo Cassimiro',
    'luiz.cassimiro@email.com',
    'JUNDIAI_1200',     
    'ADMIN',        
    1,        
    '123456',
    1,          
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);