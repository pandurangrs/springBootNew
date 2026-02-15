package com.product.mapper;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public final class GenericMapper {

	private final ModelMapper modelMapper;

	@Autowired
	public GenericMapper(ModelMapper modelMapper) {
		this.modelMapper = modelMapper;
	}

	public <S, T> T convertToTargetClass(S source, Class<T> targetClass) {

		if (source == null) {
			return null;
		}
		return modelMapper.map(source, targetClass);

	}

	public <S, T> List<T> convertToTargetClassList(List<S> source, Class<T> targetClass) {

		if (source == null || source.isEmpty()) {
			return Collections.emptyList();
		}
		return source.stream().map(s -> modelMapper.map(s, targetClass)).collect(Collectors.toList());

	}

}
