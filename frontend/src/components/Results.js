import React from 'react';

export default function Results({ result, onReset }) {
  const { standings, betResult } = result;

  const verdict = betResult
    ? betResult.won
      ? 'win'
      : 'lose'
    : 'no-bet';

  const message = betResult
    ? betResult.won
      ? `¡Ganaste $${betResult.payout.toFixed(2)}!`
      : `Perdiste. Ganó ${betResult.winnerName}.`
    : `Ganó ${standings[0].name}. ¡La próxima apostá!`;

  return (
    <div className="results">
      <h2>Resultados</h2>

      <div className={`verdict ${verdict}`}>{message}</div>

      <div className="standings">
        {standings.map((h, i) => (
          <div key={h.horseId} className="standing-row">
            <span className="standing-pos">
              {i === 0 ? '\u{1F3C6}' : `#${i + 1}`}
            </span>
            <span
              className="standing-color"
              style={{ background: h.color }}
            />
            <span className="standing-name">{h.name}</span>
            <span className="standing-time">{h.time.toFixed(2)}s</span>
          </div>
        ))}
      </div>

      <button className="btn-reset" onClick={onReset}>
        Nueva Carrera
      </button>
    </div>
  );
}
