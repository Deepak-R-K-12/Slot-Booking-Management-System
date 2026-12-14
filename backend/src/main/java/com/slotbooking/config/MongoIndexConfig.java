package com.slotbooking.config;

import com.slotbooking.model.Booking;
import com.slotbooking.model.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.index.Index;
import org.springframework.data.mongodb.core.index.PartialIndexFilter;
import org.springframework.data.mongodb.core.query.Criteria;

@Configuration
public class MongoIndexConfig {

    @Bean
    CommandLineRunner createIndexes(MongoTemplate mongo) {
        return args -> {
            // One account per email
            mongo.indexOps(User.class).ensureIndex(
                    new Index().on("email", Sort.Direction.ASC).unique());
            // Only one CONFIRMED booking per slot, even with simultaneous requests
            mongo.indexOps(Booking.class).ensureIndex(
                    new Index().on("slotId", Sort.Direction.ASC).unique()
                            .partial(PartialIndexFilter.of(Criteria.where("status").is("CONFIRMED"))));
        };
    }
}
