package kz.smilodon.backend.repo;

import kz.smilodon.backend.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.stream.Stream;

public interface DocumentRepo extends JpaRepository<Document, Long> {

//    @Query("select d.language, d.country, count(*) from Document d where country <> 'Соединенные Штаты' group by language, country order by language, country;")
//    void getSeriesAnalytics();

    Stream<Document> getStream();

}
