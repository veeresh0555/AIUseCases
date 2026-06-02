export default function MessageList({
  messages,
  loading,
}) {

  return (

    <div style={styles.container}>

      {messages.map((msg, index) => (

        <div
          key={index}
          style={{
            ...styles.message,
            alignSelf:
              msg.role === "user"
                ? "flex-end"
                : "flex-start",

            backgroundColor:
              msg.role === "user"
                ? "#DCF8C6"
                : "#F1F0F0",
          }}
        >
          {msg.text}
        </div>
      ))}

      {loading && (
        <div
          style={{
            ...styles.message,
            backgroundColor: "#F1F0F0",
            alignSelf: "flex-start",
          }}
        >
          Typing...
        </div>
      )}

    </div>
  );
}

const styles = {

  container: {
    flex: 1,
    overflowY: "auto",
    display: "flex",
    flexDirection: "column",
    padding: "10px",
  },

  message: {
    maxWidth: "75%",
    padding: "10px",
    margin: "6px 0",
    borderRadius: "10px",
    fontSize: "14px",
    wordBreak: "break-word",
    lineHeight: "1.4",
  },
};