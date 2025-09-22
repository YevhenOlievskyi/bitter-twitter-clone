package yevhen.mapper;

import yevhen.dto.post.RequestPostDto;
import yevhen.dto.post.ResponsePostDto;
import yevhen.entity.Post;

import java.util.List;

public class PostMapper {
    public static RequestPostDto mapToDto(Post post) {
        return new RequestPostDto(post.getName(),
                post.getTextPost());
    }

    public static List<ResponsePostDto> mapToListResponse(List<Post> posts,List<ResponsePostDto> responsePostDtos) {
        for(Post post : posts){
            responsePostDtos.add(mapToResponse(post));
        }
        return responsePostDtos;
    }
    public static ResponsePostDto mapToResponse(Post post) {
        return ResponsePostDto.builder()
                .name(post.getName())
                .textPost(post.getTextPost())
                .postStatus(post.getPostStatus())
                .createAt(post.getCreateAt())
                .build();
    }
    public static Post mapToEntity(RequestPostDto postDto) {
        return Post.builder()
                .name(postDto.getName())
                .textPost(postDto.getTextPost())
                .build();
    }
}
