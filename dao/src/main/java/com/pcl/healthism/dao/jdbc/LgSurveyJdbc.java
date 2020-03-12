package com.pcl.healthism.dao.jdbc;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class LgSurveyJdbc {
    private final JdbcTemplate jdbcTemplate;
    private final static String[] FIELDS = new String[]{"id", "physique", "mobile", "id_card", "name", "log_timestamp_mils", "score_json"};

    public LgSurveyJdbc(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String,Object>> queryByTime(long begin, long end) {
        String pattern = "select * from lg_survey_record where log_timestamp_mils between %d and %d and score_json != ''";

        String sql = String.format(pattern, begin, end);
        List<Map<String, Object> > records = new ArrayList<>();
        jdbcTemplate.query(sql, row -> {
            Map<String, Object> item = new HashMap<>();
            for (String column : FIELDS) {
                item.put(column, row.getString(column));
            }
            records.add(item);
        });
        return records;
    }
}
