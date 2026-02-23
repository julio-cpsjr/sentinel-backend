package br.com.sentinel.repository;

import br.com.sentinel.model.Sentinel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SentinelRepository  extends JpaRepository<Sentinel, Long> {
}
