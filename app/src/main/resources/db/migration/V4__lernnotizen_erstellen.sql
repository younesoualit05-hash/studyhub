CREATE TABLE lernnotizen (
                             id UUID PRIMARY KEY,
                             titel VARCHAR(50) NOT NULL,
                             inhalt TEXT,
                             besitzer TEXT NOT NULL
);