-- Script to add CASCADE DELETE to foreign keys
-- This will automatically delete related objects when organization is deleted

-- Drop existing foreign key constraints
ALTER TABLE organization DROP CONSTRAINT IF EXISTS fk_organization_coordinates_id;
ALTER TABLE organization DROP CONSTRAINT IF EXISTS fk_organization_official_address_id;
ALTER TABLE organization DROP CONSTRAINT IF EXISTS fk_organization_postal_address_id;

-- Add foreign key constraints WITH CASCADE DELETE
ALTER TABLE organization 
ADD CONSTRAINT fk_organization_coordinates_id 
FOREIGN KEY (coordinates_id) 
REFERENCES coordinates(id) 
ON DELETE CASCADE;

ALTER TABLE organization 
ADD CONSTRAINT fk_organization_official_address_id 
FOREIGN KEY (official_address_id) 
REFERENCES address(id) 
ON DELETE SET NULL;

ALTER TABLE organization 
ADD CONSTRAINT fk_organization_postal_address_id 
FOREIGN KEY (postal_address_id) 
REFERENCES address(id) 
ON DELETE SET NULL;

-- Note: Address deletion is handled separately since multiple organizations can share addresses

