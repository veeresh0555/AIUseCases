import axios from "axios";

const BASE_URL = "http://localhost:8080/ai";

export const askQuestion = async (question) => {

  try {

    const response = await axios.get(
      `${BASE_URL}/ask`,
      {
        params: { question },
      }
    );

    return {
      success: response.data.success,
      data: response.data.data,
      message: null,
    };

  } catch (error) {

    // Backend error response
    if (error.response) {

      const errorData = error.response.data;

      return {
        success: false,
        data: null,
        message:
          errorData?.message ||
          errorData?.error?.message ||
          "Something went wrong",
        status: error.response.status,
      };
    }

    // Network/server error
    if (error.request) {

      return {
        success: false,
        data: null,
        message: "Cannot connect to server",
      };
    }

    // Unknown error
    return {
      success: false,
      data: null,
      message: error.message,
    };
  }
};