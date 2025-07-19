CREATE TABLE addresses (
   id UUID PRIMARY KEY,
   label VARCHAR(100),
   street VARCHAR(255),
   number VARCHAR(50),
   complement VARCHAR(100),
   neighborhood VARCHAR(100),
   city VARCHAR(100),
   state VARCHAR(100),
   country VARCHAR(100),
   postal_code VARCHAR(20),
   is_default BOOLEAN NOT NULL,
   created_at TIMESTAMP WITH TIME ZONE NOT NULL,
   updated_at TIMESTAMP WITH TIME ZONE NOT NULL,
   user_id UUID REFERENCES users(id) ON DELETE CASCADE
);