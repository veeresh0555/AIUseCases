import { useState } from "react";
import { FaRobot } from "react-icons/fa";

import MessageList from "./MessageList";
import MessageInput from "./MessageInput";

import { askQuestion } from "../api/chatApi";

export default function ChatBox() {

  const [isOpen, setIsOpen] = useState(false);

  const [messages, setMessages] = useState([
    {
      role: "bot",
      text: "Hi! How are you? How can I help you?",
    },
  ]);

  const [loading, setLoading] = useState(false);

  const sendMessage = async (text) => {

    if (!text.trim()) return;

    // Add user message
    const userMessage = {
      role: "user",
      text,
    };

    setMessages((prev) => [...prev, userMessage]);

    // Start loading
    setLoading(true);

    try {

      const response = await askQuestion(text);

      const botMessage = {
        role: "bot",
        text: response.success
          ? response.data
          : response.message || "Something went wrong",
      };

      setMessages((prev) => [...prev, botMessage]);

    } catch (error) {

      setMessages((prev) => [
        ...prev,
        {
          role: "bot",
          text: "Unable to connect to server.",
        },
      ]);

    } finally {

      setLoading(false);
    }
  };

  return (
    <>
      {/* Floating Chat Button */}
      <button
        style={styles.chatButton}
        onClick={() => setIsOpen(!isOpen)}
      >
        <FaRobot size={28} />
      </button>

      {/* Chat Window */}
      {isOpen && (
        <div style={styles.chatContainer}>

          {/* Header */}
          <div style={styles.header}>

            <span>WALK Chatbot AI Assistant</span>

            <button
              style={styles.closeButton}
              onClick={() => setIsOpen(false)}
            >
              ×
            </button>

          </div>

          {/* Messages */}
          <MessageList
            messages={messages}
            loading={loading}
          />

          {/* Input */}
          <MessageInput onSend={sendMessage} />

        </div>
      )}
    </>
  );
}

const styles = {

  chatButton: {
    position: "fixed",
    bottom: "25px",
    right: "25px",
    width: "65px",
    height: "65px",
    borderRadius: "50%",
    border: "none",
    backgroundColor: "#2563eb",
    color: "#fff",
    cursor: "pointer",
    boxShadow: "0 6px 14px rgba(0,0,0,0.25)",
    display: "flex",
    alignItems: "center",
    justifyContent: "center",
    zIndex: 9999,
  },

  chatContainer: {
    position: "fixed",
    bottom: "100px",
    right: "25px",
    width: "380px",
    height: "520px",
    backgroundColor: "#fff",
    borderRadius: "14px",
    boxShadow: "0 8px 24px rgba(0,0,0,0.2)",
    display: "flex",
    flexDirection: "column",
    overflow: "hidden",
    zIndex: 9999,
  },

  header: {
    backgroundColor: "#2563eb",
    color: "#fff",
    padding: "14px 18px",
    fontWeight: "bold",
    display: "flex",
    justifyContent: "space-between",
    alignItems: "center",
    fontSize: "16px",
  },

  closeButton: {
    background: "transparent",
    border: "none",
    color: "#fff",
    fontSize: "22px",
    cursor: "pointer",
  },
};