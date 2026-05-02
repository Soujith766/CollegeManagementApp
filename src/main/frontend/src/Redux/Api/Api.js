import { createAsyncThunk } from "@reduxjs/toolkit";
import axios from "axios";

export const auth = createAsyncThunk(
  "logins",
  async (credentials, { rejectWithValue }) => {
    console.log("Authentication :", credentials);
    try {
      const result = await axios.post("http://localhost:8484/auth/login", credentials);
      return result; // ✅ fulfilled payload (result)
    } catch (error) {
    //   console.log("errors:", error.response?.data || error.message);
    //   // ✅ rejected payload (error)
    //   return rejectWithValue(error.response?.data || "Network Error");
    return error;
    }
  }
);
