package com.sheemab.QuoraReactiveApp.Repository;

import com.sheemab.QuoraReactiveApp.models.Likes;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LikeRepository extends ReactiveMongoRepository<Likes, String> {
}
