package com.noteorg.repository;

import com.noteorg.model.Tag;
import com.noteorg.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TagRepository extends JpaRepository<Tag, Long> {
    Optional<Tag> findByUserAndName(User user, String name);
}
