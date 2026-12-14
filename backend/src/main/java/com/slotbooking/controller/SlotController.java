package com.slotbooking.controller;
import java.security.Principal;
import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.slotbooking.dto.CreateSlotRequest;
import com.slotbooking.model.Slot;
import com.slotbooking.service.SlotService;

import jakarta.validation.Valid;
@RestController @RequestMapping("/api/slots") public class SlotController {
 private final SlotService service;public SlotController(SlotService service){this.service=service;}
 @GetMapping public List<Slot> available(){return service.available();}
 @GetMapping("/all") @PreAuthorize("hasRole('MANAGER')") public List<Slot> all(){return service.all();}
 @PostMapping @PreAuthorize("hasRole('MANAGER')") public Slot create(@Valid @RequestBody CreateSlotRequest r,Principal p){return service.create(r,p.getName());}
 @PatchMapping("/{id}/availability") @PreAuthorize("hasRole('MANAGER')") public Slot availability(@PathVariable String id,@RequestParam boolean active){return service.setActive(id,active);}
}
