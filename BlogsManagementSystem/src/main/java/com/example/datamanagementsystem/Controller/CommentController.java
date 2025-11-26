package com.example.datamanagementsystem.Controller;

import Api.ApiResponse;
import com.example.datamanagementsystem.Model.Comment;
import com.example.datamanagementsystem.Service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/comments")
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllComments(){
        return ResponseEntity.status(HttpStatus.OK).body(commentService.getAllComments());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addComment(@RequestBody @Valid Comment comment, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        commentService.addComment(comment);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("comment added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateComment(@PathVariable Integer id, @RequestBody @Valid Comment comment, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        int status = commentService.updateComment(id, comment);
        if(status == -1)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("comment not found"));
        if(status == -2)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("access denied"));
        if(status == -3)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("can't update the post of the comment, try to delete from this post and add for the new post"));

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("comment updated successfully"));
    }

    @DeleteMapping("/delete/{userId}/{id}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer userId, @PathVariable Integer id){
        int status = commentService.deleteComment(userId, id);
        if(status == -1)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("comment not found"));
        if(status == -2)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("access denied"));
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("comment deleted successfully"));
    }

    //-------------------extra-----------
    @GetMapping("/get-post/{postId}")
    public ResponseEntity<?> getCommentsOfPost(@PathVariable Integer postId){
        List<Comment> comments = commentService.getCommentOfPost(postId);
        if(comments.isEmpty()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("No posts found"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(comments);
    }

    @GetMapping("/get-user/{userId}")
    public ResponseEntity<?> getCommentsOfUser(@PathVariable Integer userId){
        List<Comment> comments = commentService.getCommentsOfUser(userId);
        if(comments.isEmpty()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("No posts found"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(comments);
    }
}
