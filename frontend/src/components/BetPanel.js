import React from 'react';

export default function BetPanel({
  horses,
  selectedHorse,
  onSelect,
  betAmount,
  onAmountChange,
  onRace,
  disabled,
}) {
  return (
    <div className="bet-panel">
      <div className="horse-select">
        <label>Caballo</label>
        <select
          value={selectedHorse?.id ?? ''}
          onChange={(e) => {
            const id = Number(e.target.value);
            onSelect(horses.find((h) => h.id === id) || null);
          }}
          disabled={disabled}
        >
          <option value="">Sin apuesta (solo mirar)</option>
          {horses.map((h) => (
            <option key={h.id} value={h.id}>
              {h.name} (x{h.odds})
            </option>
          ))}
        </select>
      </div>

      <div className="amount-input">
        <label>Monto ($)</label>
        <input
          type="number"
          min="10"
          max="10000"
          value={betAmount}
          onChange={(e) => onAmountChange(Number(e.target.value))}
          disabled={disabled}
        />
      </div>

      <button className="btn-race" onClick={onRace} disabled={disabled}>
        {disabled ? 'Corriendo...' : '¡Correr!'}
      </button>
    </div>
  );
}
