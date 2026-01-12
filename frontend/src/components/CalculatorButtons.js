import React from 'react';
import './CalculatorButtons.css';

const CalculatorButtons = ({ 
  onNumber, 
  onOperation, 
  onEquals, 
  onClear, 
  onClearEntry,
  onDecimal, 
  onBackspace,
  disabled 
}) => {
  const buttons = [
    { label: 'C', action: onClear, className: 'btn-clear' },
    { label: 'CE', action: onClearEntry, className: 'btn-clear' },
    { label: '⌫', action: onBackspace, className: 'btn-operation' },
    { label: '÷', action: () => onOperation('DIVIDE'), className: 'btn-operation' },
    
    { label: '7', action: () => onNumber(7), className: 'btn-number' },
    { label: '8', action: () => onNumber(8), className: 'btn-number' },
    { label: '9', action: () => onNumber(9), className: 'btn-number' },
    { label: '×', action: () => onOperation('MULTIPLY'), className: 'btn-operation' },
    
    { label: '4', action: () => onNumber(4), className: 'btn-number' },
    { label: '5', action: () => onNumber(5), className: 'btn-number' },
    { label: '6', action: () => onNumber(6), className: 'btn-number' },
    { label: '-', action: () => onOperation('SUBTRACT'), className: 'btn-operation' },
    
    { label: '1', action: () => onNumber(1), className: 'btn-number' },
    { label: '2', action: () => onNumber(2), className: 'btn-number' },
    { label: '3', action: () => onNumber(3), className: 'btn-number' },
    { label: '+', action: () => onOperation('ADD'), className: 'btn-operation' },
    
    { label: '%', action: () => onOperation('MODULO'), className: 'btn-number' },
    { label: '0', action: () => onNumber(0), className: 'btn-number' },
    { label: '.', action: onDecimal, className: 'btn-number' },
    { label: '=', action: onEquals, className: 'btn-equals' },
  ];

  return (
    <div className="calculator-buttons">
      {buttons.map((btn, index) => (
        <button
          key={index}
          className={`calc-btn ${btn.className}`}
          onClick={btn.action}
          disabled={disabled}
        >
          {btn.label}
        </button>
      ))}
    </div>
  );
};

export default CalculatorButtons;