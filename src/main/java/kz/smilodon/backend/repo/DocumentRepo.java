package kz.smilodon.backend.repo;

import kz.smilodon.backend.entity.Document;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface DocumentRepo extends ElasticsearchRepository<Document, String> {



}
