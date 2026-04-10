package com.educenter.educenterback.config;

import com.mosofty.rh.dto.request.CompanyRequestDto;
import com.mosofty.rh.model.Company;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

	@Bean
	public ModelMapper modelMapper() {
		ModelMapper modelMapper = new ModelMapper();
		modelMapper.addMappings(new PropertyMap<CompanyRequestDto, Company>() {
			@Override
			protected void configure() {
				skip(destination.getId());
				skip(destination.getStatus());
				skip(destination.getProvenance());
			}
		});

		return modelMapper;
	}

}