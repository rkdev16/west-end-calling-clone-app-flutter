package com.westendcalling.repository

import com.westendcalling.models.CommonResModel
import com.westendcalling.models.ShowsResModel
import com.westendcalling.network.RetrofitService
import java.lang.Exception

class ShowsRepository(val apiService : RetrofitService) : BaseRepository() {




    suspend fun homeShows(
        token : String
    ):CommonResModel<ShowsResModel>?{
       return try {
           safeApiCall(
               call = { apiService.homeShowsAsync(token).await() }
           )

       }catch (e :Exception){
           null
    }
    }

}