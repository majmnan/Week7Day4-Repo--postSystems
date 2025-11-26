package com.example.datamanagementsystem.Controller;

import Api.ApiResponse;
import com.example.datamanagementsystem.Model.Post;
import com.example.datamanagementsystem.Service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/posts")
public class PostController {

    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllPosts(){
        return ResponseEntity.status(HttpStatus.OK).body(postService.getAllPosts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addPost(@RequestBody @Valid Post post, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));

        int status = postService.addPost(post);

        if(status == -1)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Category not found"));
        if(status == -2)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User not found"));

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("post added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePost(@PathVariable Integer id, @RequestBody @Valid Post post, Errors errors){
        if(errors.hasErrors())
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));

        int status = postService.updatePost(id, post);

        if(status == -1)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("post not found"));
        if(status == -2)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User not found"));
        if(status == -3)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("access denied"));
        if(status == -4)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Category not found"));

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("post updated successfully"));
    }


    @DeleteMapping("/delete/{userId}/{id}")
    public ResponseEntity<?> deletePost(@PathVariable Integer userId, @PathVariable Integer id){
        int status = postService.deletePost(userId, id);

        if(status == -1)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("post not found"));
        if(status == -2)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("access denied"));

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("post deleted successfully"));
    }


    //=------------Extra------------------------------
    @GetMapping("/get-by-category/{categoryId}")
    public ResponseEntity<?> getPostsByCategory(@PathVariable Integer categoryId){
        List<Post> posts = postService.getPostsOfCategory(categoryId);
        if(posts.isEmpty())
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("No posts"));
        return ResponseEntity.status(HttpStatus.OK).body(posts);
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<?> searchPost(@PathVariable String keyword){
        List<Post> posts = postService.searchPost(keyword);
        if(posts.isEmpty())
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("No posts"));
        return ResponseEntity.status(HttpStatus.OK).body(posts);
    }

    @GetMapping("/get-by-user/{userId}")
    public ResponseEntity<?> getPostOfUser(@PathVariable Integer userId){
        List<Post> posts = postService.getPostsOfUser(userId);
        if(posts.isEmpty())
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("No posts"));
        return ResponseEntity.status(HttpStatus.OK).body(posts);
    }

    @GetMapping("/get-by-user-category/{userId}/{categoryId}")
    public ResponseEntity<?> getPostOfUser(@PathVariable Integer userId, @PathVariable Integer categoryId){
        List<Post> posts = postService.getPostOfUserInSpecificCategory(userId, categoryId);
        if(posts.isEmpty())
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("No posts"));
        return ResponseEntity.status(HttpStatus.OK).body(posts);
    }

    @GetMapping("/get-category-last-year/{categoryId}")
    public ResponseEntity<?> getPostInCategoryLastYear(@PathVariable Integer categoryId){
        List<Post> posts = postService.getPostOfCategoryInLastYear(categoryId);
        if(posts.isEmpty())
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("No posts"));
        return ResponseEntity.status(HttpStatus.OK).body(posts);
    }

    @GetMapping("/search-of-user/{userId}/{keyword}")
    public ResponseEntity<?> searchInPostsOfUser(@PathVariable Integer userId ,@PathVariable String keyword){
        List<Post> posts = postService.searchInPostsOfUser(userId, keyword);
        if(posts.isEmpty())
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("No posts"));
        return ResponseEntity.status(HttpStatus.OK).body(posts);
    }
}


