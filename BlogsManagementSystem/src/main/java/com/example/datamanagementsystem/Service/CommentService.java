package com.example.datamanagementsystem.Service;

import com.example.datamanagementsystem.Model.Comment;
import com.example.datamanagementsystem.Repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;

    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    public Boolean addComment(Comment comment){
        comment.setCommentDate(LocalDate.now());
        commentRepository.save(comment);
        return true;
    }

    public int updateComment(Integer id, Comment comment){
        Comment old = commentRepository.findCommentById(id);
        if(old == null)
            return -1; //comment not found
        if(!old.getUserId().equals(comment.getUserId()))
            return -2; //access denied
        if(!old.getPostId().equals(comment.getPostId()))
            return -3; //can't update the post of the comment, try to delete from this post and add for that post

        old.setContent(comment.getContent());
        commentRepository.save(old);
        return 1;
    }

    public int deleteComment(Integer userId, Integer id){
        Comment comment = commentRepository.findCommentById(id);
        if(comment == null)
            return -1;
        if(!comment.getUserId().equals(userId))
            return -2;
        commentRepository.delete(comment);
        return 1;
    }

    public List<Comment> getCommentOfPost(Integer postId){
        return commentRepository.findCommentsByPostId(postId);
    }

    public List<Comment> getCommentsOfUser(Integer userId){
        return commentRepository.findCommentsByUserId(userId);
    }
}
