package com.example.controller;

import com.example.models.Item;
import com.example.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

//@RestController
@Controller
public class MainController {

    @Autowired
    private ItemRepository itemRepository;

    // Create
    @GetMapping("/")
    public String index(Model model) {
        Iterable<Item> items = itemRepository.findAll();
        model.addAttribute("items", items);
        return "index";
    }
    @PostMapping("/item/add")
    public String add(@RequestParam String title,
                      @RequestParam String description,
                      @RequestParam(required = false) boolean important){
        Item item = new Item();
        item.setTitle(title);
        item.setDescription(description);
        item.setImportant(important);
        itemRepository.save(item);
        return "redirect:/";
    }
    // DELETE
    @GetMapping("/item/delete/{id}")
    public String delete(@PathVariable Long id){
        itemRepository.deleteById(id);
        return "redirect:/";
    }

    //UPDATE
    @GetMapping("/item/edit/{id}")
    public String update(@PathVariable Long id,Model model){
        Item item = itemRepository.findById(id).orElseThrow();
        model.addAttribute("item", item);
        return "edit";
    }
    @PostMapping("/item/edit/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam String description,
                         @RequestParam(required = false) boolean completed,
                         @RequestParam(required = false, defaultValue = "false") boolean important){
        Item item = itemRepository.findById(id).orElseThrow(); // ✅ берём старый
        item.setTitle(title);
        item.setDescription(description);
        item.setImportant(important);
        item.setCompleted(completed); // 👈 вот это
        itemRepository.save(item);
        return "redirect:/";
    }



    @GetMapping("/about-us")
    public String about(@RequestParam(name = "userName", required = false, defaultValue = "SAPDUDE") String userName, Model model) {
        model.addAttribute("name", userName);
        return "about";
    }


}
