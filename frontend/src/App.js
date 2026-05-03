import React, { useState, useEffect, useCallback } from 'react';
import RaceTrack from './components/RaceTrack';
import BetPanel from './components/BetPanel';
import Results from './components/Results';
import './App.css';

const API = 'http://localhost:8080/api';

export default function App() {
  const [horses, setHorses] = useState([]);
  const [selectedHorse, setSelectedHorse] = useState(null);
  const [betAmount, setBetAmount] = useState(100);
  const [racing, setRacing] = useState(false);
  const [result, setResult] = useState(null);
  const [winner, setWinner] = useState(null);

  useEffect(() => {
    fetch(`${API}/horses`)
      .then((r) => r.json())
      .then(setHorses);
  }, []);

  const startRace = useCallback(async () => {
    if (racing) return;
    setRacing(true);
    setResult(null);
    setWinner(null);

    const body = selectedHorse
      ? { horseId: selectedHorse.id, amount: betAmount }
      : null;

    const res = await fetch(`${API}/race`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: selectedHorse ? JSON.stringify(body) : null,
    });
    const data = await res.json();

    let idx = 0;
    const step = () => {
      if (idx >= data.standings.length) {
        setRacing(false);
        setResult(data);
        setWinner(data.standings[0]);
        return;
      }
      setWinner(data.standings[idx]);
      idx++;
      setTimeout(step, idx === 1 ? 100 : 750);
    };
    step();
  }, [racing, selectedHorse, betAmount]);

  const reset = () => {
    setWinner(null);
    setResult(null);
  };

  return (
    <div className="app">
      <header className="header">
        <h1>Hipódromo BET</h1>
        <p>Elegí tu caballo, apostá y corré la carrera</p>
      </header>

      <BetPanel
        horses={horses}
        selectedHorse={selectedHorse}
        onSelect={setSelectedHorse}
        betAmount={betAmount}
        onAmountChange={setBetAmount}
        onRace={startRace}
        disabled={racing}
      />

      <RaceTrack horses={horses} winner={winner} racing={racing} />

      {result && !racing && (
        <Results result={result} onReset={reset} />
      )}
    </div>
  );
}
