import React from 'react';

export default function RaceTrack({ horses, winner, racing }) {
  return (
    <div className="race-track">
      <h2>Pista de Carreras</h2>
      <div className="lanes">
        {horses.map((h) => {
          const isWinner = winner && winner.horseId === h.id;
          const progress = racing
            ? isWinner
              ? 100
              : 20 + Math.random() * 75
            : 0;

          return (
            <div key={h.id} className="lane">
              <div
                className="horse-dot"
                style={{
                  background: h.color,
                  transform: `translateX(${progress * 4}%)`,
                  boxShadow: isWinner && racing
                    ? `0 0 16px ${h.color}`
                    : undefined,
                }}
              >
                {h.id}
              </div>
              <div className="track-line">
                <div
                  className="track-progress"
                  style={{
                    width: `${isWinner ? 100 : 0}%`,
                    background: h.color,
                  }}
                />
              </div>
              <span className="finish-flag">{isWinner ? '\u{1F3C1}' : ''}</span>
            </div>
          );
        })}
      </div>
    </div>
  );
}
