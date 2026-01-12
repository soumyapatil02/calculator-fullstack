import React from 'react';
import './HistoryPanel.css';

const HistoryPanel = ({ history, onClear }) => {
  return (
    <div className="history-panel">
      <div className="history-header">
        <h3>History</h3>
        {history.length > 0 && (
          <button className="clear-history-btn" onClick={onClear}>
            Clear
          </button>
        )}
      </div>
      <div className="history-list">
        {history.length === 0 ? (
          <div className="no-history">No calculations yet</div>
        ) : (
          history.map((entry, index) => (
            <div key={index} className="history-item">
              <div className="history-expression">{entry.expression}</div>
              <div className="history-result">= {entry.result}</div>
              <div className="history-timestamp">{entry.timestamp}</div>
            </div>
          ))
        )}
      </div>
    </div>
  );
};

export default HistoryPanel;