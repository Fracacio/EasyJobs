package br.com.allyson.easyjobs.repository;

import br.com.allyson.easyjobs.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}
