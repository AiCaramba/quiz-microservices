package com.quiz.collections.dao;

import com.quiz.collections.model.CollectionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollectionsRepository extends JpaRepository<CollectionModel, String> {
}
