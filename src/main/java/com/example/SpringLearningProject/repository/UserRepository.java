package com.example.SpringLearningProject.repository;

import com.example.SpringLearningProject.entity.CustomUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/* Comment: JpaRepository extends CrudRepository and adds additional JPA-specific features like pagination.
            @Query annotation is provided by JpaRepository with which native queries can be written.
*/

//TODO: DATE_TRUNC('DAY', e.initiated_at) = DATE_TRUNC('DAY', CURRENT_DATE) for yesterday
// Use custome query using annotation like @Query(value = "SELECT e FROM TransactionRecordEntity e where DATE_TRUNC('DAY', e.initiated_at) = DATE_TRUNC('DAY', CURRENT_DATE)")

@Repository
public interface UserRepository extends JpaRepository<CustomUser, Long> {

    Optional<CustomUser> findByUsername(String username);
}
