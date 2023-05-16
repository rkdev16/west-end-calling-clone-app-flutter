package com.westendcalling.viewmodels

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.chirp.utils.InternetConnectivity
import com.chirp.utils.SingleLiveEvent
import com.westendcalling.models.CommonResModel
import com.westendcalling.models.ShowsResModel
import com.westendcalling.models.UserResModel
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


    private val liveDataHomeShows = SingleLiveEvent<CommonResModel<ShowsResModel>>()

    val gethomeShowsObserver get() = liveDataHomeShows


    fun homeShows(
        token: String,
    ) {
        if (InternetConnectivity.isConnected(mContext)) {
            scope.launch {
                val result = showsRepo.homeShows(token)
                result?.let {
                    liveDataHomeShows.postValue(it)
                }
            }
        }
    }
}