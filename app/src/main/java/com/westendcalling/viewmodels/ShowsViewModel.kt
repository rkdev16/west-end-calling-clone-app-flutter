package com.westendcalling.viewmodels

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.SingleLiveEvent
import com.westendcalling.models.AddVoteResModel
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.GlobalResModel
import com.westendcalling.models.NotificationResModel
import com.westendcalling.models.ResultResModel
import com.westendcalling.models.ShowDetailResModel
import com.westendcalling.models.ShowsData
import com.westendcalling.models.ShowsResModel
import com.westendcalling.models.TodayData
import com.westendcalling.models.UserResModel
import com.westendcalling.models.WinnerScreenResModel
import com.westendcalling.repository.AuthRepository
import com.westendcalling.repository.ShowsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.CoroutineContext

class ShowsViewModel(application: Application) : AndroidViewModel(application) {

    private val showsRepo: ShowsRepository by lazy { ShowsRepository(ApiFactory.makeServiceApi()) }
    private val mContext: Context get() = getApplication<Application>().applicationContext
    private val parentJob = Job()
    private val coroutineContext: CoroutineContext get() = parentJob + Dispatchers.IO
    private val scope: CoroutineScope = CoroutineScope(coroutineContext)




    private val liveDataShows = SingleLiveEvent<CommonResModel<ShowsResModel>>()
    private val liveDataShowDetail = SingleLiveEvent<CommonResModel<ShowDetailResModel>>()
    private val liveDataTodayShows = SingleLiveEvent<CommonResModel<ResultResModel>>()
    private val liveDataAddVote = SingleLiveEvent<CommonResModel<UserResModel>>()
    private val liveDataApplyTicket = SingleLiveEvent<CommonResModel<UserResModel>>()
    private val liveDataShowResult = SingleLiveEvent<CommonResModel<WinnerScreenResModel>>()
    private val liveDataNotification = SingleLiveEvent<CommonResModel<NotificationResModel>>()
    private val liveDataSendNotification = SingleLiveEvent<CommonResModel<GlobalResModel>>()

    val getShowsObserver get() = liveDataShows
    val getShowsDetailObserver get() = liveDataShowDetail
    val getTodayShowsObserver get() = liveDataTodayShows
    val getAddVoteObserver get() = liveDataAddVote
    val getApplyTicketObserver get() = liveDataApplyTicket
    val getShowResultObserver get() = liveDataShowResult
    val getNotificationObserver get() = liveDataNotification
    val getSendNotificationObserver get() = liveDataSendNotification


    fun homeShows(
        token: String,
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = showsRepo.homeShows(token)
                result?.let {
                    liveDataShows.postValue(it)
                }
            }
        }
    }
    fun getShowDetail(
        token: String,
        showId: String,
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = showsRepo.showDetail(token,showId)
                result?.let {
                    liveDataShowDetail.postValue(it)
                }
            }
        }
    }



    fun fetchTodayShows(
        token: String,
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = showsRepo.todayShows(token)
                result?.let {
                    liveDataTodayShows.postValue(it)
                }
            }
        }
    }

fun fetchCurrentShow(

    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = showsRepo.currentShows()
                result?.let {
                    liveDataShowDetail.postValue(it)
                }
            }
        }
    }


    fun addVote(
        token: String,
        showId : String,
        contestantId : ArrayList<String>
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = showsRepo.addVote(token,showId,contestantId)
                result?.let {
                    liveDataAddVote.postValue(it)
                }
            }
        }
    }
    fun applyTicket(
        token: String,
        code : String,

    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = showsRepo.applyTicket(token,code)
                result?.let {
                    liveDataApplyTicket.postValue(it)
                }
            }
        }
    }

    fun showResult(
        token: String,
        showId : String,

    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = showsRepo.showResult(token,showId)
                result?.let {
                    liveDataShowResult.postValue(it)
                }
            }
        }
    }
    fun getNotification(


    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = showsRepo.notification()
                result?.let {
                    liveDataNotification.postValue(it)
                }
            }
        }
    }
fun sendPushNotification(
showId: String

    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = showsRepo.showNotification(showId)
                result?.let {
                    liveDataSendNotification.postValue(it)
                }
            }
        }
    }


}