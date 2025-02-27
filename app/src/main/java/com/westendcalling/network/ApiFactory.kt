import android.content.ActivityNotFoundException
import com.westendcalling.utils.AppLogger
import com.google.gson.FieldNamingPolicy
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.jakewharton.retrofit2.adapter.kotlin.coroutines.CoroutineCallAdapterFactory
import com.westendcalling.network.RetrofitService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiFactory {
    private const val API_TIMEOUT: Long = 120

//    testing dev url
//    const val BASE_URL = "https://westendcalling.appdeft.biz/api/"
//   const val IMAGE_BASE_URL = "https://westendcalling.appdeft.biz"


    // live url
    const val BASE_URL = "https://westendcalling.westendcalling.co.uk/api/"
    const val IMAGE_BASE_URL = "https://westendcalling.westendcalling.co.uk"


    fun makeServiceApi(): RetrofitService {
        val okHttpClient = makeOkHttpClient(makeOkHttpLoggingInterceptor())
        return makeRetrofit(okHttpClient, makeGson()).create(RetrofitService::class.java)
    }

    private fun makeOkHttpClient(httpLoggingInterceptor: HttpLoggingInterceptor): OkHttpClient {
        try {
            return OkHttpClient.Builder()
                .addInterceptor(httpLoggingInterceptor)
                .connectTimeout(API_TIMEOUT, TimeUnit.SECONDS)
                .readTimeout(API_TIMEOUT, TimeUnit.SECONDS)
                .build()
        } catch (e: ActivityNotFoundException) {
            e.printStackTrace()
        }
        return OkHttpClient()
    }

    private fun makeRetrofit(okHttpClient: OkHttpClient, gson: Gson): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .addCallAdapterFactory(CoroutineCallAdapterFactory())
            .build()
    }

    private fun makeGson(): Gson {
        return GsonBuilder()
            .setLenient()
            .setFieldNamingPolicy(FieldNamingPolicy.IDENTITY)
            .create()
    }

    private fun makeOkHttpLoggingInterceptor(): HttpLoggingInterceptor {
        val loggingInterceptor = HttpLoggingInterceptor(httpLogger)
        loggingInterceptor.level = HttpLoggingInterceptor.Level.BODY

        return loggingInterceptor
    }

    private val httpLogger: HttpLoggingInterceptor.Logger by lazy {
        HttpLoggingInterceptor.Logger { message ->
            AppLogger.d(
                "RESPONSE_VALUE $message"
            )
        }

    }
}