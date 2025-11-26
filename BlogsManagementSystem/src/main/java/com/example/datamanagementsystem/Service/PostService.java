package com.example.datamanagementsystem.Service;

import com.example.datamanagementsystem.Model.Category;
import com.example.datamanagementsystem.Model.Post;
import com.example.datamanagementsystem.Model.User;
import com.example.datamanagementsystem.Repository.CategoryRepository;
import com.example.datamanagementsystem.Repository.PostRepository;
import com.example.datamanagementsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public List<Post> getAllPosts(){
        return postRepository.findAll();
    }

    public int addPost(Post post){
        Category category = categoryRepository.findCategoryById(post.getCategoryId());
        if(category == null) return -1; //category not found

        User user = userRepository.findUserById(post.getUserId());
        if(user == null) return -2; //user not found

        post.setPublishDate(LocalDate.now());
        postRepository.save(post);
        return 1;
    }

    public int updatePost(Integer id, Post post){
        Post old = postRepository.findPostById(id);
        if(old == null)
            return -1; //post not found

        User user = userRepository.findUserById(post.getUserId());
        if(user == null)
            return -2; //user not found

        if(!post.getUserId().equals(old.getUserId()))
            return -3; //access denied

        Category category = categoryRepository.findCategoryById(post.getCategoryId());
        if(category == null)
            return -4; //category not found

        old.setTitle(post.getTitle());
        old.setContent(post.getContent());
        old.setCategoryId(post.getCategoryId());
        postRepository.save(old);
        return 1;
    }

    public int deletePost(Integer userId, Integer id){
        Post post = postRepository.findPostById(id);
        if(post == null)
            return -1; //post not found
        if(!userId.equals(post.getUserId()))
            return -2; //access denied

        postRepository.delete(post);
        return 1;
    }

    public List<Post> getPostsOfCategory(Integer categoryId){
        return postRepository.findPostsByCategoryIdOrderByPublishDateDesc(categoryId);
    }

    public List<Post> searchPost(String keyword){
        return postRepository.searchPostsByTitleContainingOrContentContainingOrderByPublishDateDesc(keyword,keyword);
    }

    public List<Post> getPostsOfUser(Integer userId){
        return postRepository.findPostsByUserIdOrderByPublishDateDesc(userId);
    }

    public List<Post> getPostOfUserInSpecificCategory(Integer userId, Integer categoryId){
        return postRepository.findPostsByUserIdAndCategoryIdOrderByPublishDateDesc(userId,categoryId);
    }

    public List<Post> getPostOfCategoryInLastYear(Integer categoryId){
        return postRepository.findPostsByCategoryIdAndPublishDateBetweenOrderByPublishDateDesc(categoryId,LocalDate.now().minusYears(1),LocalDate.now());
    }

    public List<Post> searchInPostsOfUser(Integer userId, String keyword){
        return postRepository.searchPostsByUserIdAndTitleContainingOrUserIdAndContentContaining(userId,keyword,userId,keyword);
    }
}
