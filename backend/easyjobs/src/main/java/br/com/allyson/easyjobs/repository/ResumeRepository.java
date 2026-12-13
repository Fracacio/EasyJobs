package br.com.allyson.easyjobs.repository;

import br.com.allyson.easyjobs.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeRepository extends JpaRepository<Resume, Long> {
}
