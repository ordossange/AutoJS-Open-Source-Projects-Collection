-- Connect to autoxpress_capstone first.
-- Select our database. Run this sample script only once.
INSERT INTO customers(name,kind,phone) VALUES ('Demo Motorist','INDIVIDUAL','0700000000'),('Demo Fleet','ORGANIZATION','0700000001');
-- Fictional customers for classroom demonstration.
INSERT INTO imports(category,name,item_condition,country,quantity,stock,unit_cost,resale_price) VALUES ('TIRE','Dunlop 195/65R15','NEW','Japan',40,40,150000,250000),('SPARE_PART','Brake pads','NEW','Germany',20,20,100000,185000);
-- Two example shipments with full stock available.
