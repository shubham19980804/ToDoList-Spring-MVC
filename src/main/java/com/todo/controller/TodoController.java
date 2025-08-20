package com.todo.controller;

import com.todo.model.Todo;
import com.todo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class TodoController {
    @Autowired
    private TodoService service;
      
    
    @GetMapping({"/", "/ViewTodoList"})
    public String viewAllTodoItems(Model model, @ModelAttribute("message") String message) {
        model.addAttribute("list", service.getAllTodoItems());
        model.addAttribute("msg", message);
        return "ViewTodoList";
    }

    @GetMapping("/updateTodoStatus/{id}")
    public String updateTodoStatus(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (service.updateStatus(id)) {
            redirectAttributes.addFlashAttribute("message", "Update Success");
            return "redirect:/ViewTodoList";
            //return "ViewTodoList";
        }
        redirectAttributes.addFlashAttribute("message", "Update Failure");
        return "redirect:/ViewTodoList";
    }

    @GetMapping("/EditToDoItem/{id}")
    public String editTodoItem(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Todo todo = service.getTodoItemById(id);
        System.out.println("ID"+id);
        if (todo == null) {
            redirectAttributes.addFlashAttribute("message", "Item not found");
            return "redirect:/ViewTodoList";
        }
        model.addAttribute("todo", todo);
        return "EditToDoItem";
    }
    
    @GetMapping("/AddTodoItem")
    public String addTodoItem(Model model) {
        model.addAttribute("todo", new Todo());
        return "AddTodoItem";
    }

    @PostMapping("/saveTodoItem")
    public String saveTodoItem(Todo todo, RedirectAttributes redirectAttributes) {
        if (service.saveOrUpdateTodoItem(todo)) {
            redirectAttributes.addFlashAttribute("message", "Save Success");
            return "redirect:/ViewTodoList";
        }
        redirectAttributes.addFlashAttribute("message", "Save Failure");
        return "redirect:/ViewTodoList";
    }

   

    @PostMapping("/EditSaveTodoItem")
    public String editSaveTodoItem(Todo todo, RedirectAttributes redirectAttributes) {
        if (service.saveOrUpdateTodoItem(todo)) {
            redirectAttributes.addFlashAttribute("message", "Edit Success");
            return "redirect:/ViewTodoList";
        }
        redirectAttributes.addFlashAttribute("message", "Edit Failure");
        return "redirect:/EditTodoItem/" + todo.getId();
    }

    @GetMapping("/DeleteTodoItem/{id}")
    public String deleteTodoItem(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (service.deleteTodoItem(id)) {
            redirectAttributes.addFlashAttribute("message", "Delete Success");
        } else {
            redirectAttributes.addFlashAttribute("message", "Delete Failure");
        }
        return "redirect:/ViewTodoList";
    }
}
