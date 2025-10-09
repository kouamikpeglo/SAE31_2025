Create table rappel (
    id int primary key AUTO_INCREMENT,
    titre varchar(50),
    contenu varchar(200),
    theme int not null,
    rang int not null
)