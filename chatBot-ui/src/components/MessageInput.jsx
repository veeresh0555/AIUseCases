import { useState } from "react";
import { FiSend } from "react-icons/fi";

export default function MessageInput({ onSend }) {

  const [text, setText] = useState("");

  const handleSend = () => {

    if (!text.trim()) return;

    onSend(text);

    setText("");
  };

  const handleKeyDown = (e) => {

    if (e.key === "Enter") {
      handleSend();
    }
  };

  return (

    <div style={styles.container}>

      <input
        style={styles.input}
        value={text}
        placeholder="Message..."
        onChange={(e) => setText(e.target.value)}
        onKeyDown={handleKeyDown}
      />

      <button
        style={{
          ...styles.button,
          opacity: text.trim() ? 1 : 0.5,
          cursor: text.trim() ? "pointer" : "not-allowed",
        }}
        onClick={handleSend}
        disabled={!text.trim()}
      >
        <FiSend size={18} />
      </button>

    </div>
  );
}

const styles = {

  container: {
    display: "flex",
    alignItems: "center",
    padding: "10px",
    borderTop: "1px solid #e5e7eb",
    background: "#fff",
    gap: "8px",
  },

  input: {
    flex: 1,
    padding: "10px 12px",
    fontSize: "14px",
    borderRadius: "10px",
    border: "1px solid #ddd",
    outline: "none",
  },

  button: {
    width: "40px",
    height: "40px",
    borderRadius: "10px",
    border: "none",
    backgroundColor: "#2563eb",
    color: "#fff",
    display: "flex",
    alignItems: "center",
    justifyContent: "center",
    transition: "0.2s",
  },
};