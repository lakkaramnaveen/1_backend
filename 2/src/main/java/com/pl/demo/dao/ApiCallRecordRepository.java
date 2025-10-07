package com.pl.demo.dao;

import com.pl.demo.model.ApiCallRecord;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ApiCallRecordRepository extends JpaRepository<ApiCallRecord, Long> {

    // native query: group by endpoint, compute avg duration and count, ordered desc by avg, limit 3
    @Query(value = "SELECT endpoint, AVG(duration_ms) as avg_duration, COUNT(*) as cnt " +
                   "FROM api_call_records " +
                   "GROUP BY endpoint " +
                   "ORDER BY avg_duration DESC " +
                   "LIMIT :limit", nativeQuery = true)
    List<Object[]> findTopEndpointsByAvgDuration(@Param("limit") int limit);
}
