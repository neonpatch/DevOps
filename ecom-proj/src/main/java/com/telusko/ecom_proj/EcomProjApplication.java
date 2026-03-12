package com.telusko.ecom_proj;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcomProjApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcomProjApplication.class, args);
	}
}
/*
insert into product (name, desc, brand, price, releasedate, available, quantity) VALUES
('tata nexon', 'features and performance', 'TaTa Motors', 750000.99, '2024-01-15', true, 45),
('Renault Kwid', 'fuel efficiency and reliable', 'Renault Motors', 500000.00, '2018-02-01', false, 100),
('Mahindra Thar', 'Fuel efficiency and reliable', 'Mahindra Motors', 450000.00, '2022-03-21', true, 20),
('Mahindra Scorpio', 'Fuel efficiency And Fast Car', 'Mahindra Motors', 440000.00, '2021-12-21', true, 30);
*/
/*
insert into product (name, description, brand, price, category, releasedate, available, quantity) VALUES
('tata nexon', 'features and performance', 'TaTa Motors', 750000.99, 'car', '2024-01-15', true, 45),
		('Renault Kwid', 'fuel efficiency and reliable', 'Renault Motors', 500000.00, 'car', '2018-02-01', false, 100),
		('Mahindra Thar', 'Fuel efficiency and reliable', 'Mahindra Motors', 450000.00, 'car', '2022-03-21', true, 20),
		('Mahindra Scorpio', 'Fuel efficiency And Fast Car', 'Mahindra Motors', 440000.00, 'car', '2021-12-21', true, 30),
		('Swift', 'Fuel Efficiency And Fast Car', 'Maruti Suzuki', '320000.32', 'car', '2020-12-17', 'true', 30);
		*/