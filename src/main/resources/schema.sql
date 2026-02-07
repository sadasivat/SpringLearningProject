
CREATE TABLE exception_records (
    request_id         VARCHAR2(40) NOT NULL,
    event			   VARCHAR2(20),
    event_timestamp    TIMESTAMP(2),
    error_code         VARCHAR2(12),
    error_description  VARCHAR2(1500),
    PRIMARY KEY (request_id, event_timestamp)
);

CREATE TABLE CUSTOM_USER (
	id         NUMBER GENERATED ALWAYS AS IDENTITY(START with 1 INCREMENT by 1),
	username		VARCHAR2(50)	NOT NULL,
	password		VARCHAR2(100)	NOT NULL,
	PRIMARY KEY (id)
);
