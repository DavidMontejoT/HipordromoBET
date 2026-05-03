package com.hipodromo.controller;

import com.hipodromo.model.Bet;
import com.hipodromo.model.Horse;
import com.hipodromo.model.RaceResult;
import com.hipodromo.service.RaceService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RaceController {

    private final RaceService raceService;

    public RaceController(RaceService raceService) {
        this.raceService = raceService;
    }

    @GetMapping("/horses")
    public ResponseEntity<List<Horse>> getHorses() {
        return ResponseEntity.ok(raceService.getHorses());
    }

    @PostMapping("/race")
    public ResponseEntity<RaceResult> runRace(@RequestBody(required = false) Bet bet) {
        return ResponseEntity.ok(raceService.runRace(bet));
    }
}
