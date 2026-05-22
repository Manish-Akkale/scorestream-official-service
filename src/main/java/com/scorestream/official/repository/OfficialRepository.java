package com.scorestream.official.repository;

import com.scorestream.official.entity.Official;
import org.springframework.stereotype.Repository;

@Repository
public interface OfficialRepository
        extends BaseRepository<Official, Long> {
}