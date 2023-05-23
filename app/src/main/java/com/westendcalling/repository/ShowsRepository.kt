package com.westendcalling.repository

import com.westendcalling.models.CommonResModel
import com.westendcalling.models.ResultResModel
import com.westendcalling.models.ShowDetailResModel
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
 suspend fun showDetail(
        token : String,
        showId : String
    ):CommonResModel<ShowDetailResModel>?{
       return try {
           safeApiCall(
               call = { apiService.shoeDetailAsync(token,showId).await() }
           )

       }catch (e :Exception){
           null
    }
    }


    suspend fun todayShows(
        token : String
    ):CommonResModel<ResultResModel>?{
        return try {
            safeApiCall(
                call = { apiService.todayShowsAsync(token).await() }
            )

        }catch (e :Exception){
            null
        }
    }

}