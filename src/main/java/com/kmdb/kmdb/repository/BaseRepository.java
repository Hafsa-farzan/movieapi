package com.kmdb.kmdb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

// @Repository is used to manage data persistence and retrieval in a database.
//@NoRepositoryBean tells Spring not to instantiate this interface directly.
@NoRepositoryBean
public interface BaseRepository<T, ID> extends JpaRepository<T, ID> {

}
