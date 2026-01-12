import React from 'react';
import './CalculatorDisplay.css';

const CalculatorDisplay = ({ value, operation, loading, error }) => {
  return (
    <div className="calculator-display">
      {operation && (
        <div className="operation-indicator">
          {operation}
        </div>
      )}
      <div className={`display-value ${error ? 'error' : ''}`}>
        {loading ? (
          <div className="loading-spinner">
            <div className="spinner"></div>
            Calculating...
          </div>
        ) : (
          value
        )}
      </div>
      {error && (
        <div className="error-message">
          {error}
        </div>
      )}
    </div>
  );
};

export default CalculatorDisplay;