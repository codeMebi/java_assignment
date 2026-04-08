package org.example.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.example.library.model.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
