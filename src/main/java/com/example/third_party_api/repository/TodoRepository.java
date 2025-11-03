
  package com.example.third_party_api.repository;
  
  import org.springframework.data.jpa.repository.JpaRepository;
  
  import com.example.third_party_api.model.Todo;
  
  public interface TodoRepository extends JpaRepository<Todo, Integer> {
  
  }
 