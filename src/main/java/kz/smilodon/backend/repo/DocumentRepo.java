package kz.smilodon.backend.repo;

import kz.smilodon.backend.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepo extends JpaRepository<Document, Long> {

}
