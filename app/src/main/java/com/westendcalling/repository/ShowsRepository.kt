package com.westendcalling.repository

import android.util.Log
import com.westendcalling.activities.pref
import com.westendcalling.models.AddVoteResModel
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.models.NotificationResModel
import com.westendcalling.models.ResultResModel
import com.westendcalling.models.ShowDetailResModel
import com.westendcalling.models.ShowsResModel
import com.westendcalling.models.UserResModel
import com.westendcalling.models.WinnerScreenResModel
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

   suspend fun currentShows(

    ):CommonResModel<ShowDetailResModel>?{
        return try {
            safeApiCall(
                call = { apiService.currentShowsAsync("Bearer ${pref.token}").await() }
            )

        }catch (e :Exception){
            null
        }
    }

 suspend fun addVote(
        token : String,
        showId : String,
        contestantId : ArrayList<String>
    ):CommonResModel<UserResModel>?{
        return try {
            safeApiCall(
                call = { apiService.addVoteAsync(token,showId,contestantId).await() }
            )

        }catch (e :Exception){
            null
        }
    }
 suspend fun applyTicket(
        token : String,
        code : String,

    ):CommonResModel<UserResModel>?{
        return try {
            safeApiCall(
                call = { apiService.applyTicketAsync(token,code).await() }
            )

        }catch (e :Exception){
            null
        }
    }
 suspend fun showResult(
        token : String,
        showId : String,

    ):CommonResModel<WinnerScreenResModel>?{
        return try {
            safeApiCall(
                call = { apiService.resultShowsAsync(token,showId).await() }
            )

        }catch (e :Exception){
            null
        }
    }



    suspend fun notification(

    ):CommonResModel<NotificationResModel>?{
        return try {
            safeApiCall(
                call = { apiService.notificationAsync("Bearer ${pref.token}").await() }
            )

        }catch (e :Exception){
            null
        }
    }
 suspend fun showNotification(
     showId: String

    ):CommonResModel<GlobalResModel>?{
        return try {
            safeApiCall(
                call = { apiService.sendNotificationAsync("Bearer ${pref.token}",showId).await() }
            )

        }catch (e :Exception){
            null
        }
    }

}