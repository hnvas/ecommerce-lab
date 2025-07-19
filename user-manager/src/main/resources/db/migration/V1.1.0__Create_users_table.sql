CREATE TABLE users (
   id UUID PRIMARY KEY,
   auth_id VARCHAR(255) NOT NULL,
   full_name VARCHAR(255) NOT NULL,
   email VARCHAR(255) NOT NULL,
   phone VARCHAR(50),
   roles TEXT[] NOT NULL,
   status VARCHAR(50) NOT NULL,
   marketing_opt_in BOOLEAN NOT NULL,
   send_email BOOLEAN NOT NULL,
   send_sms BOOLEAN NOT NULL,
   send_push BOOLEAN NOT NULL,
   created_at TIMESTAMP WITH TIME ZONE NOT NULL,
   updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);