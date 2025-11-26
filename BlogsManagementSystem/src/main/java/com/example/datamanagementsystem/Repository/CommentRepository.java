package com.example.datamanagementsystem.Repository;

import com.example.datamanagementsystem.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Integer> {
    Comment findCommentById(Integer id);

    @Query("select c from Comment c where c.postId = ?1")
    List<Comment> findCommentsByPostId(Integer postId);

    List<Comment> findCommentsByUserId(Integer userId); //private for user himself only





}
