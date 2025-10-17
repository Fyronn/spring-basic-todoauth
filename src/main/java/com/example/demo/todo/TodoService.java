package com.example.demo.todo;
import com.example.demo.todo.dto.TodoCreateReq;
import com.example.demo.todo.dto.TodoMapper;
import com.example.demo.todo.dto.TodoResp;
import com.example.demo.todo.dto.TodoUpdateReq;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.net.Authenticator;
import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;




@Service
public class TodoService {

    private final TodoRepository repo;

    public TodoService (TodoRepository repo) {
        this.repo = repo;
    }


    private String currentUser(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth.getName();
    }

    public List<TodoResp> list(){
        String owner = currentUser();
        return repo.findAllByOwnerOrderByCreatedAtDesc(owner).stream().map(TodoMapper::todoResp).toList();
    }

    public TodoResp get(Long id){
        String Owner = currentUser();

        Todo t = repo.findByIdAndOwner(id,Owner)
                .orElseThrow(()->new RuntimeException("Todo not found: " + id));

        return TodoMapper.todoResp(t);

    }

    @Transactional
    public TodoResp create(TodoCreateReq req){
        String owner = currentUser();
        Todo t = new Todo();
        t.setTitle(req.getTitle());
        t.setOwner(owner);
        t = repo.save(t);
        return TodoMapper.todoResp(t);
    }

    @Transactional
    public TodoResp update(Long id, TodoUpdateReq req){
        String owner = currentUser();
        Todo t = repo.findByIdAndOwner(id, owner)
                .orElseThrow(() -> new RuntimeException("Todo not found: " + id));


        if (req.getTitle() != null) {
            t.setTitle(req.getTitle());
        }
        if (req.getDone() != null) {
            t.setDone(req.getDone());
        }
        t = repo.save(t);
        return TodoMapper.todoResp(t);
    }

    @Transactional
    public void delete(Long id){
        String owner = currentUser();
        boolean ok = repo.existsByIdAndOwner(id, owner);
        if (!ok) throw new RuntimeException("Todo not found: " + id);
        repo.deleteByIdAndOwner(id, owner);
    }




}
