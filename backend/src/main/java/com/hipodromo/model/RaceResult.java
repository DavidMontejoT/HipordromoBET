package com.hipodromo.model;

import java.util.List;

public class RaceResult {

    private List<HorseResult> standings;
    private BetResult betResult;

    public RaceResult() {}

    public RaceResult(List<HorseResult> standings, BetResult betResult) {
        this.standings = standings;
        this.betResult = betResult;
    }

    public List<HorseResult> getStandings() { return standings; }
    public void setStandings(List<HorseResult> standings) { this.standings = standings; }

    public BetResult getBetResult() { return betResult; }
    public void setBetResult(BetResult betResult) { this.betResult = betResult; }

    public static class HorseResult {
        private Long horseId;
        private String name;
        private String color;
        private int position;
        private double time;

        public HorseResult() {}

        public HorseResult(Long horseId, String name, String color, int position, double time) {
            this.horseId = horseId;
            this.name = name;
            this.color = color;
            this.position = position;
            this.time = time;
        }

        public Long getHorseId() { return horseId; }
        public void setHorseId(Long horseId) { this.horseId = horseId; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getColor() { return color; }
        public void setColor(String color) { this.color = color; }

        public int getPosition() { return position; }
        public void setPosition(int position) { this.position = position; }

        public double getTime() { return time; }
        public void setTime(double time) { this.time = time; }
    }

    public static class BetResult {
        private boolean won;
        private double payout;
        private Long winnerHorseId;
        private String winnerName;

        public BetResult() {}

        public BetResult(boolean won, double payout, Long winnerHorseId, String winnerName) {
            this.won = won;
            this.payout = payout;
            this.winnerHorseId = winnerHorseId;
            this.winnerName = winnerName;
        }

        public boolean isWon() { return won; }
        public void setWon(boolean won) { this.won = won; }

        public double getPayout() { return payout; }
        public void setPayout(double payout) { this.payout = payout; }

        public Long getWinnerHorseId() { return winnerHorseId; }
        public void setWinnerHorseId(Long winnerHorseId) { this.winnerHorseId = winnerHorseId; }

        public String getWinnerName() { return winnerName; }
        public void setWinnerName(String winnerName) { this.winnerName = winnerName; }
    }
}
