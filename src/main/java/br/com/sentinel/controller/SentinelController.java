package br.com.sentinel.controller;


import br.com.sentinel.model.Sentinel;
import br.com.sentinel.service.SentinelService;
import org.springframework.stereotype.*;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;


@Tag(name="Sentinel", description="Employeer Sentinel")
@RestController
@RequestMapping("/sentinel")
public class SentinelController {

    private final SentinelService sentinelService;

    public SentinelController(SentinelService sentinelService) {
        this.sentinelService = sentinelService;
    }

    @PostMapping
    public Sentinel save(@RequestBody Sentinel sentinel) {
        return sentinelService.save(sentinel);
    }
    @GetMapping
    public List<Sentinel> findAll() {
        return sentinelService.findAllSentinels();
    }
    @GetMapping("/{id}")
    public Sentinel findById(@PathVariable long id) {
        return sentinelService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable long id) {
        sentinelService.delete(id);
    }

    @PutMapping("/{id}")
    public Sentinel update(@PathVariable long id, @RequestBody Sentinel sentinel) {
        return sentinelService.update(id, sentinel);
    }

}
