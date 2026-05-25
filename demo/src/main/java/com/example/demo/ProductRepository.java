package com.example.demo;

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.StreamUtils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Repository
public class ProductRepository {

    private final NamedParameterJdbcTemplate jdbcTemplate;
    private final String fetchProductByNameScript;

    public ProductRepository(NamedParameterJdbcTemplate jdbcTemplate) throws IOException {
        this.jdbcTemplate = jdbcTemplate;
        this.fetchProductByNameScript = read("fetch_product_by_name_script.sql");
    }

    private static String read(String scriptFileName) throws IOException {
        ClassPathResource resource = new ClassPathResource(scriptFileName);
        return StreamUtils.copyToString(resource.getInputStream(), StandardCharsets.UTF_8);
    }

    public List<String> getProductName(String name) {
        return jdbcTemplate.queryForList(
                fetchProductByNameScript,
                new MapSqlParameterSource("name", name),
                String.class
        );
    }
}