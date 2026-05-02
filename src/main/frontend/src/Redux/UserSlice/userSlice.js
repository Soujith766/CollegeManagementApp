import { createSlice } from "@reduxjs/toolkit";
import { auth } from '../Api/Api'
const userSlice = createSlice({
    name: "user",
    initialState: { user: null, loading: false, error: null },
    extraReducers: (builder) => {
        builder.addCase(auth.pending, (state) => {
            state.loading = true;
            state.error = null;
            state.user = null
        })
            .addCase(
                auth.fulfilled, (state, action) => {
                    state.loading = false;
                    state.error = null;
                    state.user = action.payload;
                }
            )
            .addCase(
                auth.rejected, (state, action) => {
                    state.error = action.error.message;
                    state.user = null;
                    state.loading = false;
                }
            )


    }  

}
)
export default userSlice.reducer;

