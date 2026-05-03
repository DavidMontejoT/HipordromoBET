package com.hipodromo.service;

import com.hipodromo.model.Bet;
import com.hipodromo.model.Horse;
import com.hipodromo.model.RaceResult;
import com.hipodromo.model.RaceResult.BetResult;
import com.hipodromo.model.RaceResult.HorseResult;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RaceService {

    private final List<Horse> horses = new ArrayList<>();

    public RaceService() {
        horses.add(new Horse(1L, "Relámpago",     "#DC2626", 2.0));
        horses.add(new Horse(2L, "Tormenta",      "#2563EB", 3.5));
        horses.add(new Horse(3L, "Huracán",       "#7C3AED", 4.0));
        horses.add(new Horse(4L, "Torbellino",    "#059669", 5.0));
        horses.add(new Horse(5L, "Centella",      "#D97706", 6.0));
        horses.add(new Horse(6L, "Vendaval",      "#DB2777", 8.0));
    }

    public List<Horse> getHorses() {
        return new ArrayList<>(horses);
    }

    public Horse getHorse(Long id) {
        return horses.stream()
                .filter(h -> h.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public RaceResult runRace(Bet bet) {
        Random rng = new Random();

        List<HorseResult> standings = horses.stream()
                .map(h -> new HorseResult(
                        h.getId(),
                        h.getName(),
                        h.getColor(),
                        0,
                        40.0 + rng.nextDouble() * 20.0
                ))
                .collect(Collectors.toList());

        Collections.shuffle(standings, rng);

        List<HorseResult> ordered = new ArrayList<>(standings);
        ordered.sort((a, b) -> {
            if (a.getTime() != b.getTime()) return Double.compare(a.getTime(), b.getTime());
            return Integer.compare(a.getPosition(), b.getPosition());
        });

        for (int i = 0; i < ordered.size(); i++) {
            ordered.get(i).setPosition(i + 1);
        }

        HorseResult winner = ordered.get(0);

        boolean won = bet != null && bet.getHorseId().equals(winner.getHorseId());
        double payout = 0;

        if (won) {
            Horse pickedHorse = getHorse(bet.getHorseId());
            if (pickedHorse != null) {
                payout = bet.getAmount() * pickedHorse.getOdds();
            }
        }

        BetResult betResult = new BetResult(won, payout, winner.getHorseId(), winner.getName());

        return new RaceResult(ordered, betResult);
    }
}
