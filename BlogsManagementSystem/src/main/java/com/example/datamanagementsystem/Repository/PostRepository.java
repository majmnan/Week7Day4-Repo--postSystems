package com.example.datamanagementsystem.Repository;

import com.example.datamanagementsystem.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post,Integer> {
    Post findPostById(Integer id);

    @Query("select p from Post p where p.categoryId= ?1 order by p.publishDate desc")
    List<Post> findPostsByCategoryIdOrderByPublishDateDesc(Integer categoryId);

    List<Post> searchPostsByTitleContainingOrContentContainingOrderByPublishDateDesc(String title, String content);

    @Query("select p from  Post p where p.userId=?1 order by p.publishDate desc")
    List<Post> findPostsByUserIdOrderByPublishDateDesc(Integer userId);

    List<Post> findPostsByUserIdAndCategoryIdOrderByPublishDateDesc(Integer userId, Integer categoryId);

    List<Post> findPostsByCategoryIdAndPublishDateBetweenOrderByPublishDateDesc(Integer categoryId, LocalDate publishDateAfter, LocalDate publishDateBefore);

    List<Post> searchPostsByUserIdAndTitleContainingOrUserIdAndContentContaining(Integer userId1, String title, Integer userId2, String content);
}
