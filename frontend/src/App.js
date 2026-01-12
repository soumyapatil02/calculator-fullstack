import React, { useState } from 'react';
import './App.css';
import CalculatorDisplay from './components/CalculatorDisplay';
import CalculatorButtons from './components/CalculatorButtons';
import HistoryPanel from './components/HistoryPanel';
import { calculateExpression } from './services/calculatorService';

function App() {
  const [display, setDisplay] = useState('0');
  const [previousValue, setPreviousValue] = useState(null);
  const [operation, setOperation] = useState(null);
  const [waitingForOperand, setWaitingForOperand] = useState(false);
  const [history, setHistory] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const handleNumber = (num) => {
    if (waitingForOperand) {
      setDisplay(String(num));
      setWaitingForOperand(false);
    } else {
      setDisplay(display === '0' ? String(num) : display + num);
    }
    setError(null);
  };

  const handleDecimal = () => {
    if (waitingForOperand) {
      setDisplay('0.');
      setWaitingForOperand(false);
    } else if (display.indexOf('.') === -1) {
      setDisplay(display + '.');
    }
  };

  const handleOperation = (nextOperation) => {
    const inputValue = parseFloat(display);

    if (previousValue === null) {
      setPreviousValue(inputValue);
    } else if (operation) {
      performCalculation(operation, previousValue, inputValue);
      return;
    }

    setWaitingForOperand(true);
    setOperation(nextOperation);
  };

  const performCalculation = async (op, prev, current) => {
    setLoading(true);
    setError(null);

    try {
      const result = await calculateExpression(prev, current, op);
      
      const historyEntry = {
        expression: `${prev} ${getOperationSymbol(op)} ${current}`,
        result: result.result,
        timestamp: new Date().toLocaleString()
      };

      setHistory([historyEntry, ...history]);
      setDisplay(String(result.result));
      setPreviousValue(result.result);
      setOperation(null);
      setWaitingForOperand(true);
    } catch (err) {
      setError(err.message || 'Calculation error');
      setDisplay('Error');
      setPreviousValue(null);
      setOperation(null);
    } finally {
      setLoading(false);
    }
  };

  const handleEquals = () => {
    const inputValue = parseFloat(display);

    if (previousValue !== null && operation) {
      performCalculation(operation, previousValue, inputValue);
    }
  };

  const handleClear = () => {
    setDisplay('0');
    setPreviousValue(null);
    setOperation(null);
    setWaitingForOperand(false);
    setError(null);
  };

  const handleClearEntry = () => {
    setDisplay('0');
    setWaitingForOperand(false);
  };

  const handleBackspace = () => {
    if (!waitingForOperand && display.length > 1) {
      setDisplay(display.slice(0, -1));
    } else {
      setDisplay('0');
    }
  };

  const clearHistory = () => {
    setHistory([]);
  };

  const getOperationSymbol = (op) => {
    const symbols = {
      'ADD': '+',
      'SUBTRACT': '-',
      'MULTIPLY': '×',
      'DIVIDE': '÷',
      'MODULO': '%',
      'POWER': '^'
    };
    return symbols[op] || op;
  };

  return (
    <div className="App">
      <div className="calculator-container">
        <div className="calculator-main">
          <h1 className="app-title">Calculator API</h1>
          <CalculatorDisplay 
            value={display} 
            operation={operation ? getOperationSymbol(operation) : ''} 
            loading={loading}
            error={error}
          />
          <CalculatorButtons
            onNumber={handleNumber}
            onOperation={handleOperation}
            onEquals={handleEquals}
            onClear={handleClear}
            onClearEntry={handleClearEntry}
            onDecimal={handleDecimal}
            onBackspace={handleBackspace}
            disabled={loading}
          />
        </div>
        <HistoryPanel 
          history={history} 
          onClear={clearHistory}
        />
      </div>
    </div>
  );
}

export default App;