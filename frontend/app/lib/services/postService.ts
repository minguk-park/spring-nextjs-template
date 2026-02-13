import { fetchApi } from "../api";
import { Post, Comment, PageData } from "../types";

export async function getPosts(size: number = 10) {
  return fetchApi<PageData<Post>>(`/api/posts?size=${size}`);
}

export async function getPost(id: string) {
  return fetchApi<Post>(`/api/posts/${id}`);
}

export async function getComments(postId: string) {
  return fetchApi<Comment[]>(`/api/posts/${postId}/comments`);
}
